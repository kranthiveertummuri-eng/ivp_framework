package compute;

import component.ApiServices;
import data.SystemProperties;
import data.picklists.MDNStatusSnowflake;
import io.restassured.response.Response;
import org.apache.commons.lang3.RandomStringUtils;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.UUID;

import static data.SystemProperties.*;
import static data.SystemProperties.FILE_SEPERATOR;

public class ComputeAPI {

    static String AUTH_TOKEN = SystemProperties.getValue("compute_api_box_auth_token");
    static String URI = SystemProperties.getValue("compute_api_url");
    ApiServices api = new ApiServices();
    private static final DateTimeFormatter MDN_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-mm-dd hh:mm:ss");

    public static HashMap<String, String> headers() {
        HashMap<String, String> headersMap = new HashMap<String, String>();
        headersMap.put("transaction-id", UUID.randomUUID().toString());
        headersMap.put("system-name", PTE_CODE);
        headersMap.put("sender-id", "senderRoutingForTesting");
        headersMap.put("receiver-id", "recevierRoutingForTesting");
        headersMap.put("file-type", "File");
        headersMap.put("Authorization", AUTH_TOKEN);
        headersMap.put("status", "File Recevied");

        return headersMap;
    }
    public Response createInbox(String xmlFilePath) {
        File attachmentXml= new File(xmlFilePath);
        return createInbox(attachmentXml);
    }
    public Response createInbox(File xmlFile) {
        HashMap<String, String> headersMap = ComputeAPI.headers();
        return api.postServiceCreateInboxWithCompute(URI,headersMap, xmlFile);
    }
    public static HashMap<String, String> intakeUpdateHeaders() {
        HashMap<String, String> headersMap = new HashMap<String, String>();
        headersMap.put("transaction-id", "test-" + RandomStringUtils.randomNumeric(5, 5));
        headersMap.put("system-name", PTE_CODE);
        headersMap.put("sender-id", "ARG_LSTS1E1_SITH0001_JSON");
        headersMap.put("receiver-id", "IVP_LSTS1E1_SITH0001_JSON");
        headersMap.put("file-type", "File");
        headersMap.put("Authorization", AUTH_TOKEN);
        headersMap.put("status", "File Recevied");
        return headersMap;
    }
    public Response updateIntakeStatus(File xmlFile) {
        HashMap<String, String> headersMap = ComputeAPI.intakeUpdateHeaders();
        return api.postServiceCreateInboxWithCompute(URI,headersMap, xmlFile);
    }


    public static HashMap<String, String> mdnHeaders(String mdnStatus, String inboxNumber) {
        HashMap<String, String> headersMap = new HashMap<String, String>();
        headersMap.put("transaction-id", "test-" + RandomStringUtils.randomNumeric(5, 5));
        headersMap.put("system-name", PTE_CODE);
        headersMap.put("sender-id", "senderRoutingForTesting");
        headersMap.put("receiver-id", "recevierRoutingForTesting");
        headersMap.put("file-type", "File");
        headersMap.put("Authorization", AUTH_TOKEN);
        headersMap.put("status", mdnStatus);
        headersMap.put("external-tid", "{tid}_INT_" + inboxNumber);
        headersMap.put("datetime", LocalDateTime.now().format(MDN_TIME_FORMAT));

        return headersMap;
    }

    public void updateMDNStatus(String inboxNumber, MDNStatusSnowflake mdnStatus) {
        final File txtAttachment = new File(RESOURCES_FOLDER_PATH + FILE_SEPERATOR + "queryLetter" + FILE_SEPERATOR + "testFile.txt");
        HashMap<String, String> headersMap = ComputeAPI.mdnHeaders(mdnStatus.getComputeValue(), inboxNumber);
        api.postServiceCreateInboxWithCompute(URI,headersMap, txtAttachment);
    }
}
