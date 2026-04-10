package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifySourceGroupCommentInViewModeFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SourceGroup group;
    private final String comment;
    private IInboxItemRecordPage page;

    public VerifySourceGroupCommentInViewModeFeature(InboxComponentModel model, SourceGroup group, String comment) {
        this.model = model;
        this.group = group;
        this.comment = comment;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceGroupsComponent()
                .clickViewCommentButton(group)
                .verifySourceGroupCommentOverlayDisplayed(true)
                .verifyCancelBtnDisplayed(false)
                .verifySaveBtnDisplayed(false)
                .verifyCloseBtnDisplayed(true)
                .verifyCommentInReadOnlyMode(comment)
                .close();
    }
}
