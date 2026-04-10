package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum ProductDeviceCodeFields implements SObjectFields {
    INVESTIGATOR_TYPE(NAMESPACE_CORE + "__Investigator_Type__c", "Investigator Type"),
    DEVICE_CODING_FIELD(NAMESPACE_CORE + "__Device_Coding_Field__c", "Device Coding Field"),

    TERM_PATH(NAMESPACE_CORE + "__Term_Path__c", "Term Path"),
    CODE_VALUE(NAMESPACE_CORE + "__Code_Value__c", "Code Value");

    public static final String PRODUCT_DEVICE_CODES_SOBJECT_NAME = NAMESPACE_CORE + "__CSR_Product_Device_Coding__c";

    private final String name;
    private final String label;

    ProductDeviceCodeFields(String name, String label) {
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
