package utils.wsc.api_query;

import com.sforce.soap.partner.sobject.SObject;
import data.SystemProperties;
import data.picklists.CaseStatus;
import data.sobjectfields.CSRProdReactionFields;
import data.sobjectfields.ListednessFields;
import data.sobjectfields.RefPIIByPassUserConfigFields;
import data.sobjectfields.CSRReferenceFields;
import lombok.extern.java.Log;
import utils.TestContext;
import data.enums.AppUser;
import utils.wsc.WSC;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static data.sobjectfields.CaseFields.*;

@Log
public class CaseQuery implements ICaseQuery {

    public static String getCaseIdByCaseNumberAndStatus(String caseNumber, AppUser userToQuery, String status) {
        try {
            String query = "SELECT Id FROM Case WHERE " + SystemProperties.CORE_PACKAGE + "__CSR_Number__c='" + caseNumber + "' AND " + SystemProperties.CORE_PACKAGE + "__Initial_FU__c = '" + status + "' ORDER BY CreatedDate DESC";
            String caseId = WSC.queryAsUser(query, userToQuery)[0].getId();
            log.info("CaseId: " + caseId);
            return caseId;
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            e.getMessage();
            return null;
        }
    }

    public static String getIntakeIdByIntakeNumber(String intakeNumber, AppUser userToQuery) {
        try {
            String query = "SELECT Id FROM " + SystemProperties.IN_PACKAGE + "__Intake__c WHERE Name = '" + intakeNumber + "' ORDER BY CreatedDate DESC";
            return WSC.queryAsUser(query, userToQuery)[0].getId();
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            return null;
        }
    }

    public static String getIntakeStatusFollowUpNotCreatedByIntakeId(String intakeId, AppUser userToQuery) {
        try {
            String query = "SELECT " + SystemProperties.IN_PACKAGE + "__Is_Status_Follow_Up_Not_Created__c FROM " + SystemProperties.IN_PACKAGE + "__Intake__c WHERE Id = '" + intakeId + "' ORDER BY CreatedDate DESC";
            return WSC.queryAsUser(query, userToQuery)[0].getId();
        } catch (ArrayIndexOutOfBoundsException | NullPointerException e) {
            return null;
        }
    }

    @Override
    public String getCaseIdByCaseNumber(String caseNumber, AppUser user) {
        String query = "SELECT " + ID.getName() + " FROM " + CASE_SOBJECT_NAME
                + " WHERE " + CSR_NUMBER.getName() + " = '" + caseNumber + "' ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, user)[0].getId();
    }
    @Override
    public String getCSRNumberByCaseId(String caseId, AppUser user) {
        String query = "SELECT " + CSR_NUMBER.getName() + " FROM " + CASE_SOBJECT_NAME
                + " WHERE " + ID.getName() + " = '" + caseId + "'";
        return WSC.queryAsUser(query, user)[0].getField(CSR_NUMBER.getName()).toString();
    }
    @Override
    public String getCaseNumberByCSRId(String csrId, AppUser user) {
        String query = "SELECT " + CASE_NUMBER.getName() + " FROM " + CASE_SOBJECT_NAME
                + " WHERE " + ID.getName() + " = '" + csrId + "'";
        return WSC.queryAsUser(query, user)[0].getField(CASE_NUMBER.getName()).toString();
    }
    @Override
    public String getCaseNumberByIntakeId(String intakeId) {
        String query = "SELECT " + CASE_NUMBER.getName() + " FROM " + CASE_SOBJECT_NAME
                + " WHERE " + INTAKE_ID.getName() + " = '" + intakeId + "'";
        return WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER)[0].getField(CASE_NUMBER.getName()).toString();
    }

    @Override
    public String getFirstDueDateByCaseId(String caseId) {
        String query = "SELECT " + FIRST_DUE_DATE.getName() + " FROM " + CASE_SOBJECT_NAME
                + " WHERE " + ID.getName() + " = '" + caseId + "'";
        return WSC.queryAsUser(query, AppUser.CASE_PROCESSING_SUPERVISOR)[0].getField(FIRST_DUE_DATE.getName()).toString();
    }

    @Override
    public String getIdByIntakeId(String intakeId) {
        return getIdByIntakeId(intakeId, TestContext.getAppUser());
    }
    @Override
    public String getIdByIntakeId(String intakeId, AppUser owner) {
        String query = "SELECT " + ID.getName() + " FROM " + CASE_SOBJECT_NAME
                + " WHERE " + INTAKE_ID.getName() + " = '" + intakeId + "'";
        return WSC.queryAsUser(query, owner)[0].getId();
    }

    @Override
    public String getIdByStatus(CaseStatus status) {
        String query = "SELECT " + ID.getName() + " FROM " + CASE_SOBJECT_NAME
                + " WHERE " + STATUS.getName() + " = '" + status.getText() + "' ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0].getId();
    }

    @Override
    public String getCaseOwnerIdById(String id, AppUser user) {
        String query = "SELECT " + CASE_OWNER_ID.getName() + " FROM " + CASE_SOBJECT_NAME
                + " WHERE " + ID.getName() + " = '" + id + "'";
        return WSC.queryAsUser(query, user)[0].getSObjectField(CASE_OWNER_ID.getName()).toString();
    }
    @Override
    public String getMrdJustificationOtherByIntakeName(String intakeName, AppUser user) {
        String query = "SELECT " + MRD_JUSTIFICATION_OTHER_LOCALIZED.getName() + " FROM " + CASE_SOBJECT_NAME
                + " WHERE " + INTAKE_NAME.getName() + " = '" + intakeName + "'";
        return WSC.queryAsUser(query, user)[0].getSObjectField(MRD_JUSTIFICATION_OTHER_LOCALIZED.getName()).toString();
    }

    @Override
    public boolean isUserPIICheckboxSelected(String userName, AppUser userModel) {
        String query = "Select "+ RefPIIByPassUserConfigFields.ID.getName()+"  from "+RefPIIByPassUserConfigFields.REF_PII_BY_PASS_USER_CONFIG_SOBJECT+
                " where " + RefPIIByPassUserConfigFields.USER_NAME.getName() +
                "='"+userName+"'";
        return !(WSC.queryAsUser(query, userModel).length>0);
    }

    @Override
    public String getMRDByCaseId(String id, AppUser user) {
        String query = "SELECT " + MANUFACTURER_RECEIPT_DATE.getName() + " FROM " + CASE_SOBJECT_NAME
                + " WHERE " + ID.getName() + " = '" + id + "'";
        return WSC.queryAsUser(query, user)[0].getSObjectField(MANUFACTURER_RECEIPT_DATE.getName()).toString();
    }
    @Override
    public String getCopiedCaseIdFromCSRNumber(String caseNumber, AppUser user) {
        String query = "Select "+ CSRReferenceFields.REFERENCE_ID.getName() +"  from "+CSRReferenceFields.CSR_REFERENCE_SOBJECT_NAME
                + " where " +CSRReferenceFields.CASE_NUMBER.getName()+"='"+caseNumber+"' and " +
                CSRReferenceFields.CALCULATED_TYPE.getName()+" = 'Case Copy'";
        SObject[] ids =WSC.queryAsUser(query, user);
        if (ids.length>0){
            return ids[0].getSObjectField(CSRReferenceFields.REFERENCE_ID.getName()).toString();
        }else
            return null;
    }

    public  static List<String> getProdReactionIdByCaseId(String caseId, AppUser userModel) {
        String query = "SELECT " + CSRProdReactionFields.ID.getName() + " FROM " + CSRProdReactionFields.CSR_PROD_REACTION_SOBJECT_NAME
                + " WHERE " +CSRProdReactionFields.CSR.getName() + " = '" + caseId + "' ORDER BY LastModifiedDate DESC";
        SObject[] cases =  WSC.queryAsUser(query, userModel);
        return Arrays.stream(cases).map(SObject::getId).collect(Collectors.toList());
    }

    public  static List<String> getListednessIdByCaseNumber(String caseNumber, AppUser userModel) {
        String query = "SELECT " + ListednessFields.ID.getName() + " FROM " + ListednessFields.LISTEDNESS_SOBJECT_NAME
                + " WHERE " +ListednessFields.CASE_NUMBER.getName() + " = '" + caseNumber + "' ORDER BY LastModifiedDate DESC";
        SObject[] cases =  WSC.queryAsUser(query, userModel);
        return Arrays.stream(cases).map(SObject::getId).collect(Collectors.toList());
    }

}