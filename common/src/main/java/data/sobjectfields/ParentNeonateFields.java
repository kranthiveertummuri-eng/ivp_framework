
package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum ParentNeonateFields implements SObjectFields {

    ID("Id", "Id"),
    NEONATE_NUMBER(NAMESPACE_CORE + "__Sort_Order_v1__c", "Neonate Number"),
    DELIVERY_DATE(NAMESPACE_CORE + "__Delivery_Date__c", "Delivery Date");

    public static final String PARENT_PRODUCT_HISTORY_OBJECT_NAME = NAMESPACE_CORE + "__CSR_Parent_Drug_Hist__c";
    private String name;
    private String label;

    ParentNeonateFields(String name, String label) {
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
