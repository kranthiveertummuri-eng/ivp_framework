package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.io.File;

public class ReplaceExistingFileIntakeMessageFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final File file;
    private IIntakeItemRecordPage page;
    private String message;

    public ReplaceExistingFileIntakeMessageFeature(InboxComponentModel model, File file, String message) {
        this.model = model;
        this.file = file;
        this.message = message;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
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
