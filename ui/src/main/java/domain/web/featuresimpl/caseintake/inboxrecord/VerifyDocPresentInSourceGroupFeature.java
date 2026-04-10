package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.List;

public class VerifyDocPresentInSourceGroupFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SourceGroup group;
    private final List<String> documents;
    private final boolean isPresent;
    private IInboxItemRecordPage page;

    public VerifyDocPresentInSourceGroupFeature(InboxComponentModel model, SourceGroup group, List<String> documents, boolean isPresent) {
        this.model = model;
        this.group = group;
        this.documents = documents;
        this.isPresent = isPresent;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceGroupsComponent().expandSourceGroup(group);
        documents.forEach(document -> page.getSourceGroupsComponent()
                .verifyDocumentPresentInSourceGroup(group, document, isPresent));
    }
}
