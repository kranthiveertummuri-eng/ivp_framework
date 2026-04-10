package data.sobjectfields;

import data.SystemProperties;

public enum ParentFields implements SObjectFields {

    ID("Id", "Id"),
    INITIALS(SystemProperties.NAMESPACE_CORE + "__Initials__c", "Initials"),
    GENDER(SystemProperties.NAMESPACE_CORE + "__Gender__c", "Gender"),
    LAST_MENSTRUAL_PERIOD(SystemProperties.NAMESPACE_CORE + "__LMP_Date__c", "Last Menstrual Period"),
    DATE_OF_BIRTH(SystemProperties.NAMESPACE_CORE + "__Birth_Date__c", "Date of Birth"),
    PREGNANT(SystemProperties.NAMESPACE_CORE + "__Pregnant__c", "Pregnant"),
    DUE_DATE(SystemProperties.NAMESPACE_CORE + "__Due_Date__c", "Due Date");

    public static final String PARENT_OBJECT_NAME = SystemProperties.NAMESPACE_CORE + "__CSR_Parent__c";
    private String name;
    private String label;

    ParentFields(String name, String label) {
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