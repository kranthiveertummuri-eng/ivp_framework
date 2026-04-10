package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.util.List;

import static data.picklists.DocumentExtractionStatusCIIB.*;
import static java.time.Duration.ofMinutes;

@Deprecated
public class WaitUntilInboxProcessedFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final SDTableFeature sdTableFeature;
    private IInboxItemRecordPage page;
    private SDDto sdDto;

    public WaitUntilInboxProcessedFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdDto = sdDto;
        this.sdTableFeature = new SDTableFeature(sdDto);
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        int maxRetryNumber = 3;
        for (int i = 0; i < maxRetryNumber && isDocumentProcessingInProgress(); i++) {
            page.getUpdateNotificator(ofMinutes(15))
                    .refresh();
        }
        UnifiedPageFactory.getWrappedInboxItemRecord().getSourceDocumentsComponent().verifyDocumentStatus(sdDto.getStorageFileType().toLowerCase(), sdDto.getDocumentStatus());
    }

    private boolean isDocumentProcessingInProgress() {
        return List.of(REQUESTED, IN_PROGRESS, EXCEPTION_CLASSIFICATION, EXCEPTION_VALIDATION)
                .contains(page.recordPageHeader().getDocumentProcessingStatus());
    }
}
