package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum RefPartyAssociationFields implements SObjectFields {

    ID("Id", "Id"),
    SENDER_ID(NAMESPACE_CORE+"__Sender_Id__c","Sender ID"),
    RECEIVER_ID(NAMESPACE_CORE + "__Receiver_Id__c", "Receiver ID"),
    RECEIVER_NAME(NAMESPACE_CORE+"__Receiver_Name__c","Receiver Name"),
    REPORT_FORM_NAME(NAMESPACE_CORE+"__Report_Form_Name__c","Report Form Name"),
    REPORT_FORM(NAMESPACE_CORE+"__Report_Form__c","Report Form"),
    APPLICATION_NAME(NAMESPACE_CORE+"__Application_Name__c","Application Name"),
    CODE(NAMESPACE_CORE+"__Code__c","Code"),
    NAME(NAMESPACE_CORE+"__Name_EN__c","Name"),
    DISPLAY(NAMESPACE_CORE+"__Display__c","Display");

    public static final String REF_PARTY_ASSOCIATION_SOBJECT_NAME = NAMESPACE_CORE + "__Ref_Party_Association__c";
    private final String name;
    private final String label;

    RefPartyAssociationFields(String name, String label) {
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
