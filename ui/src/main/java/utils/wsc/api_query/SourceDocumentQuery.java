package utils.wsc.api_query;

import data.sobjectfields.SourceDocumentFields;
import data.enums.AppUser;
import org.openqa.selenium.InvalidArgumentException;
import utils.wsc.WSC;

public class SourceDocumentQuery implements ISourceDocumentQuery{

    @Deprecated
    public static String getCreatedDateByIntakeIdD(String intakeId) {
        String query = "SELECT " + SourceDocumentFields.CREATED_DATE.getName() + " FROM " + SourceDocumentFields.SOURCE_DOCUMENT_SOBJECT_NAME + " WHERE " + SourceDocumentFields.INTAKE_ID.getName() + " ='" + intakeId + "'";
        return WSC.queryAsUser(query, AppUser.CASE_INTAKE_US_SUPERVISOR)[0].getField(SourceDocumentFields.CREATED_DATE.getName()).toString();
    }

    @Override
    public String getCreatedDateByIntakeId(String intakeId) {
        return getCreatedDateByIntakeIdD(intakeId);
    }

    public static String getInboxIdBySourceFileNameS(String fileName) {
        String fileNameWithReplacedSpaces = fileName
                .replaceAll(" ", "_")
                .replaceAll("\\(", "-")
                .replaceAll("\\)", "-");
        try {
            String query = "SELECT " + SourceDocumentFields.INBOX_ID.getName() + " FROM " + SourceDocumentFields.SOURCE_DOCUMENT_SOBJECT_NAME + " WHERE " + SourceDocumentFields.FILE_NAME.getName() + " LIKE '" + fileNameWithReplacedSpaces + "%'";
            return WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER)[0].getField(SourceDocumentFields.INBOX_ID.getName()).toString();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new InvalidArgumentException("Not able to find inbox by source file name: " + fileName);
        }
    }

    @Override
    public String getInboxIdBySourceFileName(String intakeId) {
        return getInboxIdBySourceFileNameS(intakeId);
    }
}
