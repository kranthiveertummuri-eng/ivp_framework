package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifySourceDocumentPresentInGridFeature extends InboxRecordBaseFeature implements Feature {

    private InboxComponentModel inboxItemModel;
    private final SDDto sdDto;

    public VerifySourceDocumentPresentInGridFeature(InboxComponentModel inboxItemModel, SDDto sdDto) {
        this.inboxItemModel = inboxItemModel;
        this.sdDto = sdDto;
    }

    public VerifySourceDocumentPresentInGridFeature(SDDto sdDto) {
        this.sdDto = sdDto;
    }

    @Override
    public void init() {
        if (Objects.nonNull(inboxItemModel)) {
            openInboxItemRecordPage(ItemsCategory.GENERAL, inboxItemModel);
        }
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedInboxItemRecord().getSourceDocumentsComponent().verifyDocumentStatus(sdDto.getFileName(), sdDto.getDocumentStatus());
    }
}
