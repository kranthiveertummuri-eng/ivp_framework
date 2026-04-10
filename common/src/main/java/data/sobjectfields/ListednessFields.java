package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CI;
import static data.SystemProperties.NAMESPACE_CORE;


public enum ListednessFields implements SObjectFields {


    ID("Id", "Id"),
    CASE_OWNER_ID("OwnerId", "Case Owner"),
    CASE_NUMBER(NAMESPACE_CORE + "__Drug_Reaction__r." + NAMESPACE_CORE+ "__CSR__r." +NAMESPACE_CORE+"__CSR_Number__c", "Case Number"),
    Intake_NUMBER(NAMESPACE_CORE + "__Drug_Reaction__r." + NAMESPACE_CORE+ "__CSR__r." + NAMESPACE_CI+"__Intake__r.Name", "Intake Number"),

    LISTEDNESS_IDS( NAMESPACE_CORE + "__Listedness_v1__c", "Listedness"),
    JUSTIFICATION_TEXT(NAMESPACE_CORE+"__Justification_Text_EN__c","Justification Text"),
    JUSTIFICATION(NAMESPACE_CORE+"__Justification_v1__c", "Justification");


    public static final String LISTEDNESS_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Prod_Reaction_Listedness__c";
    private String name;
    private String label;

    ListednessFields(String name, String label) {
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