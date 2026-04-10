package utils.wsc.api_query;

import data.SystemProperties;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.sobjectfields.InboxFields;
import org.openqa.selenium.InvalidArgumentException;
import utils.TestContext;
import utils.wsc.WSC;


public class InboxQuery implements IInboxQuery {

    @Deprecated
    public static String getReceivedAtValueByIdD(String inboxRecordId) {
        String query = "SELECT " + SystemProperties.NAMESPACE_CI + "__Date_Time_Received__c FROM " + SystemProperties.NAMESPACE_CI + "__Inbox__c WHERE Id ='" + inboxRecordId + "'";
        String receivedAt = WSC.queryAsIntakeSupervisor(query)[0].getField("" + SystemProperties.NAMESPACE_CI + "__Date_Time_Received__c").toString();
        return receivedAt;
    }

    @Deprecated
    public static String getInboxIdByEmailSubjectD(String emailSubject) {
        try {
            String query = "SELECT " + InboxFields.ID.getName() + " FROM " + InboxFields.INBOX_SOBJECT_NAME
                    + " WHERE " + InboxFields.EMAIL_SUBJECT_EN.getName() + " = '" + emailSubject + "' ORDER BY CreatedDate DESC";
            AppUser user = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_INTAKE_JAPAN_SUPERVISOR : AppUser.CASE_INTAKE_US_SUPERVISOR;
            return WSC.queryAsUser(query, user)[0].getId();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new InvalidArgumentException("Not able to find inbox by emailSubject: " + emailSubject);
        }
    }

    @Override
    public String getInboxById(String inboxId) {
        String query = "SELECT " + InboxFields.NAME.getName() + " FROM " + InboxFields.INBOX_SOBJECT_NAME + " WHERE " + InboxFields.ID.getName() + " = '" + inboxId + "' ORDER BY CreatedDate DESC";
        AppUser user = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_INTAKE_JAPAN_SUPERVISOR : AppUser.CASE_INTAKE_US_SUPERVISOR;
        return WSC.queryAsUser(query, user)[0].getField(InboxFields.NAME.getName()).toString();
    }

    @Override
    public String getInboxById(String inboxId, AppUser appUser) {
        String query = "SELECT " + InboxFields.NAME.getName() + " FROM " + InboxFields.INBOX_SOBJECT_NAME + " WHERE " + InboxFields.ID.getName() + " = '" + inboxId + "' ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER)[0].getField(InboxFields.NAME.getName()).toString();
    }

    @Override
    public String getReceivedAtValueById(String inboxRecordId) {
        return getReceivedAtValueByIdD(inboxRecordId);
    }

    @Override
    public String getInboxIdByEmailSubject(String emailSubject) {
        return getInboxIdByEmailSubjectD(emailSubject);
    }

    @Override
    public String getInboxNameByInboxID(String inboxID) {
        String query = "SELECT " + InboxFields.NAME.getName() + " FROM " + InboxFields.INBOX_SOBJECT_NAME
                + " WHERE " + InboxFields.ID.getName() + " = '" + inboxID + "'";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0].getSObjectField(InboxFields.NAME.getName()).toString();

    }
    @Override
    public String getDeltaJsonIDWithIntakeId(String intakeNumber, AppUser userToQuery) {
        String json_id = "";
        try {
            String columName = SystemProperties.IN_PACKAGE + "__Delta_JSON_Id__c";
            String query = "SELECT " + columName + " FROM " + SystemProperties.IN_PACKAGE + "__Intake__c WHERE Name = '" + intakeNumber + "'";
            json_id = (String) WSC.queryAsUser(query, userToQuery)[0].getField(columName);
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
        }
        return json_id;
    }
    @Override
    public String getE2BInboxIdByStatusAndOwnerAndReceivedDate(String status, String ownerId, String dateReceived) {
        String query = "SELECT " + InboxFields.ID.getName() + " FROM " + InboxFields.INBOX_SOBJECT_NAME
                + " WHERE " + InboxFields.STATUS.getName() + " = '" + status + "' AND " + InboxFields.OWNER_ID.getName() + " = '" + ownerId + "' AND " + InboxFields.DATE_RECEIVED.getName() + " < " + dateReceived + " AND " + InboxFields.CHANNEL.getName() + " != 'Email' ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0].getId();
    }
    @Override
    public String getRandomInboxId(AppUser user) {
        String query = "SELECT " + InboxFields.ID.getName() + " FROM " + InboxFields.INBOX_SOBJECT_NAME
                + " ORDER BY CreatedDate DESC LIMIT 1 OFFSET 10";
        return WSC.queryAsUser(query, user)[0].getId();

    }
    @Override
    public String getRedactedFileNameByInboxItem(String inboxNumber, String fileName, AppUser user) {
        String query = "SELECT " + SystemProperties.NAMESPACE_CI + "__Storage_File_Name__c FROM " + SystemProperties.NAMESPACE_CI + "__Source_Document__c WHERE " + SystemProperties.NAMESPACE_CI + "__Inbox__r.Name='"+ inboxNumber +"' AND " + SystemProperties.NAMESPACE_CI + "__Storage_File_Name__c LIKE '"+ fileName +"'";
        String redactedFile = WSC.queryAsUser(query, user)[0].getField("" + SystemProperties.NAMESPACE_CI + "__Storage_File_Name__c").toString();
        return redactedFile;
    }

}
