package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;


public class AddDocumentToGroupViaDragAndDropFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SourceGroup group, groupToDrop;
    private final String document;
    private IInboxItemRecordPage page;

    public AddDocumentToGroupViaDragAndDropFeature(InboxComponentModel model, SourceGroup group, String document, SourceGroup groupToDrop) {
        this.model = model;
        this.group = group;
        this.document = document;
        this.groupToDrop = groupToDrop;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceGroupsComponent()
                .expandSourceGroup(group)
                .expandSourceGroup(groupToDrop)
                .dragAndDropDocument(group, document, groupToDrop);
    }
}
