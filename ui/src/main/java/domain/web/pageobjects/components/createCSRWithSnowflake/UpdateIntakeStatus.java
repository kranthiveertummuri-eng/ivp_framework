package domain.web.pageobjects.components.createCSRWithSnowflake;

import component.IApiServices;
import data.SystemProperties;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.restassured.response.Response;
import org.apache.commons.lang3.RandomStringUtils;

import java.util.HashMap;

public class UpdateIntakeStatus {

    public void updateIntakeStatus(String intakeNumber, String caseNumber) {
        IApiServices apiServices = CaseIntakePageFactory.getApiServices();

        //Set URI for API
        String uri = null;
        if (SystemProperties.PTE_CODE.equalsIgnoreCase("DEVB0002")) {
            uri = "https://ivpmschint.engdev.ivp-nonprod-svcs.net/1.0/DEV2/ess-exp/v1.0/api/1.0/ess/inbound/case-info";
        } else if (SystemProperties.PTE_CODE.equalsIgnoreCase("SITF0001")) {
            uri = "https://ivpmschint.engval.ivp-nonprod-svcs.net/1.0/SIT6/ess-exp/v1.0/api/1.0/ess/inbound/case-info";
        } else if (SystemProperties.PTE_CODE.equalsIgnoreCase("SITG0001")) {
            uri = "https://ivpmschint.engval.ivp-nonprod-svcs.net/1.0/SIT7/ess-exp/v1.0/api/1.0/ess/inbound/case-info";
        }
        //Set Headers for API
        HashMap<String, String> headersMap = getHeaders();

        //Set Request Body
        String requestBody = getRequestBody(intakeNumber, caseNumber);

        //Call API Service
        Response response = apiServices.postService(uri, "application/json", headersMap, requestBody);
        response.getBody().prettyPrint();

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

            case "SITD001":
                headersMap.put("X-Ivp-Tid", Tid);
                headersMap.put("X-Ivp-Pte-Code", "SITD0001");
                break;

            case "E2E002":
                headersMap.put("X-Ivp-Tid", Tid);
                headersMap.put("X-Ivp-Pte-Code", "ETEA0002");
                break;

            case "SITF0001":
                headersMap.put("Authorization", "Basic ZGRjYTAyYTI2OTc5NGRjM2E3NmYzYjk5MWRkYTJhY2M6RTJFNjhBNkJmOWM3NDEzNjg5QjI4RjZmMzRBMzREOWE=");
                headersMap.put("X-Ivp-Tid", Tid);
                headersMap.put("X-Ivp-Pte-Code", "SITF0001");
                headersMap.put("X-Ivp-User-Id", "6633f81511954401b3dc59680397578b");
                headersMap.put("X-Ivp-User-Lang", "en_US");
                headersMap.put("Content-Type", "application/json");
                break;

            //

            case "SITG0001":
                headersMap.put("X-Ivp-Tid", Tid);
                headersMap.put("X-Ivp-Pte-Code", "SITG0001");
                headersMap.put("Authorization", "Basic MzUwZDIxNDkxMDVjNGMwMmJiZTFlZmU5M2U0YmExMjk6MjYzODNlNTQ5ZjUwNGFhMEE3RkNBYjk5NDg4Qzg0MWY=");
                headersMap.put("x-Ivp-user-id", "350d2149105c4c02bbe1efe93e4ba129");
                headersMap.put("x-ivp-user-lang", "en");
                break;

            case "DEVB0002":
                headersMap.put("Authorization", "Basic ZGZlYjk3ZWI0NDFkNDdkMWE4MTJhODMwNzQxODg2N2E6OWU5Q2YzOWE4QjYzNDc4MjgwMkQ1RGM3ODM4ZjZjOEE=");
                headersMap.put("X-Ivp-Tid", Tid);
                headersMap.put("X-Ivp-Pte-Code", "DEVB0002");
                headersMap.put("x-Ivp-user-id", "afcdf450f6ef4558b6bb50a658dab47b");
                headersMap.put("x-ivp-user-lang", "en");
                headersMap.put("Content-Type", "application/json");
                break;
        }
        return headersMap;
    }

    public String getRequestBody(String intakeNumber, String caseNumber) {
        String requestBodyTemplate = "{\"data\":{\"createdDate\":\"2021-10-05T13:15:31.933Z\","
                + "\"application\":\"intake\",\"identifierType\":\"Intake Number\","
                + "\"identifierValue\":\"<Intake_Number>\",\"payloadType\":\"caseData\","
                + "\"originalTransactionId\":\"e81105dsdsd6fte4r56rdfsd564srx\",\"source\":\"ESS\"},"
                + "\"body\":{\"safetySystemCaseId\":\"<Case_Number>\",\"status\":\"NEW_CASE_CREATED\","
                + "\"actionTaken\":\"New Case\"}}";


        requestBodyTemplate = requestBodyTemplate.replaceAll("<Intake_Number>", intakeNumber);
        requestBodyTemplate = requestBodyTemplate.replaceAll("<Case_Number>", caseNumber);
        return requestBodyTemplate;
    }
}
