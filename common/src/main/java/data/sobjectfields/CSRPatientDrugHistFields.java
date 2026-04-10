package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum CSRPatientDrugHistFields implements SObjectFields {

    CASE_NUMBER(NAMESPACE_CORE + "__CaseNumber__c", "Case Number"),
    START_DATE(NAMESPACE_CORE + "__Start_Date__c", "Start Date"),
    END_DATE(NAMESPACE_CORE + "__End_Date__c", "End Date"),
    GENERIC_NAME_EN(NAMESPACE_CORE + "__Generic_Name_EN__c", "Generic Name"),
    INDICATION_AS_REPORTED_EN(NAMESPACE_CORE + "__Indication_As_Reported_EN__c", "Indication As Reported"),
    INDICATION_CODING_METHOD(NAMESPACE_CORE + "__Indication_Coding_Method__c", "Indication Coding Method"),
    INDICATION_CODING_STATUS(NAMESPACE_CORE + "__Indication_Coding_Status__c", "Indication Coding Status"),
    MEDDRA_REF_ID(NAMESPACE_CORE + "__Indication_MedDRA_Ref_Id__c", "Indication MedDRA Ref Id"),
    MEDICINAL_PRODUCT_ID(NAMESPACE_CORE + "__Medicinal_Product_Id__c", "Medicinal Product Id"),
    PATIENT_ID(NAMESPACE_CORE + "__Patient__c", "Patient"),
    PRODUCT_CODING_METHOD(NAMESPACE_CORE + "__Product_Coding_Method__c", "Product Coding Method"),
    PRODUCT_CODING_STATUS(NAMESPACE_CORE + "__Product_Coding_Status__c", "Product Coding Status"),
    PRODUCT_DICTIONARY_NAME(NAMESPACE_CORE + "__Product_Dictionary_Name__c", "Product Dictionary Name"),
    PRODUCT_NAME_AS_REPORTED_EN(NAMESPACE_CORE + "__Product_Name_As_Reported_EN__c", "Product Name As Reported"),
    PRODUCT_NAME_EN(NAMESPACE_CORE + "__Product_Name_EN__c", "Product Name"),
    RECORD_TYPE_ID( "RecordTypeId", "RecordTypeId");
    private String name;
    private String label;

    public static final String CSR_PATIENT_DRUG_HISTORY_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Patient_Drug_Hist__c";

    CSRPatientDrugHistFields(String name, String label) {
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
