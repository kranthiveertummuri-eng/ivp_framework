package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefPartyFields implements SObjectFields {

    ID("Id", "Id"),
    NAME_EN(NAMESPACE_CORE+"__Name_EN__c","Name"),
    BUSINESS_UNIT_CODE(NAMESPACE_CORE+"__Business_Unit__r."+NAMESPACE_CORE+"__Code_v1__c", "Business Unit Code");

    public static final String REF_PARTY_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Party__c";
    private final String name;
    private final String label;

    RefPartyFields(String name, String label) {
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
