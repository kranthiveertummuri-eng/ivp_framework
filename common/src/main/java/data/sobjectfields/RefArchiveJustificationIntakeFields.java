package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefArchiveJustificationIntakeFields implements SObjectFields {

    ID("Id", "Id"),

    JUSTIFICATION_EN(NAMESPACE_CORE + "__Justification_en__c", "");
    public static final String REF_ARCHIVE_JUSTIFICATION_INTAKE = NAMESPACE_CORE + "__Ref_Archive_Justification_Intake__c";
    private final String name;
    private final String label;

    RefArchiveJustificationIntakeFields(String name, String label) {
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
