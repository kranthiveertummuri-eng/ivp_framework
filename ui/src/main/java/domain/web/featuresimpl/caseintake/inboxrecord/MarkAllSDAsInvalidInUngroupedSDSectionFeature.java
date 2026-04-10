package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ISourceGroupsComponent;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import static data.enums.caseintake.SourceGroup.UNGROUPED_DOCUMENTS;
import static utils.RandomUtil.getRandomString;

public class MarkAllSDAsInvalidInUngroupedSDSectionFeature extends InboxRecordBaseFeature implements Feature {

    private InboxComponentModel inboxItemModel;
    private IInboxItemRecordPage page;
    private String invalidReason;

    public MarkAllSDAsInvalidInUngroupedSDSectionFeature(InboxComponentModel inboxItemModel) {
        this.inboxItemModel = inboxItemModel;
        this.invalidReason = getRandomString();
    }
    public MarkAllSDAsInvalidInUngroupedSDSectionFeature(InboxComponentModel inboxItemModel, String invalidReason) {
        this.inboxItemModel = inboxItemModel;
        this.invalidReason = invalidReason;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, inboxItemModel);
    }

    @Override
    public void execute() {
        ISourceGroupsComponent<InboxItemRecordPage> sourceGroupsComponent = page.getSourceGroupsComponent();
        sourceGroupsComponent.expandSourceGroup(UNGROUPED_DOCUMENTS);
        sourceGroupsComponent.markAllDocumentsAsInvalid(invalidReason);
    }
}
