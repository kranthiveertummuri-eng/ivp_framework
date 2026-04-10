package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.io.File;

public class ReplaceExistingFileInboxMessageFeature extends InboxRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final File file;
    private IInboxItemRecordPage page;
    private String message;

    public ReplaceExistingFileInboxMessageFeature(InboxComponentModel model, File file, String message) {
        this.model = model;
        this.file = file;
        this.message = message;
    }

    @Override
    public void init() {
        page = openInboxItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        page.getSourceDocumentsComponent()
                .clickUploadFile()
                .verifyPopupOpen()
                .upload(file)
                .clickUpload();
        CaseIntakePageFactory.getWrappedUploadDuplicateFileOverlay()
                .verifyWarningMessage(message)
                .replace();
    }
}
