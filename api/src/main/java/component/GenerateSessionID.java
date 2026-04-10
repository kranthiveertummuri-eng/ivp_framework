package component;

import component.ApiServices;
import data.SystemProperties;
import io.restassured.response.Response;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.util.HashMap;

public class GenerateSessionID {
    public String token = "";
    public String userTimeZone = "";

    public String generateSessionId(){

        try {
            String responseBodyxmlPath = "sessionId";


            String uri = "https://login.salesforce.com/services/Soap/u/44.0";

            String body = "<?xml version=\"1.0\" encoding=\"utf-8\" ?>\n" +
                    "<env:Envelope xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\"\n" +
                    "              xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n" +
                    "              xmlns:env=\"http://schemas.xmlsoap.org/soap/envelope/\">\n" +
                    "    <env:Body>\n" +
                    "        <n1:login xmlns:n1=\"urn:partner.soap.sforce.com\">\n" +
                    "            <n1:username>{userName}</n1:username>\n" +
                    "            <n1:password>{password}</n1:password>\n" +
                    "        </n1:login>\n" +
                    "    </env:Body>\n" +
                    "</env:Envelope>";

            body = body.replace("{userName}", SystemProperties.getValue("SF_USERNAME_ADMIN"));
            body = body.replace("{password}", SystemProperties.getValue("SF_PASS_ADMIN"));


            HashMap<String, String> headers = new HashMap<>();
            headers.put("SOAPAction","login");

            String contentType = "text/xml";

            ApiServices apiServices = new ApiServices();

            Response response = apiServices.postService(uri,contentType, headers, body);

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();

            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            token = dBuilder.parse(response.asInputStream()).getElementsByTagName(responseBodyxmlPath).item(0)
                    .getTextContent();
            System.out.println("Session ID-->>" + token);
            return token;

        } catch (Exception e) {
            e.getMessage();
            return "";
        }
    }
    public String generateSessionId(String username, String password) {
        try {
            String responseBodyxmlPath = "sessionId";

            String uri = "https://login.salesforce.com/services/Soap/u/44.0";

            String body = "<?xml version=\"1.0\" encoding=\"utf-8\" ?>\n" +
                    "<env:Envelope xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\"\n" +
                    "              xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n" +
                    "              xmlns:env=\"http://schemas.xmlsoap.org/soap/envelope/\">\n" +
                    "    <env:Body>\n" +
                    "        <n1:login xmlns:n1=\"urn:partner.soap.sforce.com\">\n" +
                    "            <n1:username>{userName}</n1:username>\n" +
                    "            <n1:password>{password}</n1:password>\n" +
                    "        </n1:login>\n" +
                    "    </env:Body>\n" +
                    "</env:Envelope>";

            body = body.replace("{userName}", username);
            body = body.replace("{password}", password);

            HashMap<String, String> headers = new HashMap<>();
            headers.put("SOAPAction", "login");

            String contentType = "text/xml";

            ApiServices apiServices = new ApiServices();

            Response response = apiServices.postService(uri, contentType, headers, body);

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();

            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            token = dBuilder.parse(response.asInputStream()).getElementsByTagName(responseBodyxmlPath).item(0)
                    .getTextContent();
            return token;

        } catch (Exception e) {
            e.getMessage();
            return "";
        }
    }
    public String getUserTimeZone(){

        try {
            String responseBodyxmlPath = "userTimeZone";


            String uri = "https://login.salesforce.com/services/Soap/u/44.0";

            String body = "<?xml version=\"1.0\" encoding=\"utf-8\" ?>\n" +
                    "<env:Envelope xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\"\n" +
                    "              xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n" +
                    "              xmlns:env=\"http://schemas.xmlsoap.org/soap/envelope/\">\n" +
                    "    <env:Body>\n" +
                    "        <n1:login xmlns:n1=\"urn:partner.soap.sforce.com\">\n" +
                    "            <n1:username>{userName}</n1:username>\n" +
                    "            <n1:password>{password}</n1:password>\n" +
                    "        </n1:login>\n" +
                    "    </env:Body>\n" +
                    "</env:Envelope>";

            body = body.replace("{userName}", SystemProperties.getValue("SF_USERNAME_ADMIN"));
            body = body.replace("{password}", SystemProperties.getValue("SF_PASS_ADMIN"));


            HashMap<String, String> headers = new HashMap<>();
            headers.put("SOAPAction","login");

            String contentType = "text/xml";

            ApiServices apiServices = new ApiServices();

            Response response = apiServices.postService(uri,contentType, headers, body);

            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();

            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            userTimeZone = dBuilder.parse(response.asInputStream()).getElementsByTagName(responseBodyxmlPath).item(0)
                    .getTextContent();
            System.out.println("User Timezone-->>" + userTimeZone);
            return userTimeZone;

        } catch (Exception e) {
            e.getMessage();
            return "";
        }
    }
}
