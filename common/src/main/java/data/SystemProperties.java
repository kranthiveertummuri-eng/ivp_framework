package data;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import static java.lang.System.getProperty;

public interface SystemProperties {
    String DRIVER_TYPE = getProperty("driver.type", "CHROME");

    String BROWSER_VERSION = System.getProperty("browser.version", "124");

    String REMOTE_DRIVER_TYPE = getProperty("remote.driver.type");
    String REMOTE_URL = getProperty("remote.url");
    boolean SCREENSHOT_ON_EVERY_STEP = Boolean.parseBoolean(getProperty("screenshot_on_every_step"));
    boolean SCREENSHOT_ON_VERIFICATION = Boolean.parseBoolean(getProperty("screenshot_verification"));
    String PARALLEL_MODE = getProperty("parallel.mode");
    String SUITENAME = System.getProperty("suite", "Regression");
    String FILE_SEPERATOR = System.getProperty("file.separator");
    String SYNAPSERT_TOKEN = getProperty("synapsert.token");
    String DOWNLOAD_FOLDER_PATH = System.getProperty("user.dir") + FILE_SEPERATOR + "Artifacts" + FILE_SEPERATOR;
    String SELENOID_HOST = getProperty("selenoid.host");
    String THREAD_COUNT = getProperty("thread.count");
    String RETRY_COUNT = getProperty("retry_count");
    String LOCATION_PROFILE = getProperty("location.profile");
    String MULESOFT_ENDPOINT_URL = getProperty("mulesoft.endpoint.url");
    String MULESOFT_CLIENT = getProperty("mulesoft.client");
    String MULESOFT_SECRET = getProperty("mulesoft.secret");
    String PACKAGE_NAME = getProperty("package.name");
    String SITE_LABEL = getProperty("site.label");
    String ENV = getProperty("environment");
    boolean FEATURE_CHECKPOINT = Boolean.parseBoolean(getProperty("feature.checkpoint"));

    String PTE_CODE = System.getProperty("environment", "SITH0001");

    String environmentName = PTE_CODE;

    //PROJECT FOLDER PATHS
    String USERDIR = new File(System.getProperty("user.dir") + FILE_SEPERATOR + "src").exists() ? System.getProperty("user.dir") : System.getProperty("user.dir") + FILE_SEPERATOR + "tests" + FILE_SEPERATOR;
    String TESTS_ARTIFACTS_FOLDER_PATH = USERDIR + FILE_SEPERATOR + "Artifacts" + FILE_SEPERATOR;
    String TARGET_FOLDER_PATH = USERDIR + FILE_SEPERATOR + "target" + FILE_SEPERATOR;
    String RESOURCES_FOLDER_PATH = USERDIR + FILE_SEPERATOR + "src"
            + FILE_SEPERATOR + "test" + FILE_SEPERATOR + "resources" + FILE_SEPERATOR;
    String ENVIRONMENT_PROPERTIES_FOLDER_PATH = RESOURCES_FOLDER_PATH + "EnvironmentProperties" + FILE_SEPERATOR;
    String SF_URL = getValue("sf_url");
    String EMAIL_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER = "EmailAttachments" + FILE_SEPERATOR;
    String EMAIL_ATTACHMENTS_FOLDER_PATH  = RESOURCES_FOLDER_PATH + EMAIL_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER;
    String E2B_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER = "E2BAttachments" + FILE_SEPERATOR + "XmlFiles" + FILE_SEPERATOR;
    String E2B_ATTACHMENTS_FOLDER_PATH = RESOURCES_FOLDER_PATH + E2B_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER;
    String DIFFERENT_EXTENSION_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER = "DifferentExtensionSamples" + FILE_SEPERATOR ;
    String DIFFERENT_EXTENSION_ATTACHMENTS_FOLDER_PATH = RESOURCES_FOLDER_PATH + DIFFERENT_EXTENSION_ATTACHMENTS_FOLDER_PATH_FROM_RESOURCES_FOLDER ;
    String SNOWFLAKE_FOLDER_PATH = RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "snowflake" + FILE_SEPERATOR;
    String TRANSLATIONS_FOLDER_PATH = TESTS_ARTIFACTS_FOLDER_PATH + FILE_SEPERATOR + "translations" + FILE_SEPERATOR;

    String SUITE_NAME = System.getProperty("suite", "Smoke");
    String DEFAULT_USER = System.getProperty("default.user", "true");
    int CASE_COMPARISON_SECTION_COUNT = "V6".equals(getValue("release")) ? 7 : 8;

    String SANDBOX_ENV = getValue("sandbox_env");
    String NAMESPACE_CORE = getValue("core_namespace");
    String NAMESPACE_CI = getValue("ci_namespace");
    String NAMESPACE_CS = getValue("cs_namespace");

    String CORE_PACKAGE = NAMESPACE_CORE;
    String IN_PACKAGE = NAMESPACE_CI;
    String CS_PACKAGE = NAMESPACE_CS;

    String SFDX_SET_INSTANCE_URL = "cmd /c sfdx force:config:set instanceUrl={InstanceUrl} --global";
    String SFDX_GET_CASE_WORKFLOW_STATE_ID = "cmd /c sfdx force:data:soql:query -u{SessionId} -q \"SELECT ID FROM {CorePackage}__Ref_Workflow_State__c where " +
            "{CorePackage}__State_EN__c='{WorkflowState}'\"";
    String SFDX_GET_CASE_WORKFLOW_STATE_CODE = "cmd /c sfdx force:data:soql:query -u{SessionId} -q \"SELECT " + CORE_PACKAGE + "__Code__c FROM " + CORE_PACKAGE + "__Ref_Workflow_State__c where " +
            "" + CORE_PACKAGE + "__State_EN__c='{WorkflowState}'\"";
    String REMOTE_DRIVER_STATUS = System.getProperty("remote.driver.status", "DISABLED");

    String EMAILINTAKE_FROMEMAILADDRESS = "svtiqvia@gmail.com";
    String EMAILINTAKE_FROMEMAILADDRESSPASSWORD = "zuadtsqpkkvyvsuy";
    String EMAILINTAKE_HOST = "smtp.gmail.com";
    String BOX_FOLDER_URI = SystemProperties.getValue("box_folder_url");
    String BOX_USER_ID = SystemProperties.getValue("box_userid");
    String BOX_AUTH_TOKEN = SystemProperties.getValue("box_auth_token");
    String BOX_X_IVP_PTE_CODE = SystemProperties.getValue("box_x-ivp-pte-code");
    public static String getValue(String valueToGet) {
        String javaFilePath = ENVIRONMENT_PROPERTIES_FOLDER_PATH + environmentName + ".properties";
//        String javaFilePath = RESOURCES_FOLDER_PATH + "EnviromentProperties" + FILE_SEPERATOR + environmentName + ".properties";

        FileReader reader = null;
        String value = null;
        try {
            reader = new FileReader(javaFilePath);
            Properties p = new Properties();
            p.load(reader);
            value = p.getProperty(valueToGet);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return value;
    }


}
