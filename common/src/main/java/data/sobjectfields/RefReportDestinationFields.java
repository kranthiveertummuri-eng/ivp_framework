package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefReportDestinationFields implements SObjectFields {

    ID("Id", "Id"),
    DESTINATION_NAME_EN(NAMESPACE_CORE + "__Name_EN__c", "Destination Name"),
    ACTIVE_DATE(NAMESPACE_CORE+"__Active_Date_v1__c","Active Date");
    public static final String REF_REPORT_DESTINATION_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Party__c";
    private final String name;
    private final String label;

    RefReportDestinationFields(String name, String label) {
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
