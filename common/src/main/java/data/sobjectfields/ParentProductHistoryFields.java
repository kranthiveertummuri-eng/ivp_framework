
package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum ParentProductHistoryFields implements SObjectFields {

    ID("Id", "Id"),
    PRODUCT_NAME_AS_REPORTED_EN(NAMESPACE_CORE + "__Product_Name_As_Reported_EN__c", "Product Name As Reported"),
    START_DATE(NAMESPACE_CORE + "__Start_Date__c", "Start Date"),
    END_DATE(NAMESPACE_CORE + "__End_Date__c", "End Date");

    public static final String PARENT_PRODUCT_HISTORY_OBJECT_NAME = NAMESPACE_CORE + "__CSR_Parent_Drug_Hist__c";
    private String name;
    private String label;

    ParentProductHistoryFields(String name, String label) {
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
