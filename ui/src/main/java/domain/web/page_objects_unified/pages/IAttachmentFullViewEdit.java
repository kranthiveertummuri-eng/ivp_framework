package domain.web.page_objects_unified.pages;

import data.dto.AttachmentFieldsBooleanDto;
import data.models.caseintake.AttachmentComponentModel;

import java.io.File;

public interface IAttachmentFullViewEdit {

    IAttachmentFullViewEdit clickOnEditButtonFullView();

    IAttachmentFullViewEdit clickOnSaveButton();

    IAttachmentFullViewEdit uploadFile(File file);

    IAttachmentFullViewEdit clickUpload();

    IAttachmentFullViewEdit clickOnSaveButtonFullView();

    IAttachmentFullViewEdit clickOnCancelButton();

    IAttachmentFullViewEdit verifySaveButton(boolean isEnabled);

    IAttachmentFullViewEdit verifySaveAndNewButton(boolean isEnabled);

    IAttachmentFullViewEdit setAttachments(String type);

    IAttachmentFullViewEdit setType(String type);

    IAttachmentFullViewEdit setDescription(String description);

    IAttachmentFullViewEdit setContainsPII(boolean containsPII);

    IAttachmentFullViewEdit uploadFile(String filePath);

    IAttachmentFullViewEdit uploadFileWithOutClickOnUpload(String filePath);

    IAttachmentFullViewEdit fillAllFields(AttachmentComponentModel attachmentComponentModel);

    IAttachmentFullViewEdit verifyEnabledAllFields(AttachmentFieldsBooleanDto attachmentFieldsBooleanDto);

    IAttachmentFullViewEdit verifyUploadButtonEnabled(boolean isEnabled);

    IAttachmentFullViewEdit verifyDocumentValidityEmpty();

    IAttachmentFullViewEdit verifyIsFileDisplayed(String filename, boolean isDisplayed);

    IAttachmentFullViewEdit clickOnCancelThisUploadButton();

    IAttachmentFullViewEdit clickOnCancelButtonInFrame();

    IAttachmentFullViewEdit clickOnCloseButton();
}
