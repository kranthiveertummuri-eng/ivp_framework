package domain.web.pageobjects.components.createCSRWithSnowflake.snowflakeCSRInsertion;

import data.SystemProperties;

public class SetSnowflakeDetailsForEnv {

    public void setSnowflakeDBDetails() {
        switch (SystemProperties.environmentName) {

            case "DIT0":
                System.setProperty("snowflake.dbrole", "ROLE_IVP_DITA_DITA0001_WRITE");
                System.setProperty("snowflake.wareshouse", "WH_IVP_CORE");
                System.setProperty("snowflake.dbschema", "IVP_DITA_DITA0001");
                System.setProperty("snowflake.schematype", "PUBLIC");
                break;

            case "DEV1":
                System.setProperty("snowflake.dbrole", "ROLE_IVP_DEVA_DEVA0001_WRITE");
                System.setProperty("snowflake.wareshouse", "WH_IVP_CORE");
                System.setProperty("snowflake.dbschema", "IVP_DEVA_DEVA0001");
                System.setProperty("snowflake.schematype", "PUBLIC");
                break;

            default:
                System.setProperty("snowflake.dbrole", "ROLE_IVP_DITA_DITA0001_WRITE");
                System.setProperty("snowflake.wareshouse", "WH_IVP_CORE");
                System.setProperty("snowflake.dbschema", "IVP_DITA_DITA0001");
                System.setProperty("snowflake.schematype", "PUBLIC");
                break;
        }
    }
}
