package domain.web.pageobjects.components.createCSRWithSnowflake;

import component.IApiServices;
import data.SystemProperties;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.HashMap;

public class UpdateIntakeStatus_FUPCreated {

    public void updateIntakeStatus(String intakeNumber, String caseNumber) {
        IApiServices apiServices = CaseIntakePageFactory.getApiServices();

        //Set URI for API
        String uri = "http://kafka-mock-api-2.us-e2.cloudhub.io/v1/publishMessage";

        //Set Headers for API
        HashMap<String, String> headersMap = getHeaders();

        //Set Request Body
        String requestBody = getRequestBody(intakeNumber, caseNumber);

        //Call API Service
        apiServices.postService(uri, "application/json", headersMap, requestBody);

    }

    public HashMap<String, String> getHeaders() {
        HashMap<String, String> headersMap = new HashMap<String, String>();
        String Tid = "test-" + RandomStringUtils.randomNumeric(5, 5);
        System.err.println("TID -->>" + Tid);
        switch (SystemProperties.environmentName) {

            case "DEVM001":
                headersMap.put("X-Ivp-Tid", Tid);
                headersMap.put("X-Ivp-Pte-Code", "DEVM0001");
                break;

            case "SITM001":
                headersMap.put("X-Ivp-Tid", Tid);
                headersMap.put("X-Ivp-Pte-Code", "SITM0001");
                break;

            case "E2E001":
                headersMap.put("X-Ivp-Tid", Tid);
                headersMap.put("X-Ivp-Pte-Code", "ETEA0001");
                break;

            case "E2E002":
                headersMap.put("X-Ivp-Tid", Tid);
                headersMap.put("X-Ivp-Pte-Code", "ETEA0002");
                break;
        }
        return headersMap;
    }

    public String getRequestBody(String intakeNumber, String caseNumber) {
        String requestBodyTemplate = "{\n" +
                "\"intakeNumber\":\"<Intake_Number>\",\n" +
                "\"safetySystemCaseId\":\"<Case_Number>\",\n" +
                "\"status\":\"FUP_CREATED\",\n" +
                "\"actionTaken\":\"NewCase\",\n" +
                "\"errorDescription\":\"\",\n" +
                "\"payloadType\":\"caseData\"\n" +
                "}";

        requestBodyTemplate = requestBodyTemplate.replaceAll("<Intake_Number>", intakeNumber);
        requestBodyTemplate = requestBodyTemplate.replaceAll("<Case_Number>", caseNumber);
        return requestBodyTemplate;
    }
}
