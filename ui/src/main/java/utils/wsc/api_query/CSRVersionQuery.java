package utils.wsc.api_query;

import data.SystemProperties;
import data.sobjectfields.CSRVersionFields;
import data.enums.AppUser;
import utils.wsc.WSC;

import static data.sobjectfields.CSRVersionFields.INITAL_PARTNER_RECEIPT_DATE;
import static data.sobjectfields.CSRVersionFields.LATEST_PARTNER_RECEIPT_DATE;


public class CSRVersionQuery implements ICSRVersionQuery {

    private static String getFieldById(String contextRecordID, CSRVersionFields field) {
        String reorderQuery = "SELECT " + field.getName() + " FROM " + CSRVersionFields.S_OBJECT_NAME + " where " + CSRVersionFields.ID.getName() + " ='" + contextRecordID + "'";
        String result = WSC.queryAsIntakeSupervisor(reorderQuery)[0].getField(field.getName()).toString();
        return result;
    }

    private static String getFieldByCaseId(String caseId, CSRVersionFields field) {
        String query = "SELECT " + field.getName() + " FROM " + CSRVersionFields.S_OBJECT_NAME + " where " + CSRVersionFields.CASE_ID.getName() + " ='" + caseId + "'";
        String result = WSC.queryAsUser(query, AppUser.CASE_PROCESSING_SUPERVISOR)[0].getField(field.getName()).toString();
        return result;
    }

    private static String getFieldByIntakeId(String intakeId, CSRVersionFields field) {
        final String intakeChildOfCSRField = SystemProperties.NAMESPACE_CORE + "__CSR__r." + SystemProperties.NAMESPACE_CI + "__Intake__c";
        String query = "SELECT " + field.getName() + " FROM " + CSRVersionFields.S_OBJECT_NAME + " where " + intakeChildOfCSRField + " ='" + intakeId + "'";
        String result = WSC.queryAsUser(query, AppUser.CASE_INTAKE_US_SUPERVISOR)[0].getField(field.getName()).toString();
        System.out.println(result);
        return result;
    }

    private static String getFieldByIntake(String intakeId, CSRVersionFields field) {
        final String intakeChildOfCSRField = SystemProperties.NAMESPACE_CORE + "__CSR__r." + SystemProperties.NAMESPACE_CI + "__Intake_Name__c";
        String query = "SELECT " + field.getName() + " FROM " + CSRVersionFields.S_OBJECT_NAME + " where " + intakeChildOfCSRField + " ='" + intakeId + "'";
        String result = WSC.queryAsUser(query, AppUser.CASE_INTAKE_US_SUPERVISOR)[0].getField(field.getName()).toString();
        System.out.println(result);
        return result;
    }

    @Deprecated
    public static String getMRDByIdD(String id) {
        return getFieldById(id, CSRVersionFields.MANUFACTURER_RECEIPT_DATE);
    }

    @Deprecated
    public static String getLRDByIdD(String id) {
        return getFieldById(id, CSRVersionFields.LOCAL_RECEIPT_DATE);
    }

    @Deprecated
    public static String getCRDByIdD(String id) {
        return getFieldById(id, CSRVersionFields.CENTRAL_RECEIPT_DATE);
    }

    @Deprecated
    public static String getMRDByCaseIdD(String caseId) {
        return getFieldByCaseId(caseId, CSRVersionFields.MANUFACTURER_RECEIPT_DATE);
    }

    @Deprecated
    public static String getLRDByIntakeIdD(String intakeId) {
        return getFieldByIntakeId(intakeId, CSRVersionFields.LOCAL_RECEIPT_DATE);
    }

    @Deprecated
    public static String getMRDByIntakeIdD(String intakeId) {
        return getFieldByIntakeId(intakeId, CSRVersionFields.MANUFACTURER_RECEIPT_DATE);
    }

    @Deprecated
    public static String getCRDByIntakeIdD(String intakeId) {
        return getFieldByIntakeId(intakeId, CSRVersionFields.CENTRAL_RECEIPT_DATE);
    }

    @Override
    public String getMRDById(String id) {
        return getMRDByIdD(id);
    }

    @Override
    public String getLRDById(String id) {
        return getLRDByIdD(id);
    }

    @Override
    public String getCRDById(String id) {
        return getCRDByIdD(id);
    }

    @Override
    public String getMRDByCaseId(String caseId) {
        return getMRDByCaseIdD(caseId);
    }

    @Override
    public String getLRDByIntakeId(String intakeId) {
        return getLRDByIntakeIdD(intakeId);
    }
    @Override
    public String getInitialPartnerReceiptDateByIntakeId(String intake) {
        return getFieldByIntake(intake,INITAL_PARTNER_RECEIPT_DATE);
    }

    @Override
    public String getLatestPartnerReceiptDateByIntakeId(String intake) {
        return getFieldByIntake(intake, LATEST_PARTNER_RECEIPT_DATE);
    }

    @Override
    public String getMRDByIntakeId(String intakeId) {
        return getLRDByIntakeIdD(intakeId);
    }

    @Override
    public String getCRDByIntakeId(String intakeId) {
        return getCRDByIntakeIdD(intakeId);
    }

}
