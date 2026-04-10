package synapsert.restClient;


import io.restassured.response.Response;
import lombok.extern.java.Log;
import synapsert.models.*;

import java.io.File;

@Log
public class JiraApi {

    private static final String ADD_CYCLE = "/rest/synapse/latest/public/testPlan/%s/addCycle";
    private static final String GET_TEST_CYCLES = "/rest/synapse/latest/public/testPlan/%s/cycles";
    private static final String UPDATE_TEST_CYCLE = "/rest/synapse/latest/public/testPlan/%s/cycle/%s/wf/%s";
    private static final String UPDATE_TEST_RUN = "/rest/synapse/latest/public/testPlan/%s/cycle/%s/updateTestRun";
    private static final String GET_TEST_RUN_IDS = "/rest/synapse/latest/public/testPlan/%s/cycle/%s/testRuns";
    private static final String GET_ATTACHMENT_ID = "/rest/synapse/latest/public/attachment/%d/getAttachmentDetails";
    private static final String BULK_UPDATE_TESTER_NAME = "/rest/synapse/latest/public/testPlan/%s/bulkAssignUpdate";
    private static final String ADD_MEMBERS_TO_TEST_CYCLE = "/rest/synapse/latest/public/testPlan/%s/addMembersToTestCycle";
    private static final String UPLOAD_ATTACHMENT = "/rest/synapse/latest/public/attachment/%d/testrun";
    private static final String UPDATE_TEST_RUN_STEPS = "/rest/synapse/latest/public/testRun/updateStep/";
    private static final String TEST_STEP_RUN_IDS = "/rest/synapse/latest/public/testRun/%s";

    public static Response createTestCycle(String testPlanName, NewCycle cycle) {
        return JiraClient.get().body(cycle).post(String.format(ADD_CYCLE, testPlanName));
    }

    public static Response getCycles(String testPlanName) {
        return JiraClient.get().get(String.format(GET_TEST_CYCLES, testPlanName));
    }

    public static int updateTestCycleStatus(String testPlanName, String testCycleName, TestCycleStatus testCycleStatus) {
        timeDelay(300);
        return JiraClient.get().put(String.format(UPDATE_TEST_CYCLE, testPlanName, testCycleName,
                testCycleStatus.getTestCycleStatus())).statusCode();
    }

    public static int updateTestRun(String testPlanName, String testCycleName, TestRunUpdate testRunUpdate) {
        timeDelay(300);
        return JiraClient.get().body(testRunUpdate).post(String.format(UPDATE_TEST_RUN, testPlanName, testCycleName)).statusCode();
    }

    public static Response getTestRunIds(String testPlanName, String testCycleName) {
        timeDelay(300);
        return JiraClient.get().get(String.format(GET_TEST_RUN_IDS, testPlanName, testCycleName));
    }

    public static Response getAttachmentId(int runId) {
        timeDelay(300);
        return JiraClient.get().get(String.format(GET_ATTACHMENT_ID, runId));
    }

    public static int addMembersToTestCycle(String testPlanName, FilteringTestCases removeTestCases) {
        timeDelay(300);
        Response response = JiraClient.get().body(removeTestCases).post(String.format(ADD_MEMBERS_TO_TEST_CYCLE, testPlanName));

        return response.statusCode();
    }

    public static int bulkUpdateTesterName(String testPlanName, TesterNameUpdate testerNameUpdate) {
        timeDelay(300);
        Response response = JiraClient.get().body(testerNameUpdate).post(String.format(BULK_UPDATE_TESTER_NAME,
                testPlanName));

        return response.statusCode();
    }

    public static int uploadFile(int attachmentTestId, File attachment) {
        timeDelay(300);
        return JiraClient.getMultipart().multiPart(attachment).post(String.format(UPLOAD_ATTACHMENT, attachmentTestId)).statusCode();
    }

    public static int testStepResultUpdate(TestStepsUpdate testStepUpdateModel) {
        timeDelay(300);
        return JiraClient.get().body(testStepUpdateModel).post(String.format(UPDATE_TEST_RUN_STEPS)).statusCode();

    }

    public static Response testStepsIdsRetrieval(int testRunId) {
        timeDelay(300);
        return JiraClient.get().get(String.format(TEST_STEP_RUN_IDS, testRunId));
    }

    public static void timeDelay(long millSeconds){

        try {
            Thread.sleep(millSeconds);
        }catch(Exception e){

        }
    }

}
