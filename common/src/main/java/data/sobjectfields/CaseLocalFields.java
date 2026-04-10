package data.sobjectfields;

import utils.TestContext;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CaseLocalFields implements SObjectFields {
    ID("Id", "Id"),
    RECORD_TYPE_ID("RecordTypeId", "RecordTypeId"),
    CASE_CAUSALITY(NAMESPACE_CORE + "__Case_Causality_v1__c", "Case Causality"),
    CASE_LISTEDNESS(NAMESPACE_CORE + "__Case_Listedness_v1__c", "Case Listedness"),
    CASE_SERIOUS(NAMESPACE_CORE + "__Case_Serious__c", "Case Serious?"),
    CASE_VERSION(NAMESPACE_CORE + "__Initial_Follow_up__c", "Case Version"),
    CSR_LOCAL_ID(NAMESPACE_CORE + "__CSR_Local_ID__c", "CSR Local ID"),
    COUNTRY_OF_INCIDENCE(NAMESPACE_CORE + "__Country_of_Incidence__c", "Country of Incidence"),
    LOCAL_LANGUAGE_FOR_REPORTING(NAMESPACE_CORE + "__Language__c", "Local Language for Reporting"),
    MANUFACTURER_RECEIPT_DATE(NAMESPACE_CORE + "__Manufacturer_Receipt_Date__c", "Manufacturer Receipt Date"),
    MEDICALLY_CONFIRMED(NAMESPACE_CORE + "__Medically_Confirmed_v1__c", "Medically Confirmed"),
    PRIMARY_REPORTER_COUNTRY(NAMESPACE_CORE + "__Primary_Reporter_Country__c", "Primary Reporter Country");

    public static final String CASE_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Local__c";

    private String name;
    private String label;

    CaseLocalFields(String name, String label) {
        this.name = name;
        this.label = label;
    }

    @Override
    public String getName() {
        return name.replace("_LOCALIZED", TestContext.getLocalizationPrefix().toUpperCase());
    }

    @Override
    public String getLabel() {
        return label;
    }

}
