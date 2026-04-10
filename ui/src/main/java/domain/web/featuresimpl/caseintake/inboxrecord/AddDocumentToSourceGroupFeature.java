package domain.web.featuresimpl.caseintake.inboxrecord;


import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import static data.enums.caseintake.SourceGroup.UNGROUPED_DOCUMENTS;

public class AddDocumentToSourceGroupFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SourceGroup group;
    private final String documentName;
    private IInboxItemRecordPage page;


    public AddDocumentToSourceGroupFeature(InboxComponentModel model, SourceGroup group, String documentName) {
        this.model = model;
        this.group = group;
        this.documentName = documentName;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceGroupsComponent()
                .expandSourceGroup(group)
                .expandSourceGroup(UNGROUPED_DOCUMENTS)
                .addFile(group)
                .selectDocumentFromDropdown(group, documentName)
                .verifyDocumentPresentInSourceGroup(group, documentName, true)
                .verifyDocumentPresentInSourceGroup(UNGROUPED_DOCUMENTS, documentName, false)
                .verifyAcceptAllBtnEnabled(true);
    }
}
