package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.TimeUtils;

import static data.picklists.DocumentExtractionStatusCIIB.EXCEPTION_CLASSIFICATION;
import static data.picklists.DocumentExtractionStatusCIIB.EXCEPTION_VALIDATION;

public class ClassifySpanishDocumentInEphesoftFrameFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IInboxItemRecordPage page;

    public ClassifySpanishDocumentInEphesoftFrameFeature(InboxComponentModel model) {
        this.model = model;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.ALL, model);
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .verifyDocumentProcessingButtonDisabled();
        TimeUtils.tryWaitUntil(()->page.recordPageHeader().getDocumentProcessingStatus().equals(EXCEPTION_CLASSIFICATION), TimeUtils.TIMEOUT_XXXL);
        page.recordPageHeader().verifyDocumentProcessingStatus(EXCEPTION_CLASSIFICATION);
        page.getSourceGroupsComponent()
                .openRecognizeForm()
                .verifyRecognizeFormOpened()
                .openRecognizeFormFrame()
                .validate()
                .ok()
                .closeRecognizeForm();
        TimeUtils.tryWaitUntil(()->page.recordPageHeader().getDocumentProcessingStatus().equals(EXCEPTION_VALIDATION), TimeUtils.TIMEOUT_XXL);
        page.recordPageHeader().verifyDocumentProcessingStatus(EXCEPTION_VALIDATION);
        page.getSourceGroupsComponent()
                .openRecognizeForm()
                .verifyRecognizeFormOpened()
                .openRecognizeFormFrame()
                .validate()
                .ok()
                .closeRecognizeForm()
                .verifyRecognizeFormDisappear()
                .refreshUntilDocumentProcessingStatusIsCompleted();
    }
}