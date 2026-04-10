package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefReporterQualificationFields implements SObjectFields {

    ID("Id", "Id"),
    REPORTER_QUALIFICATION_EN(NAMESPACE_CORE + "__Reporter_Qualification_EN__c", "Reporter Qualification");

    public static final String REF_REPORTER_QUALIFICATION_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Reporter_Qualification__c";
    private final String name;
    private final String label;

    RefReporterQualificationFields(String name, String label) {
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

