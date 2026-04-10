package synapsert.restClient;

import java.io.File;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import com.google.gson.Gson;
import io.restassured.http.Headers;
import io.restassured.internal.RestAssuredResponseImpl;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.apache.http.client.HttpResponseException;
import io.restassured.response.Response;
import lombok.extern.java.Log;
import goals.SynapseRT;
import synapsert.TestExecutionStatus;
import synapsert.models.*;

@Log
public class SynapseRTController {


    @Getter
    @Setter
    public static List<String> testCasesKeysNotRunInCycle = new ArrayList<String>();
    @Getter
    @Setter
    public static List<String> testCaseNotInTestPlanButExecuted = new ArrayList<String>();
    static String commentPrefix = "Test Step Executed Successfully. For Detailed report, go to URL below: ";

    public static void createTestCycle(String testPlanName, NewCycle cycle) throws HttpResponseException {

        int httpStatusCode = JiraApi.createTestCycle(testPlanName, cycle).statusCode();
        if (httpStatusCode == 200)
            log.info("Test Cycle created\n");
        else
            throw new HttpResponseException(httpStatusCode,
                    "Test Cycle not created\nStatus Code: " + httpStatusCode + "\n");
    }

    public static void updateTestCycleStatus(String testPlanName, String testCycleName,
                                             TestCycleStatus testCycleStatus) {
        try {
            int httpStatusCode = JiraApi.updateTestCycleStatus(testPlanName, testCycleName, testCycleStatus);
            if (httpStatusCode == 200)
                log.info("Test Cycle status updated successfully with status --> '" + testCycleStatus.getTestCycleStatus() + "'" + "\n");
            else
                log.info("Unable to update test cycle status\nStatus Code: " + httpStatusCode + "\n");
        } catch (Exception e) {
            log.info(e.getMessage());
        }

    }

    public static void updateTestRun(String testPlanName, String testCycleName, TestRunUpdate testRunUpdate) {
        //log.info("Updating status of " + testRunUpdate.getTestCaseKey());
        try {
            int httpStatusCode = JiraApi.updateTestRun(testPlanName, testCycleName, testRunUpdate);
            if (httpStatusCode == 200)
                log.info("Status updated successfully\n");
            else
                log.info("Unable to update test status\nStatus Code: " + httpStatusCode + "\n");
        } catch (Exception e) {
            log.info(e.getMessage());
        }

    }

    public static HashMap<String, Integer> getTestRunId(String testPlanName, String testCycleName, List<String> executedTestCases) throws Exception {
        List<String> testCasesInTestPlan = new ArrayList<>();

        List<String> nonExecutedTestCaseNames = new ArrayList<>();
        List<String> testCaseNotInTestPlan = new ArrayList<String>();
        HashMap<String, Integer> executedTestCasesMap_KeysWithRunIds = new HashMap<String, Integer>();
        try {
            Thread.sleep(40000);
            //This thread sleep is required for to wait till all the test cases have been added in to test cycle while creating the test cycle in Jira

            Response response = JiraApi.getTestRunIds(testPlanName, testCycleName);
            //Thread.sleep(20000);
            log.info("Total testcases retrieved from testplan: ["+response.getBody().jsonPath().getList("testCaseKey").size()+"]");
            int httpStatusCode = response.statusCode();
            if (httpStatusCode == 200) {
                log.info("Test Run Ids collected successfully\n");
            } else {
                throw new HttpResponseException(httpStatusCode,
                        "Unable to get RUN Id's\n" + "Status Code: " + httpStatusCode + "\n" + "  Reason: " + ((Headers) ((RestAssuredResponseImpl) response).getGroovyResponse().getResponseHeaders()));

            }

            Gson gson = new Gson();
            RunIdsApiObject[] testCasesInfoInTestCycle_ApiObject = gson.fromJson(response.body().asString(),
                    RunIdsApiObject[].class);

            //Creating a ArrayList and a HashMap(testCaseKey: runId) for all the testcases present in TestPlan
            for (RunIdsApiObject runIdsInApiObject : testCasesInfoInTestCycle_ApiObject) {
                testCasesInTestPlan.add(runIdsInApiObject.getTestCaseKey());
                executedTestCasesMap_KeysWithRunIds.put(runIdsInApiObject.getTestCaseKey(), runIdsInApiObject.getId());
            }

            //Removing and adding test cases which are not executed in map and list respectively
            for (String tc : testCasesInTestPlan) {
                if (!executedTestCases.contains(tc)) {
                    executedTestCasesMap_KeysWithRunIds.remove(tc);
                    nonExecutedTestCaseNames.add(tc);
                }

            }

            //Setting the values in the class label variable for retrieval for other classes
            setTestCasesKeysNotRunInCycle(nonExecutedTestCaseNames);

            //Retrieving for Testcases which are not present in TestPlan but executed in SAF due to wrong configuration
            for (String tc : executedTestCases) {
                if (!testCasesInTestPlan.contains(tc)) {
                    testCaseNotInTestPlan.add(tc);
                }
            }

            //Setting test cases which are executed but not present in testplan
            setTestCaseNotInTestPlanButExecuted(testCaseNotInTestPlan);

        } catch (Exception e) {
            log.info("Unable to get Run Id of Tests " + e.getMessage());

        }
        //System.out.println("Non Executed test cases from getTestRunId method--> "+nonExecutedTestCaseNames.toString());

        return executedTestCasesMap_KeysWithRunIds;
    }

   /* public static List<String> testCasesKeysForNonexecutedTestCases() {

        return testCasesKeysNotRunInCycle;

    }*/

    public static void uploadAttachment(int attachmentTestId, File attachment) {

        int httpStatusCode = JiraApi.uploadFile(attachmentTestId, attachment);
        //System.out.println("Uploading Attachment Response--> "+ httpStatusCode);
        if (!(httpStatusCode == 200)) {
            log.info( "Unable to upload attachment\nStatus Code: " + httpStatusCode + "\n" + "Reason: ");
        }
    }

    public static String getAttachmentUrl(int runId) {
        Response jsonResponse = null;
        String attachmentUrl = null;
        try {
            jsonResponse = JiraApi.getAttachmentId(runId);
            int httpStatusCode = jsonResponse.statusCode();
            if (!(httpStatusCode == 200))
                throw new Exception("Status Code: " + httpStatusCode + "\n");

            Gson gson = new Gson();
            AttachmentDetailsResponse[] attachmentDetails = gson.fromJson(jsonResponse.body().asString(),
                    AttachmentDetailsResponse[].class);

            attachmentUrl = attachmentDetails[0].getFilePath();

        } catch (Exception e) {

            log.info("Unable to get attachment URL\n" + e.getMessage());
            log.info("Unable to get attachment URL\n" + "Reason: " + ((Headers) ((RestAssuredResponseImpl) jsonResponse).getGroovyResponse().getResponseHeaders()).getValue("X-Seraph-LoginReason"));
        }
        return attachmentUrl;
    }

    public static int getCycleId(String testPlanName, String cycleName) throws HttpResponseException {
        int cycleId = 0;
        Response jsonResponse = JiraApi.getCycles(testPlanName);
        int httpStatusCode = jsonResponse.statusCode();
        if (!(httpStatusCode == 200))
            throw new HttpResponseException(httpStatusCode,
                    "Unable to get Cycle Id\n" + "Status Code: " + httpStatusCode + "\n" + "  Reason: " + ((Headers) ((RestAssuredResponseImpl) jsonResponse).getGroovyResponse().getResponseHeaders()).getValue("X-Seraph-LoginReason") + " ---> " + ((Headers) ((RestAssuredResponseImpl) jsonResponse).getGroovyResponse().getResponseHeaders()));

        Gson gson = new Gson();
        CycleDetailsResponse[] cyclesDetails = gson.fromJson(jsonResponse.body().asString(),
                CycleDetailsResponse[].class);

        for (CycleDetailsResponse cycleDetails : cyclesDetails) {
            if (cycleDetails.getName().equals(cycleName)) {
                cycleId = cycleDetails.getId();
            }
        }
        return cycleId;
    }


    public static void updateTesterName(String testPlanName, String username, int cycleId,  List<Integer>executedTcRunIds) {
        try {
            log.info("Updating Tester Name");
            //executedTcRunIds.add(2774102);
            TesterNameUpdate testerNameUpdate = TesterNameUpdate.builder().testCycleId(cycleId)
                    .testerName(username).runIds(executedTcRunIds).notifyTester(false)
                    .build();
            int httpStatusCode = JiraApi.bulkUpdateTesterName(testPlanName, testerNameUpdate);
            if (!(httpStatusCode == 200))

                throw new Exception("Unable to assign tester to test cases\n Status Code: " + httpStatusCode + "\n");
        } catch (Exception e) {
            log.info(e.getMessage());
        }
    }

    public static void filteringTestCasesFromTestCycle(FilteringTestCases filteringmodel, String testPlan) {
        try {
            int httpStatusCode = JiraApi.addMembersToTestCycle(testPlan, filteringmodel);
            if (!(httpStatusCode == 200))
                log.info("Unable to remove test Cases\nStatus Code: " + httpStatusCode + "\n");
        } catch (Exception e) {
            log.info(e.getMessage());
        }
    }


    public static List<Integer> testStepsIdsRetrieval(int testRunId) {
        //log.info("TestRun ID -->" + testRunId);
        return JiraApi.testStepsIdsRetrieval(testRunId).jsonPath().get("testRunDetails.testRunSteps.id");

    }

    public static int testCaseStepsUpdate(List<Integer> testStepIds, String results, String comments) {
        int statusCode = 0;

        //log.info("Test Step Ids -->" + testStepIds.toString());
        if (results.equalsIgnoreCase(String.valueOf(TestExecutionStatus.Passed))) {
            for (int id : testStepIds) {
                TestStepsUpdate model = TestStepsUpdate.builder().runStepId(id).result(results).actualResult(commentPrefix + comments).build();
                statusCode = JiraApi.testStepResultUpdate(model);
                if (statusCode != 200) {
                    log.info("Test Step level update Failed, Error Code: " + statusCode);
                }
            }
        }
        return statusCode;
    }

  /*  public static void main(String[] args) throws Exception {
        List<Integer> executedTestCaseRunIds = new ArrayList<>();
        List<String> executedTestCases = new ArrayList<String>();
        HashMap<String, Integer> executedTestCasesMapWithRunIds = new HashMap<>();
        executedTestCases.add("ELEM-90820");
        executedTestCasesMapWithRunIds = SynapseRTController.getTestRunId("ELEM-107915","Reg_Carbon_V6_SITF000307-12-2022T16.32.45",executedTestCases);
        //executedTestCaseRunIds = executedTestCasesMapWithRunIds.values().stream().collect(Collectors.toCollection(ArrayList::new));

        System.out.println("Count--> : "+ executedTestCaseRunIds);
    }*/

}


