package domain.web.featuresimpl.caseintake.inboxrecord;


import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

public class AddMultipleDocumentsToSourceGroupFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SourceGroup group;
    private final int noOfFiles;
    private IInboxItemRecordPage page;



    public AddMultipleDocumentsToSourceGroupFeature(InboxComponentModel model, SourceGroup group, int noOfFiles) {
        this.model = model;
        this.group = group;
        this.noOfFiles = noOfFiles;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceGroupsComponent()
                .expandSourceGroup(group)
                .addFile(group)
                .selectMultipleDocumentsFromDropdown(group, noOfFiles);

    }
}
