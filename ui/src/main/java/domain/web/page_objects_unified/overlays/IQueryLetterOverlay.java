package domain.web.page_objects_unified.overlays;

import data.enums.AppUser;
import domain.web.page_objects_unified.pages.ICaseDetails;
import data.models.caseintake.QueryLetterComponentModel;

import java.util.List;

public interface IQueryLetterOverlay {
    IQueryLetterOverlay clearTo();

    IQueryLetterOverlay setBCC(String bccEmail);
    IQueryLetterOverlay setTo(String toEmail);

    IQueryLetterOverlay clearBCC();

    IQueryLetterOverlay setCC(String ccEmail);

    IQueryLetterOverlay setSubject(String subjectToSet);

    ICaseDetails clickSend();

    ICaseDetails clickSave();

    ICaseDetails clickCancel();

    IQueryLetterUploadFileOverlay clickAdd();

    IQueryLetterOverlay expandAttachmentsSection();

    IQueryLetterOverlay clickAddAndUploadFiles(List<String> filePaths);

    IQueryLetterOverlay clickAddAndUploadFile(String filePath);

    ICaseDetails clickSendAndGetTimestampInLetterOwnerTimeZone(AppUser letterOwner);

    ICaseDetails clickSaveAndGetTimestampInLetterOwnerTimeZone(QueryLetterComponentModel queryLetterModel);

    IQueryLetterOverlay verifyMailBody(String expectedMailBody);

    IQueryLetterOverlay verifyMailBodyContainsValue(String mailBodyValue);

    IQueryLetterOverlay addValueToMailBody(String mailBodyToSet);

    IQueryLetterOverlay setMailBody(String mailBodyToSet);

    IQueryLetterOverlay verifyFrom(String fromEmail);

    IQueryLetterOverlay verifyTemplateFields(List<String> fieldLabels);

    IQueryLetterOverlay verifyTo(List<String> toEmail);

    IQueryLetterOverlay verifyToValue(String toValue);

    IQueryLetterOverlay verifyErrorMessageUnderToFieldIsDisplayed();

    IQueryLetterOverlay deleteTo(String toEmail);

    IQueryLetterOverlay verifyCC(List<String> ccEmail);

    IQueryLetterOverlay verifyErrorMessageUnderCCFieldIsDisplayed();

    IQueryLetterOverlay deleteCC(String ccEmail);

    IQueryLetterOverlay verifyBCC(List<String> bccEmail);

    IQueryLetterOverlay verifyErrorMessageUnderBCCFieldIsDisplayed();

    IQueryLetterOverlay deleteBCC(String bccEmail);

    IQueryLetterOverlay verifySubject(String subject);

    IQueryLetterOverlay verifyToFieldOptionsIfReportersWithEmailExist(List<String> toEmails);

    IQueryLetterOverlay selectToFromDropdown(String toEmail);

    IQueryLetterOverlay selectFrom(String fromEmail);

    IQueryLetterOverlay verifyTheTotalAttachmentsSizeExceedTheLimitOf25MbPopUpIsDisplayed();

    IQueryLetterOverlay verifySystemDoesntSupportUploadedFileFormatPopUpIsDisplayed();

    IQueryLetterOverlay verifyAttachmentsTableRowsCount(int expectedRowsCount);

    IQueryLetterOverlay verifyAttachmentFileNames(List<String> expectedAttachmentFileNames);

    IQueryLetterAttachmentDocumentPreview clickOnPreviewAttachment(String attachmentFileName);

    IQueryLetterOverlay verifyThatQueryLetterOverlayIsDisplayed();

    IQueryLetterOverlay refreshUntilQueryLetterOverlayIsDisplayed();

    IQueryLetterOverlay verifySendButtonIsEnabled(boolean isIEnabled);

    IQueryLetterOverlay populateQueryLetterFields(QueryLetterComponentModel queryLetterModel);
}
