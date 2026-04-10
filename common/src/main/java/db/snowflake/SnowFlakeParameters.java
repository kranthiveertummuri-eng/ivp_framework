package db.snowflake;


import data.SystemProperties;
import db.queries.SnowFlakeModel;

import java.security.PrivateKey;
import java.util.Properties;

import static net.snowflake.client.core.SFSessionProperty.PRIVATE_KEY_FILE;


public class SnowFlakeParameters {
    private static final String DOMAINNAME = ".snowflakecomputing.com";
    private static final String HEADER = "jdbc:snowflake:";
    //private static final String ACCOUNTNAME = SystemProperties.SNOWFLAKE_ACCOUNTNAME;

    public final String snowFlakeConnectionString() {
        String ACCOUNTNAME = null;
        if(SystemProperties.PTE_CODE.contains("SIT")){
            ACCOUNTNAME = "//ivpmaster_engg_val.us-east-1";
        }else if(SystemProperties.PTE_CODE.contains("DEM")){
            ACCOUNTNAME = "//ivpmaster_sales.us-east-1";
        }
        else
        {
            ACCOUNTNAME = "//ivpmaster_engg_dev.us-east-1";
        }
        return HEADER + ACCOUNTNAME + DOMAINNAME;

    }


    public Properties snowFlakeCredentials(SnowFlakeModel snowFlakeModel) {
        PrivateKey key= KeyReader.getKey();
        Properties prop = new Properties();
        prop.put("user", snowFlakeModel.getUserName());
        prop.put("privateKey", key);
        prop.put("role", snowFlakeModel.getRole());
        prop.put("warehouse",snowFlakeModel.getWarehouse());
        prop.put("db", snowFlakeModel.getDbName());
        prop.put("schema",snowFlakeModel.getSchemaType());

        return prop;

    }

    public Properties snowFlakeParameters() {
        PrivateKey key= KeyReader.getKey();
        Properties prop = new Properties();
        prop.put("user", SystemProperties.getValue("snowflakeusername"));
        prop.put("privateKey", key);
        prop.put("role", SystemProperties.getValue("role_ivp_write"));
        prop.put("warehouse", SystemProperties.getValue("wh_ivp_warehouse"));
        prop.put("db", SystemProperties.getValue("ivp_db"));
        prop.put("schema", SystemProperties.getValue("db_schema"));
        return prop;
    }
}
