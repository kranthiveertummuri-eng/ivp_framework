package domain.web.featuresimpl.caseintake.inboxrecord;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.InboxComponentModel;

import java.io.File;

public class CreateNewFileFromExistingIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final File file;
    private IIntakeItemRecordPage page;

    public CreateNewFileFromExistingIntakeFeature(InboxComponentModel model, File file) {
        this.model = model;
        this.file = file;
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
        CaseIntakePageFactory.getWrappedUploadDuplicateFileOverlay().createNew();
    }
}
