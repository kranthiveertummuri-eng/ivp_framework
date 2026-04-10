package data.sobjectfields;

import utils.TestContext;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefCountryFields implements SObjectFields {

    ID("Id", "Id"),

    COUNTRY_NAME_LOCALIZED(NAMESPACE_CORE + "__Country_Name_LOCALIZED__c", "Country EN");
    public static final String REF_COUNTRY_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Country__c";
    private final String name;
    private final String label;

    RefCountryFields(String name, String label) {
        this.name = name;
        this.label = label;
    }

    @Override
    public String getName() {
        return name.replace("_LOCALIZED", TestContext.getLocalizationPrefix().toUpperCase());
    }

    @Override
    public String getLabel() {
        return label;
    }

}
