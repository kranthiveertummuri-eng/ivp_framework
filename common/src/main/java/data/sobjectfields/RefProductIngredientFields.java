package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefProductIngredientFields implements SObjectFields {

    DISPLAY(NAMESPACE_CORE + "__Display__c",null),
    INGREDIENT_NAME_FORMULA(NAMESPACE_CORE + "__Ingredient_Name_Formula__c",null),
    PRODUCT_NAME(NAMESPACE_CORE + "__Product_Name__c",null);

    public static final String REF_PRODUCT_INGREDIENT_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Product_Ingredient__c";
    private final String name;
    private final String label;

    RefProductIngredientFields(String name, String label) {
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
