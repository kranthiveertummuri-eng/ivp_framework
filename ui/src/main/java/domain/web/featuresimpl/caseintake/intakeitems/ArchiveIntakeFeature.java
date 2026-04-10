package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.picklists.ArchiveJustificationSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.overlays.IArchiveJustificationOverlay;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Objects;

import static data.enums.caseintake.ItemStatus.ARCHIVED;
import static helpers.EnvironmentHelper.ENV;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class ArchiveIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private final ArchiveJustificationSnowflake justification;
    private IIntakeItemRecordPage page;
    private final boolean useArchiveFlow;
    private String ownerName;


    public ArchiveIntakeFeature(InboxComponentModel model, ArchiveJustificationSnowflake justification, boolean useArchiveFlow, AppUser user) {
        this.model = model;
        this.justification = justification;
        this.useArchiveFlow = useArchiveFlow;
        this.ownerName = user.getName();
    }
    public ArchiveIntakeFeature(ArchiveJustificationSnowflake justification, boolean useArchiveFlow, AppUser user) {
        this.justification = justification;
        this.useArchiveFlow = useArchiveFlow;
        this.ownerName = user.getName();
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedIntakeItemRecord();
        if (Objects.nonNull(model)) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .archive()
                .verifyWarningMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE)
                .verifyNoButtonDisplayed()
                .verifyYesButtonDisplayed()
                .clickNoButton()
                .recordPageHeader()
                .verifyIntakeStatus(ItemStatus.IN_PROGRESS)
                .archive()
                .clickYesButton();
        IArchiveJustificationOverlay archiveComponent = UnifiedPageFactory.getArchiveJustificationOverlay();
        if (useArchiveFlow) {
            archiveComponent
                    .verifyCancelBtnDisplayed()
                    .clickSaveButton();
            archiveComponent
                    .verifyArchiveJustificationMissedErrorDisplayed()
                    .selectArchiveJustification(ArchiveJustificationSnowflake.OTHER)
                    .clickSaveButton();
            archiveComponent.verifyArchiveJustificationOtherMissedErrorDisplayed()
                    .selectArchiveJustification(justification)
                    .clickSaveButton()
                    .verifyToasterMessage("The record has been updated successfully");

            waitForHTML();

            page.recordPageHeader()
                    .verifyIntakeStatus(ARCHIVED)
                    .verifyOwner(ownerName)
                    .verifyArchivedFormulaFieldDisplayed(true)
                    .verifyArchivedDateDisplayed(true)
                    .verifyIsMarkAsInvalidButtonDisplayed(false)
                    .verifyOnHoldBtnDisplayed(false)
                    .verifyCreateNewCaseBtnDisplayed(false);

            page.getSourceDocumentsComponent()
                    .verifyUploadButtonEnabled(false);
        } else {
            archiveComponent
                    .verifyArchiveReasons(List.of(ArchiveJustificationSnowflake.values()))
                    .selectArchiveJustification(justification)
                    .clickSaveButton()
                    .verifyToasterMessage("The record has been updated successfully");
            waitForSpinnerToDisappear();
            page.recordPageHeader()
                    .verifyIntakeStatus(ARCHIVED);
        }
    }
}