package domain.web.page_objects_unified.overlays;

import java.util.List;

public interface IQueryLetterFullView {
    IQueryLetterFullView verifyTableColumnNameInEmailBody(String tableName, List<String> expectedColumnName);

    IQueryLetterFullView verifyTableRowValueInEmailBody(String tableName, String ProductName, String expectedvalue);

    IQueryLetterFullView verifyTableLabelNameInEmailBody(String tableName, List<String> expectedLabelName);

    IQueryLetterFullView verifyTableColumnSizeInEmailBody(String tableName, int expectedcount);

    IQueryLetterFullView verifyStatus(String expectedStatus);

    IQueryLetterFullView verifyFileNamesArePresentInListOfAttachedFiles(List<String> fileNames);

    IQueryLetterAttachmentDocumentPreview clickOnAttachmentPreview(String attachmentFileName);

    IQueryLetterFullView verifySender(String sender);

    IQueryLetterFullView verifyRecipients(String recipients);

    IQueryLetterFullView verifyCc(String cc);

    IQueryLetterFullView verifyBcc(String bcc);

    IQueryLetterFullView verifySubject(String subject);

    IQueryLetterFullView verifyEmailBody(String emailBody);

    IQueryLetterFullView verifyTimestamp(String timestamp);
}
