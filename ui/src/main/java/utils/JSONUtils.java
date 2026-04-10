package utils;

import domain.web.pageobjects.components.createCSRWithSnowflake.InsertCSRDataInSnowflake;
import lombok.extern.java.Log;
import reporting.CustomOperations.DataInsert_ExtentReport;
import com.github.wnameless.json.flattener.JsonFlattener;

import java.util.Map;

@Log
public class JSONUtils {

    public static String getCaseJSONForCaseInSubmissionStateAndExtractFieldValue(String caseNumber, String fieldIndex) {
        InsertCSRDataInSnowflake insertCSRDataInSnowflake = new InsertCSRDataInSnowflake();
        String caseJson = insertCSRDataInSnowflake.getCaseJSONForCaseInSubmissionState(caseNumber);
        System.out.println("The case Json for case in Submission state beginning:");
        System.out.println(caseJson);
        System.out.println("The case Json for case in Submission state end.");
        Map<String, Object> flattenJson = JsonFlattener.flattenAsMap(caseJson);
        String fieldValue = flattenJson.get(fieldIndex).toString();
        return fieldValue;
    }

    public static String extractFieldValueFromCaseJSON(String caseJSON, String fieldIndex) {
        Map<String, Object> flattenJSON = JsonFlattener.flattenAsMap(caseJSON);
        String fieldValue = flattenJSON.get(fieldIndex).toString();
        return fieldValue;
    }

    public static String getCaseJSONForCaseInSubmissionState(String caseNumber) {
        InsertCSRDataInSnowflake insertCSRDataInSnowflake = new InsertCSRDataInSnowflake();
        String caseJSON = insertCSRDataInSnowflake.getCaseJSONForCaseInSubmissionState(caseNumber);
        log.info("The case Json for case in Submission state beginning:");
        log.info(caseJSON);
        log.info("The case Json for case in Submission state end.");
        return caseJSON;
    }

    public static String getCaseJSONForCaseInDataEntryStateAndExtractFieldValue(String caseNumber, String fieldIndex) {
        InsertCSRDataInSnowflake insertCSRDataInSnowflake = new InsertCSRDataInSnowflake();
        String caseJson = insertCSRDataInSnowflake.getCaseJSONForCaseInDataEntryState(caseNumber);
        System.out.println("The case Json for case in Data Entry state beginning:");
        System.out.println(caseJson);
        System.out.println("The case Json for case in Data Entry state end.");
        Map<String, Object> flattenJson = JsonFlattener.flattenAsMap(caseJson);
        String fieldValue = flattenJson.get(fieldIndex).toString();
        return fieldValue;
    }

    public static String getCaseJSONForActiveCaseAndExtractFieldValue(String caseNumber, String fieldIndex) {
        InsertCSRDataInSnowflake insertCSRDataInSnowflake = new InsertCSRDataInSnowflake();
        String caseJson = insertCSRDataInSnowflake.getCaseJSONForActiveCaseState(caseNumber);
        System.out.println("The case Json for case in Data Entry state beginning:");
        System.out.println(caseJson);
        System.out.println("The case Json for case in Data Entry state end.");
        Map<String, Object> flattenJson = JsonFlattener.flattenAsMap(caseJson);
        String fieldValue = flattenJson.get(fieldIndex).toString();
        return fieldValue;
    }

    public static String getCaseJSON(String caseNumber) {
        InsertCSRDataInSnowflake insertCSRDataInSnowflake = new InsertCSRDataInSnowflake();
        String caseJson = insertCSRDataInSnowflake.getCaseJSONForCaseInSubmissionState(caseNumber);
        System.out.println("The case Json beginning:");
        System.out.println(caseJson);
        DataInsert_ExtentReport.jsonDataInsert("JSON for Case Number: " + caseNumber, caseJson);
        System.out.println("The case Json end.");
        return caseJson;
    }

    public static String getIntakeJSON(String intakeNumber) {
        InsertCSRDataInSnowflake insertCSRDataInSnowflake = new InsertCSRDataInSnowflake();
        String caseJson = insertCSRDataInSnowflake.getCaseJSONForIntake(intakeNumber);
        log.info("The case Json beginning:");
        log.info(caseJson);
        DataInsert_ExtentReport.jsonDataInsert("JSON for Intake Number: " + intakeNumber, caseJson);
        log.info("The case Json end.");
        return caseJson;
    }

    public static String getCaseJSONForCaseInSubmissionStateAndExtractFieldValue(String entity, String recordId, String fieldIndex) {
        InsertCSRDataInSnowflake insertCSRDataInSnowflake = new InsertCSRDataInSnowflake();
        String caseJson = insertCSRDataInSnowflake.getCaseJSONForCaseInSubmissionState(entity, recordId);

        Map<String, Object> flattenJson = JsonFlattener.flattenAsMap(caseJson);
        String fieldValue = flattenJson.get(fieldIndex).toString();
        return fieldValue;
    }
}