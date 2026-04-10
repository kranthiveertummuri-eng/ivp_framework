package data.sobjectfields;

import static data.SystemProperties.NAMESPACE_CORE;

public enum UserFields implements SObjectFields {
    ID("Id", "Id"),
    USERNAME("Username", "Username"),
    NAME("Name", "Name"),
    EMAIL("Email", "Email"),
    BUSINESS_UNIT(NAMESPACE_CORE + "__Business_Unit__c", "Business Unit"),
    TIME_ZONE_SID_KEY("TimeZoneSidKey", "TimeZoneSidKey");

    public static final String S_OBJECT_NAME = "User";
    private String name;
    private String label;

    UserFields(String name, String label) {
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
