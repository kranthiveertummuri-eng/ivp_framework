package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class VerifySourceGroupIsEmptyFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SourceGroup group;
    private IInboxItemRecordPage page;

    public VerifySourceGroupIsEmptyFeature(InboxComponentModel model, SourceGroup group) {
        this.model = model;
        this.group = group;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceGroupsComponent().expandSourceGroup(group);
        page.getSourceGroupsComponent()
                .verifySourceGroupIsEmpty(group);
    }
}
