package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ISourceGroupsComponent;
import domain.web.pageobjects.overlays.caseintake.ISourceGroupCommentOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class AddSourceGroupCommentFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SourceGroup sourceGroup;
    private final String comment;
    private IInboxItemRecordPage page;

    public AddSourceGroupCommentFeature(InboxComponentModel model, SourceGroup sourceGroup, String comment) {
        this.model = model;
        this.sourceGroup = sourceGroup;
        this.comment = comment;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        ISourceGroupsComponent<InboxItemRecordPage> sourceGroupsComponent = page.getSourceGroupsComponent();
        ISourceGroupCommentOverlay commentOverlay;
        if (!sourceGroupsComponent.isCommentAdded(sourceGroup)) {
            commentOverlay = sourceGroupsComponent.clickAddCommentsToGroupButton(sourceGroup);
        } else {
            commentOverlay = sourceGroupsComponent.clickEditCommentButton(sourceGroup);
        }
        commentOverlay.verifySourceGroupCommentOverlayDisplayed(true)
                .verifyCommentFieldDisplayed(true)
                .verifySaveBtnDisplayed(true)
                .verifyCancelBtnDisplayed(true)
                .typeComment(comment)
                .save()
                .getSourceGroupsComponent()
                .verifyComment(sourceGroup, comment)
                .clickEditCommentButton(sourceGroup)
                .verifyComment(comment)
                .cancel();
    }
}
