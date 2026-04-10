package domain.web.featuresimpl.caseintake.attachment;

import data.picklists.DocumentTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_167177_UploadAttachmentAndVerifySaveButtonAvailabilityFeature implements Feature {
    private final DocumentTypeSnowflake documentTypeSnowflake;
    private final String filePath;

    public ELEM_167177_UploadAttachmentAndVerifySaveButtonAvailabilityFeature(DocumentTypeSnowflake documentTypeSnowflake, String filePath) {
        this.documentTypeSnowflake = documentTypeSnowflake;
        this.filePath = filePath;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewAttachment()
                .setType(documentTypeSnowflake.getLabelLocalized())
                .verifySaveButton(false)
                .verifySaveAndNewButton(false)
                .setType(DocumentTypeSnowflake.OTHER.getLabelLocalized())
                .verifySaveButton(true)
                .verifySaveAndNewButton(true)
                .setType(documentTypeSnowflake.getLabelLocalized())
                .verifySaveButton(false)
                .verifySaveAndNewButton(false)
                .uploadFile(filePath)
                .verifyDocumentValidityEmpty()
                .verifySaveButton(true)
                .verifySaveAndNewButton(true)
                .clickOnSaveButtonFullView();
    }
}
