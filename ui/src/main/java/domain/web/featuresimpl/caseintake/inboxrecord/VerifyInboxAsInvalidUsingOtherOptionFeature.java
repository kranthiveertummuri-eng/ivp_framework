package domain.web.featuresimpl.caseintake.inboxrecord;

import data.picklists.InboxInvalidReason;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;
import org.apache.commons.lang3.StringUtils;

import static data.enums.caseintake.ItemStatus.INVALID;
import static org.testng.Assert.assertEquals;

public class VerifyInboxAsInvalidUsingOtherOptionFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private String comment;

    public VerifyInboxAsInvalidUsingOtherOptionFeature(InboxComponentModel model, String comment) {
        this.model = model;
        this.comment = comment;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        IMarkAsInvalidOverlay markAsInvalidOverlay = CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
        page.recordPageHeader()
                .markRecordAsInvalid();
        verifyMarkAsInvalidPopup();
        markAsInvalidOverlay.save();
        markAsInvalidOverlay.verifyPopupOpen()
                .verifyEmptyReasonErrorMessage();
        markAsInvalidOverlay
                .selectReason(InboxInvalidReason.OTHER)
                .save();
        markAsInvalidOverlay.verifyEmptyCommentErrorMessage()
                .fillInvalidInboxComment(comment)
                .save();

        page.verifyToasterMessage(String.format("Inbox Item %s was saved", model.getInboxItem()));
        page.verifyPopupNotDisplayed()
                .recordPageHeader()
                .verifyInboxStatus(INVALID)
                .clickOnInboxStatus();
        markAsInvalidOverlay.verifyInvalidJustificationText(comment).clickOnOKButton();

        String commentDB = SOQLHelpers.getInboxComment(model.getId());
        String limitedComment = StringUtils.substring(comment, 0, 100);
        assertEquals(commentDB, limitedComment, "Comment has not limit as 100 characters!");
    }


    private void verifyMarkAsInvalidPopup() {
        CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay()
                .verifyPopupOpen()
                .verifyInvalidReasonDisplayed()
                .verifyCancelBtnDisplayed()
                .verifySaveBtnDisplayed();
    }
}