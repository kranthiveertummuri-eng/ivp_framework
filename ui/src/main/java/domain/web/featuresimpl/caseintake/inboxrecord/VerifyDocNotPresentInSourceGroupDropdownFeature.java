package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.SourceGroup;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;


public class VerifyDocNotPresentInSourceGroupDropdownFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SourceGroup group;
    private final String document;
    private IInboxItemRecordPage page;

    public VerifyDocNotPresentInSourceGroupDropdownFeature(InboxComponentModel model, SourceGroup group, String document) {
        this.model = model;
        this.group = group;
        this.document = document;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceGroupsComponent()
                .expandSourceGroup(group)
                .verifyDocumentNotPresentInDropdown(group, document);
    }
}
