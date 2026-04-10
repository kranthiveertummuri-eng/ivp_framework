package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import data.enums.caseintake.ItemStatus;
import data.picklists.InboxInvalidReason;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.Arrays;
import java.util.List;

import static data.enums.caseintake.ItemStatus.INVALID;
import static utils.JavaScriptFunction.waitForHTML;

public class MarkIntakeInvalidFeature extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private InboxInvalidReason invalidReason;
    private IIntakeItemRecordPage page;
    private boolean isVerifyReasons;

    public MarkIntakeInvalidFeature(InboxComponentModel model, InboxInvalidReason invalidReason) {
        this.model = model;
        this.invalidReason = invalidReason;
        this.isVerifyReasons = true;
    }

    public MarkIntakeInvalidFeature(InboxInvalidReason invalidReason, boolean isVerifyReasons) {
        this.invalidReason = invalidReason;
        this.isVerifyReasons = isVerifyReasons;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedIntakeItemRecord();
        if (model != null) {
            page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .markRecordAsInvalid()
                .verifyWarningMessage(UIStrings.SYSTEM_WILL_CHANGE_STATUS_POPUP_MESSAGE)
                .verifyNoButtonDisplayed()
                .verifyYesButtonDisplayed()
                .clickNoButton()
                .recordPageHeader()
                .verifyIntakeStatus(ItemStatus.IN_PROGRESS)
                .markRecordAsInvalid()
                .clickYesButton();
        if (isVerifyReasons) {
            CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay()
                    .verifyInvalidReasons(getInvalidReasons());
        }
            CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay()
                    .selectReason(invalidReason)
                    .save();
        if (model != null) {
            page.verifyToasterMessage("The record has been updated successfully");
        }
        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .verifyPopupNotDisplayed();
        waitForHTML();
        page.recordPageHeader()
                .verifyIntakeStatus(INVALID)
                .clickOnInboxStatus();
        CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay().verifyInvalidJustificationText(invalidReason.getName()).clickOnOKButton();
    }

    private List<InboxInvalidReason> getInvalidReasons() {
        return Arrays.asList(InboxInvalidReason.values());
    }
}
