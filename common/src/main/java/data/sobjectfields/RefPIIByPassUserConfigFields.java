package data.sobjectfields;

import helpers.EnvironmentHelper;

public enum RefPIIByPassUserConfigFields implements SObjectFields {
    ID("Id", "Id"),
    USER_NAME(EnvironmentHelper.ENV.getCoreNameSpace()+"__User__r.Username","User Name");
    public static final String REF_PII_BY_PASS_USER_CONFIG_SOBJECT = EnvironmentHelper.ENV.getCoreNameSpace()+
            "__Ref_PII_Bypass_User_Config__c";
    private String name;
    private String label;

    RefPIIByPassUserConfigFields(String name, String label) {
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
