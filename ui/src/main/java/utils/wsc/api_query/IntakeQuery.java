package utils.wsc.api_query;

import com.sforce.soap.partner.sobject.SObject;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.sobjectfields.IntakeFields;
import utils.TestContext;
import utils.wsc.WSC;

import java.time.ZoneId;
import java.util.Date;
import java.util.TimeZone;

import static data.SystemProperties.NAMESPACE_CI;
import static data.SystemProperties.NAMESPACE_CORE;

public class IntakeQuery implements IIntakeQuery{

    @Deprecated
    public static String getIntakeIdByIntakeNameD(String intakeName) {
        String query = "SELECT " + IntakeFields.ID.getName() + " FROM " + IntakeFields.INTAKE_SOBJECT_NAME
                + " WHERE " + IntakeFields.NAME.getName() + " = '" + intakeName + "' ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER)[0].getId();
    }
    @Deprecated
    public static String getIntakeIdByIntakeNameD(String intakeName, AppUser intakeBuUser) {
        String query = "SELECT " + IntakeFields.ID.getName() + " FROM " + IntakeFields.INTAKE_SOBJECT_NAME
                + " WHERE " + IntakeFields.NAME.getName() + " = '" + intakeName + "' ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, intakeBuUser)[0].getId();
    }

    @Deprecated
    public static int getBuGMTOffsetByIdD(String intakeRecordId) {
        return TimeZone.getTimeZone(getBuTimeZoneByIdD(intakeRecordId)).getOffset(new Date().getTime());
    }

    @Deprecated
    public static ZoneId getBuTimeZoneByIdD(String intakeRecordId) {
        // TODO Move sobject names to enum
        String query = "SELECT " + NAMESPACE_CI + "__Business_Unit__r." + NAMESPACE_CORE + "__Timezone__r." + NAMESPACE_CORE + "__Salesforce_Timezone__c  FROM " + IntakeFields.INTAKE_SOBJECT_NAME + " WHERE " + IntakeFields.ID.getName() + " = '" + intakeRecordId + "'";
        SObject[] results = WSC.queryAsIntakeSupervisor(query);
        String timezone_city = results[0].getChild(NAMESPACE_CI + "__Business_Unit__r").getChild(NAMESPACE_CORE + "__Timezone__r").getChild(NAMESPACE_CORE + "__Salesforce_Timezone__c").getValue().toString();
        return TimeZone.getTimeZone(timezone_city).toZoneId();
    }

    @Deprecated
    public static String getArchivedIntakeIdD() {
        String query = "SELECT " + IntakeFields.ID.getName() + " FROM " + IntakeFields.INTAKE_SOBJECT_NAME
                + " WHERE " + IntakeFields.ARCHIVED.getName() + " != null";
        return WSC.queryAsUser(query, AppUser.CASE_INTAKE_US_SUPERVISOR)[0].getId();
    }

    @Override
    public String getIntakeIdByIntakeName(String intakeName) {
        return getIntakeIdByIntakeNameD(intakeName);
    }

    @Override
    public int getBuGMTOffsetById(String intakeRecordId) {
        return getBuGMTOffsetByIdD(intakeRecordId);
    }

    @Override
    public ZoneId getBuTimeZoneById(String intakeRecordId) {
        return getBuTimeZoneByIdD(intakeRecordId);
    }

    @Override
    public String getArchivedIntakeId() {
        return getArchivedIntakeIdD();
    }
    @Override
    public String getIntakeNameById(AppUser appUser, String intakeId) {
        String query = "SELECT " + IntakeFields.NAME.getName() + " FROM " + IntakeFields.INTAKE_SOBJECT_NAME
                + " WHERE " + IntakeFields.ID.getName() + " = '" + intakeId + "'";
        return WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER)[0].getSObjectField(IntakeFields.NAME.getName()).toString();
    }

    @Override
    public String getIntakeIdByInboxId(String inboxId) {
        String query = "SELECT " + IntakeFields.ID.getName() + " FROM " + IntakeFields.INTAKE_SOBJECT_NAME
                + " WHERE " + IntakeFields.INBOX.getName() + " = '" + inboxId + "' ORDER BY CreatedDate DESC";
        AppUser user = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_INTAKE_JAPAN_SUPERVISOR : AppUser.CP_AUTOMATION_USER;
        return WSC.queryAsUser(query, user)[0].getSObjectField(IntakeFields.ID.getName()).toString();
    }
    @Override
    public String getIntakeNameByInboxId(String inboxId) {
        String query = "SELECT " + IntakeFields.NAME.getName() + " FROM " + IntakeFields.INTAKE_SOBJECT_NAME
                + " WHERE " + IntakeFields.INBOX.getName() + " = '" + inboxId + "' ORDER BY CreatedDate DESC";
        AppUser user = TestContext.getCurrentLocalization() == InterfaceLanguage.JAPANESE ? AppUser.CASE_INTAKE_JAPAN_SUPERVISOR : AppUser.CASE_INTAKE_US_SUPERVISOR;
        return WSC.queryAsUser(query, user)[0].getSObjectField(IntakeFields.NAME.getName()).toString();
    }
    @Override
    public boolean checkIfIntakeIsAccessibleAndHasCaseTypeNonEmpty(String intakeName, AppUser user) {
        String query = "SELECT " + IntakeFields.NAME.getName() + " FROM " + IntakeFields.INTAKE_SOBJECT_NAME
                + " WHERE " + IntakeFields.NAME.getName() + " = '" + intakeName
                + "' AND " + IntakeFields.CASE_TYPE.getName() + " != null"
                + " ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, user).length > 0;
    }
    @Override
    public boolean checkIfIntakeIsAccessibleAndHasCaseTypeNonEmpty(String intakeName) {
        String query = "SELECT " + IntakeFields.NAME.getName() + " FROM " + IntakeFields.INTAKE_SOBJECT_NAME
                + " WHERE " + IntakeFields.NAME.getName() + " = '" + intakeName
                + "' AND " + IntakeFields.CASE_TYPE.getName() + " != null"
                + " ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER).length > 0;
    }
    @Override
    public String getJustificationByIntakeId(String intakeId, AppUser user) {
        String query = "SELECT " + IntakeFields.JUSTIFICATION_OTHER.getName() + " FROM " + IntakeFields.INTAKE_SOBJECT_NAME
                + " WHERE " + IntakeFields.ID.getName() + " = '" + intakeId + "' ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, user)[0].getSObjectField(IntakeFields.JUSTIFICATION_OTHER.getName()).toString();
    }
    public String getInvalidIntakeId(AppUser user) {
        String query = "SELECT " + IntakeFields.ID.getName() + " FROM " + IntakeFields.INTAKE_SOBJECT_NAME
                + " WHERE " + IntakeFields.IS_STATUS_INVALID.getName() + " = true"
                + " ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, user)[0].getId();
    }

    @Override
    public String getRandomIntakeId(AppUser user) {
        String query = "SELECT " + IntakeFields.ID.getName() + " FROM " + IntakeFields.INTAKE_SOBJECT_NAME
                + " ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, user)[0].getId();
    }
}
