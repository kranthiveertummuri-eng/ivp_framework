package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class AddCommentToIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final String comment;
    private IIntakeItemRecordPage page;

    public AddCommentToIntakeFeature(InboxComponentModel model, String comment) {
        this.model = model;
        this.comment = comment;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.recordPageHeader()
                .addComment()
                .verifyPopupOpen()
                .verifyCancelBtnDisplayed()
                .fillComment(comment)
                .save()
                .verifyToasterMessage("The record has been updated successfully");
    }
}