package domain.web.featuresimpl.caseintake.attachment;

import data.models.caseintake.AttachmentComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxrecord.InboxRecordBaseFeature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class UploadAttachmentCancelFeature extends InboxRecordBaseFeature implements Feature {
    private final String filePath;
    AttachmentComponentModel attachmentComponentModel;
    boolean isClickOnCancelThisButton;

    public UploadAttachmentCancelFeature(AttachmentComponentModel attachmentComponentModel, String filePath, boolean isClickOnCancelThisButton) {
        this.attachmentComponentModel = attachmentComponentModel;
        this.filePath = filePath;
        this.isClickOnCancelThisButton = isClickOnCancelThisButton;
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
                .uploadFileWithOutClickOnUpload(filePath)
                .verifyUploadButtonEnabled(true)
                .verifyIsFileDisplayed(attachmentComponentModel.getAttachmentName(), true);
            if(isClickOnCancelThisButton){
                UnifiedPageFactory.getAttachmentFullViewEdit().clickOnCancelThisUploadButton();
            }else{
                UnifiedPageFactory.getAttachmentFullViewEdit().clickOnCancelButtonInFrame();
            }
        UnifiedPageFactory.getAttachmentFullViewEdit()
                    .verifyUploadButtonEnabled(false)
                    .verifyIsFileDisplayed(attachmentComponentModel.getAttachmentName(), false)
                    .clickOnCloseButton();
        UnifiedPageFactory.getCaseDetailsPage().verifyIfAttachmentInGridIsNotPresent(attachmentComponentModel.getAttachmentName());
    }
}
