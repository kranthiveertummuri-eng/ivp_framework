package goals;

import com.google.common.collect.Multimap;
import lombok.SneakyThrows;
import lombok.extern.java.Log;
import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.model.ZipParameters;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import reporting.ExtentReports.TestCaseReportPaths;
import synapsert.TestStatusCollector;
import synapsert.models.*;
import synapsert.restClient.SynapseRTController;
import utils.ArchiveFile;
import utils.FileSizeCheck;

import java.io.File;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

import static data.Constants.*;

@Log
@Mojo(name = "synapse", defaultPhase = LifecyclePhase.COMPILE)
public class SynapseRT extends AbstractMojo {

    public static String subdirectory = System.getProperty("user.dir") + FILE_SEPERATOR + "tests";
    public static List<Integer> executedTestCaseRunIds = new ArrayList<>();
    public static HashMap<String, Integer> executedTestCasesMapWithRunIds = new HashMap<>();
    public static List<String> nonExecutedTestCaseinTestCycle = new ArrayList<>();
    public static List<String> executedTestCases = new ArrayList<String>();
    FileSizeCheck sizeCheck = new FileSizeCheck();
    public static int cycleId;
    private static final long MAX_ALLOWED_FILE_SIZE_FOR_ATTACHMENT = 10485760; //10 MB

    @Parameter(property = "skip", defaultValue = "false")
    private boolean skip;

    @SneakyThrows
    @Override
    public void execute() {
        if (!skip) {
            try {
                //System.out.println(testStatusPath);
                log.info("Executing job for SynapseRT Update");

                if (TEST_PLAN_ID.isBlank()) {
                    throw new IllegalArgumentException("Test plan name must not be null or blank");
                }
                var testPlanArray = TEST_PLAN_ID.split(",");
                for (var testPlan : testPlanArray) {
                    log.info("*************** Test Plan Name : [" + testPlan + "]  *********************");
                    {
                        var testPlanTrimmed = testPlan.trim();
                        //String testStatusPath = System.getProperty("user.dir");

                        /*If existing test cycle variable with name 'EXISTING_TESTCYCLE' is blank or null, new cycle will get created in the Jira with the name provided in the 'SUITE_NAME' variable appended with timestamp*/
                        NewCycle cycle= CycleRepository.setCycle();
                        if(CYCLE.isBlank()||CYCLE==null) {
                            SynapseRTController.createTestCycle(testPlanTrimmed, cycle);
                            //This thread sleep is required for to wait till all the test cases have been added in to test cycle while creating the test cycle in Jira
                            Thread.sleep(25000);
                        }
                        log.info("***************  Test Cycle Name: [" + cycle.getName()+ "]  *********************");


                        //Storing executed testcases in a list
                        for (String testcase : TestStatusCollector.deserialize(subdirectory).keySet()) {
                            executedTestCases.add(testcase);
                        }
                        cycleId = SynapseRTController.getCycleId(testPlanTrimmed, CycleRepository.cycle.getName());



                        executedTestCasesMapWithRunIds = SynapseRTController.getTestRunId(testPlanTrimmed, CycleRepository.cycle.getName(), executedTestCases);
                        executedTestCaseRunIds = executedTestCasesMapWithRunIds.values().stream().collect(Collectors.toCollection(ArrayList::new));
                        //Retrieving non-executed test cases from testplan and their run id form SynapseRT to remove them form test cycle created from SynapseRT.
                        nonExecutedTestCaseinTestCycle = SynapseRTController.getTestCasesKeysNotRunInCycle();

                        //System.out.println("Non Executed testcases --> "+nonExecutedTestCaseinTestCycle.toString());

                        //Preparing data model for non-executed testcases which has to be removed form testcycle.
                        //for()
                        //System.out.println("Non Executed Test cases Keys--> "+nonExecutedTestCaseinTestCycle.toString());

                        FilteringTestCases removeTestCases = FilteringTestCases.builder().testCycleId(SynapseRT.cycleId)
                                .testCycleName(CycleRepository.cycle.getName()).addTestCaseKeys(null)
                                .removeTestCaseKeys(nonExecutedTestCaseinTestCycle).build();

                        //Removing non executed testcases from testcycle.
                        SynapseRTController.filteringTestCasesFromTestCycle(removeTestCases, testPlanTrimmed);

                        //Setting the testcycle status to START in SynapseRT
                        if (CYCLE.isBlank()) {
                            SynapseRTController.updateTestCycleStatus(testPlanTrimmed, CycleRepository.cycle.getName(),
                                    TestCycleStatus.START);

                        }

                        //Retrieving the test cases report path from the artifacts folder
                        Multimap<String, String> reportsPath = TestCaseReportPaths.deserialize(subdirectory);

                        //Uploading+Updating reports on SynapseRT
                        try {
                            for (String reportName : reportsPath.keySet()) {

                                File file = new File(Path.of("", "tests/Artifacts/" + reportName).toFile().getAbsolutePath());
                                //System.out.println("File Path Absolute -> " + Path.of("", "tests/Artifacts/" + reportName).toFile().getAbsolutePath());

                                List<String> tcKeys = (List<String>) reportsPath.get(reportName);
                                String attachmentURL = null;
                                int i;
                                boolean tcKeyExistsInPlan = false;
                                for (i = 0; i < tcKeys.size(); i++) {

                                    if (executedTestCasesMapWithRunIds.containsKey(tcKeys.get(i))) {
                                        tcKeyExistsInPlan = true;
                                        boolean fileSizeLessThanTenMB = sizeCheck.fileUploadFlag(file);
                                        if (fileSizeLessThanTenMB) {
                                            log.info("***************** Uploading Attachments for Test Case: [" + tcKeys.get(i)+ " ] **********************");
                                            SynapseRTController.uploadAttachment(executedTestCasesMapWithRunIds
                                                    .get(tcKeys.get(i)), file);
                                            //log.info("Getting attachment URL for test case: " + tcKeys.get(i));
                                            attachmentURL = SynapseRTController.getAttachmentUrl(
                                                    executedTestCasesMapWithRunIds.get(tcKeys.get(i)));
                                            break;
                                        } else {
                                            log.info("***************** Uploading Multipart Attachments for Test Case: [" + tcKeys.get(i) + " ] **********************");
                                            List<File> filesToAdd = Arrays.asList(file);
                                            String baseFileName = tcKeys.get(i) + ".zip";

                                            ZipFile zipFile = new ZipFile(baseFileName);
                                            zipFile.createSplitZipFile(filesToAdd, new ZipParameters(), true, MAX_ALLOWED_FILE_SIZE_FOR_ATTACHMENT);

                                            List<File> splitFiles = new ArrayList<>();
                                            splitFiles.add(new File(baseFileName));
                                            int splitFileId = 1;

                                            while (true) {
                                                String splitFileName = tcKeys.get(i) + String.format(".z%02d", splitFileId);
                                                File splitFile = new File(splitFileName);
                                                if (splitFile.exists()) {
                                                    splitFiles.add(splitFile);
                                                    splitFileId++;
                                                } else {
                                                    break;
                                                }
                                            }

                                            for (File fileOfSplitFiles : splitFiles) {
                                                SynapseRTController.uploadAttachment(executedTestCasesMapWithRunIds
                                                        .get(tcKeys.get(i)), fileOfSplitFiles);
                                            }

                                            attachmentURL = SynapseRTController.getAttachmentUrl(
                                                    executedTestCasesMapWithRunIds.get(tcKeys.get(i)));
                                            break;
                                        }


                                    }

                                }

                                if (tcKeyExistsInPlan) {

                                    for (String tcKey : tcKeys) {
                                        TestCaseAttachmentUrl.put(tcKey, attachmentURL);
                                    }
                                }
                            }
                        } catch (NullPointerException e) {
                            log.info("Exception: " + e.getMessage());
                        }


                        /*Test cases comments update on SynapseRT */
                        Map<String, String> testcasecomment = TestCaseComments.deserialize(subdirectory);

                        /*Testcase Status update on SynapseRT i.e. PASS, FAIL along with report URL*/
                        TestStatusCollector.deserialize(subdirectory).forEach((k, v) -> {
                            // System.out.println("Testcase Id--> " + k);
                            try {
                                if (executedTestCasesMapWithRunIds.containsKey(k)) {
                                    TestRunUpdate testRunUpdate = TestRunUpdate.builder().testCaseKey(k).result(v)
                                            .comment(testcasecomment.get(k) + TestCaseAttachmentUrl.get(k)).build();

                                    int testRunId = executedTestCasesMapWithRunIds.get(k);

                                    //Updating Test Run
                                    SynapseRTController.updateTestRun(testPlanTrimmed, CycleRepository.cycle.getName(), testRunUpdate);

                                    //Updating Test Steps
                                    try {

                                        List<Integer> testCaseStepIds = SynapseRTController.testStepsIdsRetrieval(testRunId);
                            /*log.info("Test Case Name: [" + k + "]" + " --> Test Run ID :[" + testRunId + "]"
                                    + " --> Test Step ID's: [" + testCaseStepIds.toString() + "]");*/
                                        log.info("****************************** Updating Test Steps for test case: "+ k+ "     ****************************************");
                                        SynapseRTController.testCaseStepsUpdate(testCaseStepIds, v, TestCaseAttachmentUrl.get(k));
                                    } catch (Exception e) {
                                        log.info("Test case [" + k + "] not having any test steps in SynapseRT.");
                                    }

                                    //Updating Test Case Specific Artifacts on SynapseRT
                                    Multimap<String, String> AttachmentsCollectionMapForArtifacts = TestArtifactsCollection.deserialize(subdirectory);
                                    if (AttachmentsCollectionMapForArtifacts.containsKey(k)) {
                                        File file = null;
                                        try {
                                            Collection<String> testCaseArtifactsPaths = AttachmentsCollectionMapForArtifacts.get(k);
                                            for (String artifactPath : testCaseArtifactsPaths) {
                                                file = new File(Path.of("", "tests/Artifacts/" + artifactPath).toFile().getAbsolutePath());
                                                if (sizeCheck.fileUploadFlag(file)) {
                                                    log.info("****************************** Uploading Additional Attachments for Test Case: [" + testRunId +" ]   *******************************");
                                                    SynapseRTController.uploadAttachment(testRunId, file);
                                                } else {
                                                    log.info("For Test Case : "+k+" --> As file size is greater than 10 MB so ignoring this upload. File Name : " + artifactPath);
                                                }
                                            }
                                        } catch (Exception e) {
                                            log.info("Test case: " + k + " --> File not found --> " + file.getAbsolutePath());
                                        }
                                    }

                                }
                            } catch (NullPointerException e) {
                                log.info("Exception 2:" + e.getMessage());
                            }
                        });

                        //Updating Tester Name in TestCase
                        log.info("****************************** Updating Tester's Name : [" + JIRA_USERNAME +" ]   *******************************");
                        SynapseRTController.updateTesterName(testPlanTrimmed, JIRA_USERNAME, cycleId, executedTestCaseRunIds);
                        log.info("************** SynapseRT module successfully completed **************");

                        // Printing test cases which are executed but NOT present in testplan
                        if (SynapseRTController.getTestCaseNotInTestPlanButExecuted().size() > 0) {
                            log.info("Status of below test cases will not receive any update in SynapseRT as these are not part of the Test plan but executed: " + "\n" + SynapseRTController.getTestCaseNotInTestPlanButExecuted().toString());
                            // log.info("Test Cases NOT Present in Test Plan but Executed: " + SynapseRTController.getTestCaseNotInTestPlanButExecuted().toString());
                        }

                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
                log.info("SynapseRT module failed due to below reason:\n" + e.getMessage());
            }

        }

    }


}
