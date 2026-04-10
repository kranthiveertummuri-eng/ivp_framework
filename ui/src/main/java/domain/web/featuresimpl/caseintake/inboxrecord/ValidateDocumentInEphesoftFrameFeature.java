package domain.web.featuresimpl.caseintake.inboxrecord;

import data.dto.SDDto;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.util.List;

import static data.picklists.DocumentExtractionStatusCIIB.*;

public class ValidateDocumentInEphesoftFrameFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final SDDto sdDto;
    private IInboxItemRecordPage page;
    private GlobalHeader globalHeader;

    public ValidateDocumentInEphesoftFrameFeature(InboxComponentModel model, SDDto sdDto) {
        this.model = model;
        this.sdDto = sdDto;
        this.globalHeader = new GlobalHeader();
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.ALL, model);
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .sendDocumentsOnProcessing()
                .selectFile(sdDto.getFileName())
                .clickSendForProcessing()
                .refreshUntilDocumentProcessingStatusIsCompletedAndRecognizeFormIfAppears();
    }

    private boolean isDocumentProcessingInProgress() {
        return List.of(IN_PROGRESS, COMPLETE, EXCEPTION_VALIDATION)
                .contains(page.recordPageHeader().getDocumentProcessingStatus());
    }
}