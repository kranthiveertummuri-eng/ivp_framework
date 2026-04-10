package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;


public class ChangeOwnerFromRecordFeature extends InboxRecordBaseFeature implements Feature {

    private InboxComponentModel model;
    private final String owner;
    private IInboxItemRecordPage page = UnifiedPageFactory.getWrappedInboxItemRecord();

    public ChangeOwnerFromRecordFeature(InboxComponentModel model, String owner) {
        this.model = model;
        this.owner = owner;
    }
    public ChangeOwnerFromRecordFeature(String owner) {
        this.owner = owner;
    }

    @Override
    public void init() {
        if (Objects.nonNull(model)) {
            page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
        }
    }

    @Override
    public void execute() {
        if (!page.recordPageHeader().getOwner().equals(owner)) {
            page.recordPageHeader()
                    .changeOwner()
                    .selectOwner(owner)
                    .save()
                    .recordPageHeader()
                    .verifyOwner(owner);
        }
    }
}