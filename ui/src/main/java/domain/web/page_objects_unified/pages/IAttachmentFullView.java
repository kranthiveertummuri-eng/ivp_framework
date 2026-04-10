package domain.web.page_objects_unified.pages;

import data.models.caseintake.AttachmentComponentModel;
import domain.web.page_objects_unified.overlays.IAttachmentDocumentPreview;

import java.time.LocalDateTime;

public interface IAttachmentFullView {

    IAttachmentFullView verifyType(String expectedType);

    IAttachmentFullView verifyDescription(String expectedDescription);

    IAttachmentFullView verifyAllFields(AttachmentComponentModel attachmentComponentModel);

    IAttachmentFullView deleteRecord_LHS();

    IAttachmentFullView verifyDocumentValidity(boolean isValid);

    IAttachmentFullView verifyInvalidJustification(String value);

    IAttachmentFullView verifyValidJustificationOther(String value);

    IAttachmentFullView verifyInvalidJustificationOther(String value);

    IAttachmentFullView verifyAttachment(String value);

    IAttachmentFullView clickMarkAsInvalid();

    IAttachmentFullView clickMarkAsValid();

    IAttachmentFullView verifyMarkAsValidButtonPresent(boolean isPresent);

    IAttachmentFullView verifyMarkAsInvalidButtonPresent(boolean isPresent);

    IAttachmentFullView verifyEditButtonPresent(boolean isPresent);

    IAttachmentFullViewEdit clickOnEditAttachment();

    IAttachmentFullView verifyAttachmentHyperLinkPresent(String fileName);

    IAttachmentDocumentPreview clickAttachmentHyperLink(String fileName);

    IAttachmentFullView verifyAttachmentMarkAsInvalidAndEditButtonsAreAvailable(boolean shouldBeAvailable);

    IAttachmentFullView verifyVisibleAllFields();

    IAttachmentFullView verifyDateAttached(LocalDateTime dateAttached);
}
