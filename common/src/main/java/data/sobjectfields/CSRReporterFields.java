package data.sobjectfields;

import db.labels.UiSheetLabelsFromSnowflake;

import static data.SystemProperties.NAMESPACE_CORE;
import static db.labels.UiSheetLabelsFromSnowflake_A_C.*;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.*;

public enum CSRReporterFields implements SObjectFields {
    CALCULATED_QUALIFICATION(NAMESPACE_CORE + "__Calculated_Qualification__c", QUALIFICATION__REPORTER__NA),
    CITY_JA(NAMESPACE_CORE + "__City_JA__c", CITY__REPORTER__NA),
    CORRESPONDENCE_CONTACT(NAMESPACE_CORE + "__Correspondence_Contact__c", CONTACT_FOR_CORRESPONDENCE__REPORTER__NA),
    COUNTRY(NAMESPACE_CORE + "__Calculated_Country__c", COUNTRY__REPORTER__NA),
    COUNTY_JA(NAMESPACE_CORE + "__County_JA__c", COUNTY__REPORTER__NA),
    CASE_ID(NAMESPACE_CORE + "__CSR__c", null),
    CASE_NUMBER(NAMESPACE_CORE + "__CaseNumber__c", null),
    DEPARTMENT_JA(NAMESPACE_CORE + "__Department_JA__c", DEPARTMENT__REPORTER__NA),
    EMAIL_ADDRESS(NAMESPACE_CORE + "__Email_Address__c", EMAIL_ADDRESS__REPORTER__NA),
    FAX(NAMESPACE_CORE + "__Fax__c", FAX_NUMBER__REPORTER__NA),
    FIRST_NAME_JA(NAMESPACE_CORE + "__First_Name_JA__c", FIRST_NAME__REPORTER__NA),
    FIRST_NAME_EN(NAMESPACE_CORE + "__First_Name_EN__c", FIRST_NAME__REPORTER__NA),
    HEALTH_CARE_PROFESSIONAL(NAMESPACE_CORE + "__Health_Care_Professional__c", HEALTH_CARE_PROFESSIONAL__REPORTER__NA),
    ID("Id", null),
    INSTITUTION_ID(NAMESPACE_CORE + "__Institution_Id__c", INSTITUTION_ID__REPORTER__NA),
    LAST_NAME_JA(NAMESPACE_CORE + "__Last_Name_JA__c", LAST_NAME__REPORTER__NA),
    LAST_NAME_EN(NAMESPACE_CORE + "__Last_Name_EN__c", LAST_NAME__REPORTER__NA),
    MIDDLE_NAME_EN(NAMESPACE_CORE + "__Middle_Name_EN__c", MIDDLE_NAME__REPORTER__NA),
    ORGANIZATION_JA(NAMESPACE_CORE + "__Organization_JA__c", ORGANIZATION_INSTITUTION__REPORTER__NA),
    PHONE_NUMBER(NAMESPACE_CORE + "__Phone_Number__c", PHONE_NUMBER__REPORTER__NA),
    POST_CODE(NAMESPACE_CORE + "__Post_Code__c", POSTAL_CODE__REPORTER__NA),
    PRIMARY_REPORTER(NAMESPACE_CORE + "__Primary_Reporter__c", PRIMARY_REPORTER__REPORTER__NA),
    PROTECT_CONFIDENTIALITY(NAMESPACE_CORE + "__Protect_Confidentiality__c", PROTECT_CONFIDENTIALITY__REPORTER__NA),
    QUALIFICATION_ID(NAMESPACE_CORE + "__Qualification__c", QUALIFICATION__REPORTER__NA),
    QUALIFICATION_DETAIL(NAMESPACE_CORE + "__Qualification_Detail__c", QUALIFICATION_DETAIL__REPORTER__NA),
    REPORTER_ID(NAMESPACE_CORE + "__Reporter_Id__c", REPORTER_ID__REPORTER__NA),
    STATE_OR_PROVINCE_JA(NAMESPACE_CORE + "__State_JA__c", STATE_OR_PROVINCE__REPORTER__NA),
    STREET_ADDRESS_JA(NAMESPACE_CORE + "__Street_Address_JA__c", STREET_ADDRESS__REPORTER__NA),
    STREET_ADDRESS_2_JA(NAMESPACE_CORE + "__Street_Address2_JA__c", STREET_ADDRESS_2__REPORTER__NA),
    TITLE(NAMESPACE_CORE + "__Calculated_Title__c", TITLE_SALUTATION__REPORTER__NA);

    public static final String CSR_REPORTER_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Reporter__c";
    private final String name;
    private final UiSheetLabelsFromSnowflake label;

    CSRReporterFields(String name, UiSheetLabelsFromSnowflake label) {
        this.name = name;
        this.label = label;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getLabel() {
        return label.getLocalizedLabel();
    }

}

