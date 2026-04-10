package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.picklists.InboxInvalidReason;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.Arrays;

import static data.enums.caseintake.ItemStatus.INVALID;
import static utils.JavaScriptFunction.waitForHTML;

public class MarkIntakeAsInvalidOtherFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IIntakeItemRecordPage page;
    private String invalidReason;

    public MarkIntakeAsInvalidOtherFeature(InboxComponentModel model) {
        this.model = model;
        this.invalidReason = RandomStringUtils.randomAlphabetic(10);
    }

    public MarkIntakeAsInvalidOtherFeature(InboxComponentModel model, String invalidReason) {
        this.model = model;
        this.invalidReason = invalidReason;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .markRecordAsInvalid()
                .clickYesButton();
        CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay()
                .verifyInvalidReasons(Arrays.asList(InboxInvalidReason.values()))
                .save();
        CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay().verifyPopupOpen()
                .verifyEmptyReasonErrorMessage()
                .selectReason(InboxInvalidReason.OTHER)
                .save();
        CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay().verifyPopupOpen()
                .verifyEmptyCommentErrorMessage()
                .fillInInvalidReasonComment(invalidReason)
                .save();
        page.verifyToasterMessage(UIStrings.RECORD_SAVED_SUCCESSFULLY);
        CaseIntakePageFactory.getWrappedIntakeItemRecord()
                .verifyPopupNotDisplayed();
        waitForHTML();
        page.recordPageHeader()
                .verifyIntakeStatus(INVALID)
                .clickOnInboxStatus();
        CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay().verifyInvalidJustificationText(invalidReason).clickOnOKButton();
    }
}
