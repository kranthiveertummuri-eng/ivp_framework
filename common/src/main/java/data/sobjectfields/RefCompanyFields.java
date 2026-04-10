package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefCompanyFields implements SObjectFields {

    ID("Id", "Id"),
    COMPANY_NAME_EN(NAMESPACE_CORE + "__Company_Name_EN__c", "Company Name");
    public static final String REF_COMPANY_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Company__c";
    private final String name;
    private final String label;

    RefCompanyFields(String name, String label) {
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
