package domain.web.featuresimpl.caseintake.attachment;

import data.models.caseintake.AttachmentComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class CreateAttachmentFromCasePageFeature implements Feature {

    private AttachmentComponentModel attachmentComponentModel;
    private String filePath;

    public CreateAttachmentFromCasePageFeature(AttachmentComponentModel attachmentComponentModel, String filePath) {
        this.attachmentComponentModel = attachmentComponentModel;
        this.filePath = filePath;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewAttachment()
                .fillAllFields(attachmentComponentModel)
                .verifyUploadButtonEnabled(false)
                .uploadFile(filePath)
                .clickOnSaveButtonFullView();
    }
}

