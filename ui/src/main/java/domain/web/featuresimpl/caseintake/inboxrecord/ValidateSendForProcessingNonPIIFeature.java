package domain.web.featuresimpl.caseintake.inboxrecord;

import data.constans.UIStrings;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.io.File;

public class ValidateSendForProcessingNonPIIFeature extends InboxRecordBaseFeature implements Feature {
    private final File file;
    private IInboxItemRecordPage page;
    private final int rows;

    public ValidateSendForProcessingNonPIIFeature(File file, int rows) {
        this.file = file;
        this.rows = rows;
    }

    @Override
    public void init() {
        page = CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .sendDocumentsOnProcessing()
                .verifyNoDocumentAvailableForProcessing()
                .clickCancelButton();
        page.getSourceDocumentsComponent()
                .clickUploadFile()
                .verifyPopupOpen()
                .verifyUploadButtonEnabled(false)
                .upload(file)
                .clickUpload();
        page.verifyToasterMessage(UIStrings.FILE_IS_SUCCESSFULLY_UPLOADED);
        UnifiedPageFactory.getWrappedGlobalHeader().refreshActiveTab();
        page.getSourceDocumentsComponent().verifyDocumentStatus(file.getName(), DocumentExtractionStatusCIIB.NOT_STARTED.getName());
        page.getSourceDocumentsComponent()
                .sendDocumentsOnProcessing()
                .verifyTableRowsCount(rows)
                .verifyIsFilePresent(file.getName(), true)
                .clickCancelButton();
    }
}