
package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum NeonatesFields implements SObjectFields {

    ID("Id", "Id"),
    NEONATE_NUMBER("DIVPBASE__Sort_Order_v1__c", "Neonate Number"),
    END_DATE(NAMESPACE_CORE + "__Delivery_Date__c", "Delivery Date");

    public static final String NEONATE_OBJECT_NAME = NAMESPACE_CORE + "__CSR_Parent_Neonate__c";
    private String name;
    private String label;

    NeonatesFields(String name, String label) {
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
