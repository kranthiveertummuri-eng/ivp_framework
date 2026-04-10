package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.io.File;
import java.util.List;

public class UploadUniqueFileIntakeToasterMessageFeature extends IntakeRecordBaseFeature implements Feature {
    private final InboxComponentModel model;
    private final List<File> files;
    private IIntakeItemRecordPage page;
    private String message;

    public UploadUniqueFileIntakeToasterMessageFeature(InboxComponentModel model, String message, List<File> files) {
        this.model = model;
        this.files = files;
        this.message = message;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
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
