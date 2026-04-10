package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.io.File;
import java.util.List;
import java.util.Objects;

public class UploadUniqueFileFeature extends InboxRecordBaseFeature implements Feature {
    private final static String TOASTER_MESSAGE = "File is successfully uploaded!";
    private InboxComponentModel model;
    private final List<File> files;
    private IInboxItemRecordPage page;

    public UploadUniqueFileFeature(InboxComponentModel model, List<File> files) {
        this.model = model;
        this.files = files;
    }

    public UploadUniqueFileFeature(List<File> files) {
        this.files = files;
    }

    @Override
    public void init()  {
        if(Objects.nonNull(model)) {
            openInboxItemRecordPage(ItemsCategory.GENERAL, model);
        }
        page = UnifiedPageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public void execute() {
        files.forEach(file -> {
            page.getSourceDocumentsComponent()
                    .clickUploadFile()
                    .verifyPopupOpen()
                    .verifyUploadButtonEnabled(false)
                    .upload(file)
                    .clickUpload();
            page.verifyToasterMessage(TOASTER_MESSAGE);
            UnifiedPageFactory.getWrappedGlobalHeader().refreshActiveTab();
            page.getSourceDocumentsComponent().verifyDocumentStatus(file.getName(), DocumentExtractionStatusCIIB.NOT_STARTED.getName());
        });
    }
}
