package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.io.File;
import java.util.List;

public class UploadUniqueFileInboxToasterMessageFeature extends InboxRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final List<File> files;
    private IInboxItemRecordPage page;
    private String message;

    public UploadUniqueFileInboxToasterMessageFeature(InboxComponentModel model, String message, List<File> files) {
        this.model = model;
        this.files = files;
        this.message = message;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        files.forEach(file -> {
            page.getSourceDocumentsComponent()
                    .clickUploadFile()
                    .verifyPopupOpen()
                    .upload(file)
                    .clickUpload();
            page.verifyToasterMessage(message);
        });
    }
}
