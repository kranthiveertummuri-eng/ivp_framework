package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefCaseCategoryFields implements SObjectFields {
    ID("Id", "Id"),
    CASE_CATEGORY_EN(NAMESPACE_CORE + "__Case_Category_EN__c", "Case Category"),
    CASE_CATEGORY_JA(NAMESPACE_CORE + "__Case_Category_JA__c", "Case Category");
    public static final String REF_CASE_CATEGORY_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Case_Category__c";
    private final String name;
    private final String label;

    RefCaseCategoryFields(String name, String label) {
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
