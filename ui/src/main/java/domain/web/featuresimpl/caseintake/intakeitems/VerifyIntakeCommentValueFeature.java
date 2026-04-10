package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IIntakeCommentsOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import helpers.SOQLHelpers;
import data.models.caseintake.InboxComponentModel;
import org.apache.commons.lang3.StringUtils;
import utils.WaitUtils;

import static org.testng.Assert.assertEquals;

public class VerifyIntakeCommentValueFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final String comment;
    private IIntakeItemRecordPage page;
    private boolean isDisabled;

    public VerifyIntakeCommentValueFeature(InboxComponentModel model, String comment, boolean isDisabled) {
        this.model = model;
        this.comment = comment;
        this.isDisabled = isDisabled;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        if (isDisabled) {
            IIntakeCommentsOverlay intakeCommentsOverlay = page.recordPageHeader()
                    .addComment()
                    .verifyPopupOpen();
            WaitUtils.waitForSpinnerToDisappear();
            intakeCommentsOverlay.verifyDisabledFld(comment)
                    .verifySaveBtnDisplayed(false)
                    .cancel();
        }
        String comment = SOQLHelpers.getIntakeComment(model.getId());
        String limit20K = StringUtils.substring(comment, 0, 20000);
        assertEquals(comment, limit20K, "Comment field has wrong value");
    }
}