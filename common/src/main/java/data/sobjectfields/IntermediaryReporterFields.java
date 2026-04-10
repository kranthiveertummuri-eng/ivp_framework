package data.sobjectfields;

import db.labels.UiSheetLabelsFromSnowflake;

import static data.SystemProperties.NAMESPACE_CORE;

public enum IntermediaryReporterFields implements SObjectFields {
    ID("Id", null);

    public static final String INTERMEDIARY_REPORTER_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Intermediary_Reporter__c";
    private final String name;
    private final UiSheetLabelsFromSnowflake label;

    IntermediaryReporterFields(String name, UiSheetLabelsFromSnowflake label) {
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

