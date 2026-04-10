package domain.web.featuresimpl.caseintake.attachment;

import data.models.caseintake.AttachmentComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class AddOtherAttachmentAndVerifySaveButtonAvailabilityFeature implements Feature {
    private final AttachmentComponentModel attachmentComponentModel;

    public AddOtherAttachmentAndVerifySaveButtonAvailabilityFeature(AttachmentComponentModel attachmentComponentModel) {
        this.attachmentComponentModel = attachmentComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewAttachment()
                .fillAllFields(attachmentComponentModel)
                .verifyDocumentValidityEmpty()
                .verifySaveButton(true)
                .verifySaveAndNewButton(true)
                .clickOnSaveButtonFullView();
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyAttachmentsGridContainsItem(attachmentComponentModel.getDescription(), true);
    }
}
