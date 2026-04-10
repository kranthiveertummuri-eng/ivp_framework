
package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum ParentMedicalHistoryFields implements SObjectFields {

    ID("Id", "Id"),
    CONDITION_TYPE(NAMESPACE_CORE + "__Condition_Type__c", "Condition Type"),
    START_DATE(NAMESPACE_CORE + "__Start_Date__c", "Start Date"),
    END_DATE(NAMESPACE_CORE + "__End_Date__c", "End Date");

    public static final String PARENT_MEDICAL_HISTORY_OBJECT_NAME = NAMESPACE_CORE + "__CSR_Parent_Med_Hist__c";
    private String name;
    private String label;

    ParentMedicalHistoryFields(String name, String label) {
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
