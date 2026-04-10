package domain.web.featuresimpl.caseintake.inboxrecord;

import com.codeborne.selenide.Selenide;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
import utils.TimeUtils;

import static data.picklists.DocumentExtractionStatusCIIB.EXCEPTION_CLASSIFICATION;

public class ClassifyDocumentInEphesoftFrameFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private IInboxItemRecordPage page;
    private final String formType;

    public ClassifyDocumentInEphesoftFrameFeature(InboxComponentModel model, String formType) {
        this.model = model;
        this.formType=formType;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.ALL, model);
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .verifyDocumentProcessingButtonDisabled();
        Selenide.sleep(120000);
        TimeUtils.tryWaitUntil(()->page.recordPageHeader().getDocumentProcessingStatus().equals(EXCEPTION_CLASSIFICATION), TimeUtils.TIMEOUT_XXXL);
        page.recordPageHeader().verifyDocumentProcessingStatus(EXCEPTION_CLASSIFICATION);
        page.getSourceGroupsComponent()
                .openRecognizeForm()
                .verifyRecognizeFormOpened()
                .openRecognizeFormFrame()
                .selectDocumentType(formType)
                .validate()
                .ok()
                .closeRecognizeForm()
                .verifyClassifyFormDisappear()
                .refreshUntilDocumentProcessingStatusIsCompleted();
    }
}