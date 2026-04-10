package utils.wsc.api_query;

import com.sforce.soap.partner.sobject.SObject;
import data.enums.AppUser;
import data.sobjectfields.CSRReporterFields;
import utils.wsc.WSC;
import utils.TestContext;

public class CSRReporterQuery implements ICSRReporterQuery {

    @Override
    public SObject getReporterWithNonEmptyContactInformation_JA() {
        String query = "SELECT " + CSRReporterFields.PHONE_NUMBER.getName() + ", " + CSRReporterFields.EMAIL_ADDRESS.getName()
                + " FROM " + CSRReporterFields.CSR_REPORTER_SOBJECT_NAME
                + " WHERE " + CSRReporterFields.PHONE_NUMBER.getName() + " != '' AND "
                + CSRReporterFields.EMAIL_ADDRESS.getName() + " != '' ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0];
    }

    @Override
    public SObject getReporterWithNonEmptyQualificationInformation_JA() {
        String query = "SELECT " + CSRReporterFields.CALCULATED_QUALIFICATION.getName() + ", " + CSRReporterFields.QUALIFICATION_DETAIL.getName() + ", " + CSRReporterFields.HEALTH_CARE_PROFESSIONAL.getName()
                + " FROM " + CSRReporterFields.CSR_REPORTER_SOBJECT_NAME
                + " WHERE " + CSRReporterFields.CALCULATED_QUALIFICATION.getName() + " != '' AND " + CSRReporterFields.QUALIFICATION_DETAIL.getName() + " != '' AND "
                + CSRReporterFields.HEALTH_CARE_PROFESSIONAL.getName() + " != '' ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0];
    }

    @Override
    public SObject getReporterWithNonEmptyInstitutionInformation_JA() {
        String query = "SELECT " + CSRReporterFields.INSTITUTION_ID.getName() + ", " + CSRReporterFields.ORGANIZATION_JA.getName() + ", " + CSRReporterFields.DEPARTMENT_JA.getName()
                + " FROM " + CSRReporterFields.CSR_REPORTER_SOBJECT_NAME
                + " WHERE " + CSRReporterFields.INSTITUTION_ID.getName() + " != '' AND " + CSRReporterFields.ORGANIZATION_JA.getName() + " != '' AND "
                + CSRReporterFields.DEPARTMENT_JA.getName() + " != '' ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0];
    }

    @Override
    public SObject getReporterWithNonEmptyAddressInformation_JA() {
        String query = "SELECT " + CSRReporterFields.STREET_ADDRESS_JA.getName() + ", " + CSRReporterFields.STREET_ADDRESS_2_JA.getName() + ", " + CSRReporterFields.CITY_JA.getName() + ", " + CSRReporterFields.POST_CODE.getName() + ", " + CSRReporterFields.COUNTRY.getName() + ", " + CSRReporterFields.STATE_OR_PROVINCE_JA.getName() + ", " + CSRReporterFields.COUNTY_JA.getName()
                + " FROM " + CSRReporterFields.CSR_REPORTER_SOBJECT_NAME
                + " WHERE " + CSRReporterFields.STREET_ADDRESS_JA.getName() + " != '' AND " + CSRReporterFields.STREET_ADDRESS_2_JA.getName() + " != '' AND " + CSRReporterFields.CITY_JA.getName() + " != '' AND " + CSRReporterFields.POST_CODE.getName() + " != '' AND " + CSRReporterFields.COUNTRY.getName() + " != '' AND " + CSRReporterFields.STATE_OR_PROVINCE_JA.getName() + " != '' AND " + CSRReporterFields.COUNTY_JA.getName() + " != '' "
                + " ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0];
    }

    @Override
    public SObject getReporterWithNonEmptyPersonalInformation_JA() {
        String query = "SELECT " + CSRReporterFields.TITLE.getName() + ", " + CSRReporterFields.FIRST_NAME_JA.getName() + ", " + CSRReporterFields.LAST_NAME_JA.getName() + ", " + CSRReporterFields.REPORTER_ID.getName()
                + " FROM " + CSRReporterFields.CSR_REPORTER_SOBJECT_NAME
                + " WHERE " + CSRReporterFields.TITLE.getName() + " != '' AND " + CSRReporterFields.FIRST_NAME_JA.getName() + " != '' AND " + CSRReporterFields.LAST_NAME_JA.getName() + " != '' AND " + CSRReporterFields.REPORTER_ID.getName() + " != '' "
                + " ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0];
    }

    @Override
    public SObject getReporterWithNonEmpty_Title_City_PhoneNumber_Qualification_InstitutionId_fields_JA() {
        String query = "SELECT " + CSRReporterFields.TITLE.getName() + ", " + CSRReporterFields.CITY_JA.getName() + ", " + CSRReporterFields.PHONE_NUMBER.getName() + ", " + CSRReporterFields.CALCULATED_QUALIFICATION.getName() + ", " + CSRReporterFields.INSTITUTION_ID.getName()
                + " FROM " + CSRReporterFields.CSR_REPORTER_SOBJECT_NAME
                + " WHERE " + CSRReporterFields.TITLE.getName() + " != '' AND " + CSRReporterFields.CITY_JA.getName() + " != '' AND " + CSRReporterFields.PHONE_NUMBER.getName() + " != '' AND " + CSRReporterFields.CALCULATED_QUALIFICATION.getName() +  " != '' AND " + CSRReporterFields.INSTITUTION_ID.getName() + " != '' "
                + " ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0];
    }
    @Override
    public String getReporterIdByEmailAddress(String emailAddress){
        String query = "SELECT " + CSRReporterFields.ID.getName()
                + " FROM " + CSRReporterFields.CSR_REPORTER_SOBJECT_NAME
                + " WHERE " + CSRReporterFields.EMAIL_ADDRESS.getName() + "='" + emailAddress + "'"
                + " ORDER BY CreatedDate DESC";
        return WSC.queryAsUser(query, TestContext.getAppUser())[0].getId();
    }

    @Override
    public String getPrimaryReporterIdByCaseNumber(String caseNumber){
        String query = "SELECT " + CSRReporterFields.ID.getName()
                + " FROM " + CSRReporterFields.CSR_REPORTER_SOBJECT_NAME
                + " WHERE " + CSRReporterFields.CASE_NUMBER.getName() + "='" + caseNumber + "'"
                + " AND " + CSRReporterFields.PRIMARY_REPORTER.getName() + "=" + true;
        return WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER)[0].getId();
    }

    @Override
    public String getReporterIdByCaseNumber(String intakeNumber){
        String query = "SELECT " + CSRReporterFields.ID.getName()
                + " FROM " + CSRReporterFields.CSR_REPORTER_SOBJECT_NAME
                + " WHERE " + CSRReporterFields.CASE_NUMBER.getName() + "='" + intakeNumber + "'";
        return WSC.queryAsUser(query, AppUser.SYSTEM_ADMIN_USER)[0].getId();
    }
}
