package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.picklists.UnarchiveJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.InboxComponentModel;

import java.util.List;
import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class UnarchiveIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private final AppUser userModel;

    public UnarchiveIntakeFeature(InboxComponentModel model, AppUser userModel) {
        this.model = model;
        this.userModel = userModel;
    }

    public UnarchiveIntakeFeature(AppUser userModel) {
        this.userModel = userModel;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .unarchive()
                .verifyWarningMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE)
                .verifyNoButtonDisplayed()
                .verifyYesButtonDisplayed()
                .clickNoButton()
                .recordPageHeader()
                .verifyIntakeStatus(ItemStatus.ARCHIVED)
                .unarchive()
                .clickYesButton();
        UnifiedPageFactory.getUnarchiveJustificationOverlay()
                .verifyUnarchiveReasons(List.of(UnarchiveJustificationSnowflake.values()))
                .verifyUnarchiveJustificationFieldDisplayed()
                .verifyCancelBtnDisplayed()
                .save();
        UnifiedPageFactory.getUnarchiveJustificationOverlay()
                .verifyUnarchiveJustificationMissedErrorDisplayed()
                .selectJustification(UnarchiveJustificationSnowflake.OTHER)
                .save();
        UnifiedPageFactory.getUnarchiveJustificationOverlay()
                .verifyArchiveJustificationOtherMissedErrorDisplayed()
                .selectJustification(UnarchiveJustificationSnowflake.FOLLOWUP_INFORMATION_RECEIVED)
                .save()
                .verifyToasterMessage(UIStrings.RECORD_SAVED_SUCCESSFULLY);

        waitForHTML();

        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .recordPageHeader()
                .verifyIntakeStatus(ItemStatus.IN_PROGRESS)
                .verifyOwner(userModel.getName())
                .verifyArchivedFormulaFieldDisplayed(false)
                .verifyArchivedDateDisplayed(false)
                .verifyUnarchiveBtnDisplayed(false)
                .verifyArchiveBtnDisplayed(true);
    }
}
