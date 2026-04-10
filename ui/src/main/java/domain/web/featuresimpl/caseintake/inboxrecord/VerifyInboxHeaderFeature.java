package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

public class VerifyInboxHeaderFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private ItemsCategory itemsCategory;

    public VerifyInboxHeaderFeature(InboxComponentModel model) {
        this.model = model;
        this.itemsCategory=ItemsCategory.GENERAL;
    }
    public VerifyInboxHeaderFeature(InboxComponentModel model, ItemsCategory category) {
        this.model = model;
        this.itemsCategory = category;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(itemsCategory, InboxComponentModel.builder()
                .inboxItem(model.getInboxItem())
                .id(model.getId())
                .build());
    }

    @Override
    public void execute() {
        IRecordPageHeader<InboxItemRecordPage> pageHeader = page.recordPageHeader();
        if (Objects.nonNull(model.getInboxItem()))
            pageHeader.verifyInboxName(model.getInboxItem());
        if (Objects.nonNull(model.getItemStatus()))
            pageHeader.verifyInboxStatus(model.getItemStatus());
        if (Objects.nonNull(model.getAckStatus()))
            pageHeader.verifyACKStatus(model.getAckStatus().getName());
        if (Objects.nonNull(model.getDocumentProcessingStatus()))
            pageHeader.verifyDocumentProcessingStatus(model.getDocumentProcessingStatus());
        if (Objects.nonNull(model.getOwnerLastName()))
            pageHeader.verifyOwner(model.getOwnerLastName());
        if (Objects.nonNull(model.getEmailSubject()))
            pageHeader.verifyEmailSubject(model.getEmailSubject());
        if (Objects.nonNull(model.getMdnStatus()))
            pageHeader.verifyMDNStatus(model.getMdnStatus());
    }
}