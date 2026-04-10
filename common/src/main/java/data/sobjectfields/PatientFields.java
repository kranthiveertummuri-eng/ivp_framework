package data.sobjectfields;

import data.SystemProperties;

import static data.SystemProperties.NAMESPACE_CORE;

public enum PatientFields implements SObjectFields {
    AUTOPSY_DONE(NAMESPACE_CORE + "__Autopsy_Done__c", "Was an Autopsy Performed?"),
    AUTOPSY_RESULTS_AVAILABLE(NAMESPACE_CORE + "__Autopsy_Results_Available__c", "Autopsy Results Available?"),
    ID("Id", "Id"),
    INITIALS(SystemProperties.NAMESPACE_CORE + "__Initials__c", "Initials"),
    FIRST_NAME(SystemProperties.NAMESPACE_CORE + "__First_Name_EN__c", "First Name"),
    MIDDLE_NAME(SystemProperties.NAMESPACE_CORE + "__Middle_Name_EN__c", "Middle Name"),
    LAST_NAME(SystemProperties.NAMESPACE_CORE + "__Last_Name_EN__c", "Last Name"),
    STREET_ADDRESS(SystemProperties.NAMESPACE_CORE + "__Street_Address_EN__c", "Street Address"),
    CITY(SystemProperties.NAMESPACE_CORE + "__City_EN__c", "City"),
    COUNTY(SystemProperties.NAMESPACE_CORE + "__County_EN__c", "County"),
    STATE_OR_PROVINCE(SystemProperties.NAMESPACE_CORE + "__State_Lkup__c", "State or Province"),
    COUNTRY(SystemProperties.NAMESPACE_CORE + "__Country__c", "Country"),
    POSTAL_CODE(SystemProperties.NAMESPACE_CORE + "__Post_Code__c", "Postal Code"),
    PHONE_NUMBER(SystemProperties.NAMESPACE_CORE + "__Phone_Number__c", "Phone Number"),
    EMAIL_ADDRESS(SystemProperties.NAMESPACE_CORE + "__Email_Address__c", "Email Address"),
    AGE(SystemProperties.NAMESPACE_CORE + "__Age__c", "Age"),
    AGE_UNIT_ID(SystemProperties.NAMESPACE_CORE + "__Age_Unit__c", "Age Unit"),
    AGE_GROUP(SystemProperties.NAMESPACE_CORE + "__Age_Group_v1__c", "Age Group"),
    AGE_AT_ONSET_UNIT(SystemProperties.NAMESPACE_CORE + "__Age_Unit_v1__c", "Age at Onset [Unit]"),
    WEIGHT(SystemProperties.NAMESPACE_CORE + "__Weight__c", "Weight"),
    WEIGHT_UNIT(SystemProperties.NAMESPACE_CORE + "__Weight_Unit_v1__c", "Weight [Unit]"),
    DEATH_DATE(SystemProperties.NAMESPACE_CORE + "__Death_Date__c", "Date of Death"),
    GENDER_ID(SystemProperties.NAMESPACE_CORE + "__Gender__c", "Gender"),
    SUBJECT_ID(SystemProperties.NAMESPACE_CORE + "__Subject_Id__c", "Patient / Subject ID"),
    CSR(SystemProperties.NAMESPACE_CORE + "__CSR__c", "CSR"),
    CASE_NUMBER(NAMESPACE_CORE + "__CaseNumber__c", null),
    RECORD_TYPE_ID("RecordTypeId", "RecordTypeId");
    private String name;
    private String label;

    public static final String CSR_PATIENT_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Patient__c";

    PatientFields(String name, String label) {
        this.name = name;
        this.label = label;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getLabel() {
        return label;
    }

}
