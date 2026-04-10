package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefReportFormFields implements SObjectFields {

    ID("Id", "Id"),
    FORM_NAME_EN(NAMESPACE_CORE + "__Form_Name_EN__c", "Form Name");
    public static final String REF_REPORT_FORM_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Report_Form__c";
    private final String name;
    private final String label;

    RefReportFormFields(String name, String label) {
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
