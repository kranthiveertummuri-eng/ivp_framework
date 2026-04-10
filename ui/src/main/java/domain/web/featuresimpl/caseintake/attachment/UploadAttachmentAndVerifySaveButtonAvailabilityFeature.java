package domain.web.featuresimpl.caseintake.attachment;

import data.models.caseintake.AttachmentComponentModel;
import data.picklists.DocumentTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class UploadAttachmentAndVerifySaveButtonAvailabilityFeature implements Feature {
    private final AttachmentComponentModel attachmentComponentModel;
    private final String filePath;

    public UploadAttachmentAndVerifySaveButtonAvailabilityFeature(AttachmentComponentModel attachmentComponentModel, String filePath) {
        this.attachmentComponentModel = attachmentComponentModel;
        this.filePath = filePath;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        boolean buttonAvailability = attachmentComponentModel.getType().equals(DocumentTypeSnowflake.OTHER);
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewAttachment()
                .fillAllFields(attachmentComponentModel)
                .verifySaveButton(buttonAvailability)
                .verifySaveAndNewButton(buttonAvailability)
                .uploadFile(filePath)
                .verifyDocumentValidityEmpty()
                .verifySaveButton(true)
                .verifySaveAndNewButton(true)
                .clickOnSaveButtonFullView();
    }
}
