package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import engine.DriverUtils;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.IRetryAnalyzer;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.internal.annotations.DisabledRetryAnalyzer;
import reporting.ExtentReports.ExtentManager;
import reporting.ExtentReports.ExtentTestManager;
import reporting.ExtentReports.TestCaseReportPaths;
import reporting.TestModuleResultsMap;
import synapsert.JiraTCResultCollector;
import synapsert.TestExecutionStatus;
import synapsert.TestStatusCollector;
import synapsert.models.TestCaseComments;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static reporting.ExtentReports.TestCaseReportPaths.reportsPathWithTestCaseThreadIDMap;

@Log
public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        log.info("\u001B[34m" + "**************** Running test method -->  " + result.getMethod().getMethodName() + " ****************" + "\u001B[0m");
        ExtentTestManager.startTest(result.getTestClass().getRealClass().getSimpleName(), testCaseDescription(result), result.getTestClass().getRealClass().getPackage().getName());
        for (String tcKey : getTestCaseIds(result)) {
            TestCaseReportPaths.putTestCaseKeys(reportsPathWithTestCaseThreadIDMap.get((int) (long) (Thread.currentThread().getId())), tcKey.trim());
        }
        IRetryAnalyzer curRetryAnalyzer = getRetryAnalyzer(result);
        if (curRetryAnalyzer == null || curRetryAnalyzer instanceof DisabledRetryAnalyzer) {
            result.getMethod().setRetryAnalyzerClass(RetryAnalyzer.class);
        } else {
            if (!(curRetryAnalyzer instanceof RetryAnalyzer)) {
                log.info("Custom RetryAnalyzer is used: " + curRetryAnalyzer.getClass().getName());
            }
        }

        //#########CONSOLICATED REPORT IMPLEMENTATION ######################
        ExtentTestManager.startTest(getTestCaseIds(result) + " " + result.getTestClass().getRealClass().getSimpleName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("\u001B[32m" + "**************** Test method Passed -> [" + result.getMethod().getMethodName() + "]  successfully on Thread -> " + Thread.currentThread().getId() + " ****************" + "\u001B[0m");
        //TestModuleResultsMap.modulepasscounter(testCasePackageName(result.getTestClass().getRealClass().getPackageName()));
        Markup m = MarkupHelper.createLabel("<b>Test Method " + result.getMethod().getMethodName() + " Successful</b>", ExtentColor.GREEN);
        Markup screenshotHtml = MarkupHelper.createLabel(DriverUtils.screenShotEmbedHtmlWithJiraID(DriverUtils.getScreenshotFullPageAS64(), "FinalStep", TestExecutionStatus.Passed), ExtentColor.GREEN);

        ExtentTestManager.getTest().pass(m).pass(screenshotHtml);
        if (getTestCaseIds(result).size() != 0) {
            setTestCaseResults(getTestCaseIds(result), TestExecutionStatus.Passed, "Test Method " + result.getMethod().getMethodName() + " executed Successfully.", result);

        }
      /*  getTestCaseIds(result).forEach(id -> TestStatusCollector.put(id,
                TestExecutionStatusTest.PASSED,
                result.getMethod().getMethodName() + ".html"));*/
        log.info("Test finished with status Complete: " + result.getMethod().getMethodName());
        AllureUtils.takeScreenshot(result.getMethod().getMethodName());
        IRetryAnalyzer analyzer = getRetryAnalyzer(result);

        if (analyzer instanceof RetryAnalyzer) {
            RetryAnalyzer retryAnalyzer = (RetryAnalyzer) analyzer;
            if (retryAnalyzer != null && retryAnalyzer.getRunCount() > 0) {
                retryAnalyzer.resetCounter();
            }
        }
        Markup screenshotHtml2 = MarkupHelper.createLabel(screenShotInfo(result, TestExecutionStatus.Passed), ExtentColor.TRANSPARENT);
        ExtentTestManager.getTest().info(screenshotHtml2);
        ExtentTestManager.getTest().info(jiraLinkHtml2(result));

        //#########CONSOLICATED REPORT IMPLEMENTATION ######################
        ExtentTestManager.consolidatedReportTest.log(Status.PASS, "Test passed");
    }

    private static String extractTestCaseElemId(Method method) {
        TmsLinks tmsLinks = method.getAnnotation(TmsLinks.class);
        if (tmsLinks != null) {
            TmsLink[] tmsLinkArray = tmsLinks.value();
            if (tmsLinkArray.length != 0) {
                TmsLink link = tmsLinkArray[0];
                return link.value();
            }
        }
        return "";
    }


    @Override
    public void onTestFailure(ITestResult result) {
        log.warning("\033[0;31m" + "**************** Test Failed -> " + result.getMethod().getMethodName() + ", in thread ->  " + Thread.currentThread().getId() + " ****************" + "\u001B[0m");
        //TestModuleResultsMap.modulefailcounter(testCasePackageName(result.getTestClass().getRealClass().getPackageName()));

        Markup m = MarkupHelper.createLabel(failureMessage(result), ExtentColor.RED);
        Markup screenshotHtml = MarkupHelper.createLabel(DriverUtils.screenShotEmbedHtmlWithJiraID(DriverUtils.getScreenshotFullPageAS64(), "FinalStep", TestExecutionStatus.Failed), ExtentColor.RED);
        ExtentTestManager.getTest().fail(m).fail(screenshotHtml);
        if (getTestCaseIds(result).size() != 0) {
            setTestCaseResults(getTestCaseIds(result), TestExecutionStatus.Failed, "Test Method " + result.getMethod().getMethodName() + " Failed. Reason for Failure: " + result.getThrowable().toString(), result);

        }
        /*        getTestCaseIds(result).forEach(id -> TestStatusCollector.put(id, TestExecutionStatus.Failed));*/
       /* getTestCaseIds(result).forEach(id -> TestStatusCollector.put(id,
                TestExecutionStatusTest.FAILED,
                result.getMethod().getMethodName() + ".html"));*/
        log.info("Test finished with status Failed: " + result.getMethod().getMethodName());
        AllureUtils.takeScreenshot(result.getMethod().getMethodName());
        IRetryAnalyzer analyzer = getRetryAnalyzer(result);
        if (analyzer instanceof RetryAnalyzer) {
            RetryAnalyzer retryAnalyzer = (RetryAnalyzer) analyzer;
            if (retryAnalyzer != null && retryAnalyzer.getRunCount() > 0) {
                retryAnalyzer.resetCounter();
            }
        }
        Markup screenshotHtml2 = MarkupHelper.createLabel(screenShotInfo(result, TestExecutionStatus.Failed), ExtentColor.TRANSPARENT);

        ExtentTestManager.getTest().info(screenshotHtml2);
        ExtentTestManager.getTest().info(jiraLinkHtml2(result));

        //#########CONSOLICATED REPORT IMPLEMENTATION ######################
        Throwable t = new RuntimeException(result.getThrowable().toString());
        ExtentTestManager.consolidatedReportTest.fail("Screenshot").fail(screenshotHtml);
        ExtentTestManager.consolidatedReportTest.fail(t);
        ExtentTestManager.consolidatedReportTest.log(Status.FAIL, "Test Method " + result.getMethod().getMethodName() + " Failed. Reason for Failure: " + result.getThrowable().toString());

    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.info("\u001B[36m" + " **************** Test method" + result.getMethod().getMethodName() + " skipped. ****************" + "\u001B[0m");

        reporting.ExtentReports.ExtentTestManager.getTest().log(Status.SKIP, "Test Skipped");

        //#########CONSOLICATED REPORT IMPLEMENTATION ######################
        ExtentTestManager.consolidatedReportTest.log(Status.SKIP, "Test Skipped");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        log.info("\u001B[32m" + "**************** Test failed but within percentage % " + result.getMethod().getMethodName() + "\u001B[0m");
    }

    @Override
    public void onStart(ITestContext context) {

    }

    @Override
    public void onFinish(ITestContext context) {
//#########CONSOLICATED REPORT IMPLEMENTATION ######################
        ExtentManager.getExtentObjForConsolidatedReport().flush();

    }

    private IRetryAnalyzer getRetryAnalyzer(ITestResult result) {
        return result.getMethod().getRetryAnalyzer(result);
    }

    private List<String> getTestCaseIds(ITestResult iTestResult) {
        List<String> result = new ArrayList<>();
        Annotation[] annotations = iTestResult.getMethod()
                .getConstructorOrMethod()
                .getMethod()
                .getDeclaredAnnotations();
        Optional<Annotation> optional = Arrays.stream(annotations).filter(a -> a instanceof TmsLink).findFirst();
        if (optional.isPresent()) {
            result.add(((TmsLink) optional.get()).value());
        } else {
            optional = Arrays.stream(annotations).filter(a -> a instanceof TmsLinks).findFirst();
            if (optional.isPresent()) {
                TmsLinks tmsLinks = (TmsLinks) optional.get();
                if (tmsLinks.value().length == 0) {
                    log.warning("'" + iTestResult.getMethod().getConstructorOrMethod().getMethod().getName() + "' " +
                            "test method in '" + iTestResult.getTestClass().getRealClass().getName() + "' class " +
                            "does not contain the annotation '" + TmsLink.class.getName() + "' inside '" +
                            TmsLinks.class.getName() + "'");
                } else {
                    Arrays.stream(tmsLinks.value()).forEach(tms -> result.add(tms.value()));
                }
            } else {
                log.warning("'" + iTestResult.getMethod().getConstructorOrMethod().getMethod().getName() + "' " +
                        "test method in '" + iTestResult.getTestClass().getRealClass().getName() + "' class " +
                        "does not contain the annotation '" + TmsLink.class.getName() + "' or '" +
                        TmsLinks.class.getName() + "'");
            }
        }
        return result;
    }

    private String testCaseDescription(ITestResult result) {
        String link = "";
        if (getTestCaseIds(result).size() != 0) {
            // link = jiraLinkhtml(result);
            //  result.getMethod().getConstructorOrMethod().getMethod().getAnnotation(TmsLinks.class);
            if (result.getMethod().getConstructorOrMethod().getMethod().getAnnotation(Description.class) != null) {
                return link + "<p>" + result.getMethod().getConstructorOrMethod().getMethod().getAnnotation(Description.class).value() + "</p>";
            } else
                return link + "<p>" + result.getMethod().getDescription() + "</p>";
        } else {
            // link = "<a href='PLEASE LINK THE TEST CASE WITH JIRA' target='_blank'><u><i>JIRA LINK</i></u></a>";
            return link + "<p>" + result.getMethod().getDescription() + "</p>";
        }
    }


    private String jiraLinkhtml(ITestResult result) {
        String link = "";
        for (String tcKey : getTestCaseIds(result)) {
            String testCase = tcKey.trim();
            link = link + "<a href='https://jira.rwts-tools.com/browse/" + testCase + "'title='Open testcase in JIRA' target='_blank'><u><i>" + tcKey + "</i></u></a>" + "  ";

        }
        return link;
    }

    private String jiraLinkHtml2(ITestResult result) {
        String link = "<label style=\"font-family:'verdana';font-size:10px\" >Jira Url's: </label>";

        for (String tcKey : getTestCaseIds(result)) {
            String testCase = tcKey.trim();
            // System.out.println("testCase --> "+ testCase);
            if (TestStatusCollector.getMap().get(testCase).equals(TestExecutionStatus.Passed)) {
                link = link + "<a style=\"font-size:10px;color:green\" href='https://jira.rwts-tools.com/browse/" + testCase + "'title='Jira Url' target='_blank' ><u><i>" + tcKey + "</i></u></a>" + "  ";
            }
            if (TestStatusCollector.getMap().get(testCase).equals(TestExecutionStatus.Failed)) {
                link = link + "<a style=\"font-size:10px;color:red\" href='https://jira.rwts-tools.com/browse/" + testCase + "'title='Jira Url' target='_blank' ><u><i>" + tcKey + "</i></u></a>" + "  ";
            }
        }
        return link;
    }

    private String screenShotInfo(ITestResult result, TestExecutionStatus tcStatus) {
        String screenshot = "<label style=\"font-family:'verdana';font-size:10px\" >Screenshots:</label>";
        String combinedTcIds = "";

        //  String html=  "<a href=\"data:image/png;base64,"+base64Screenshot+"\"  =\"image\"><span class=\"badge white-text green\">"+testCaseName+"</span></a>\n" ;
        //String[] synapsertAnnotationKeyArray = getSynapseRTAnnotation(result).testcaseKey().split(",");
        for (String tcKey : getTestCaseIds(result)) {
            String testCase = tcKey.trim();
            //System.out.println("testCase --> "+ testCase);
            if (JiraTCResultCollector.testCaseScreenShots != null && !JiraTCResultCollector.testCaseScreenShots.isEmpty() && JiraTCResultCollector.testCaseScreenShots.keySet().contains(testCase)) {
                screenshot = screenshot + JiraTCResultCollector.testCaseScreenShots.get(testCase);
                JiraTCResultCollector.testCaseScreenShots.remove(testCase);
            } else
                combinedTcIds = testCase + ".img, " + combinedTcIds;

        }
        if (combinedTcIds.length() > 0) {
            combinedTcIds = combinedTcIds.substring(0, combinedTcIds.length() - 6);
            screenshot = screenshot + DriverUtils.screenShotEmbedHtmlWithJiraID(DriverUtils.getScreenshotAS64(), combinedTcIds, tcStatus);
        }
        return screenshot;
    }


    private void setTestCaseResults(List<String> tcIds, TestExecutionStatus status, String message, ITestResult result) {

        for (String tcId : tcIds) {
            String tcName = tcId.trim();
            TestStatusCollector.put(tcName, status);

            if (JiraTCResultCollector.getTestMap() != null && !JiraTCResultCollector.getTestMap().isEmpty() && JiraTCResultCollector.getTestMap().keySet().contains(tcName)) {
                TestExecutionStatus individualTCResult = JiraTCResultCollector.getTestMap().get(tcName);
                TestStatusCollector.update(tcName, individualTCResult);

            }
            TestCaseComments.put(tcId.trim(), message);

            if (TestStatusCollector.getMap().get(tcName).equals(TestExecutionStatus.Failed)) {
                TestModuleResultsMap.modulefailcounter(testCasePackageName(result.getTestClass().getRealClass().getPackageName()));
            }
            if (TestStatusCollector.getMap().get(tcName).equals(TestExecutionStatus.Passed)) {
                TestModuleResultsMap.modulepasscounter(testCasePackageName(result.getTestClass().getRealClass().getPackageName()));
            }
        }

      /*  if (!TestCaseResultCollector.getTestMap().isEmpty()) {
            for (String tcID : TestCaseResultCollector.getTestMap().keySet()) {
                TestExecutionStatus individualTCResult = TestCaseResultCollector.getTestMap().get(tcID);
                TestStatusCollector.update(tcID.trim(), individualTCResult);
            }
        }*/
        //Preparing the module level count for pass and fail test cases


    }


    private String failureMessage(ITestResult result) {
        String html = "<details>\n" + "  <summary><b> Exception Occurred in: " + result.getTestClass().getRealClass().getCanonicalName() + "," + "<p><u><i>Click here to see full details:</i></u></b></p></summary>\n" +
                "  <p>" + result.getThrowable() + "</p>\n" +
                "</details>\n";
        return html;
    }

    private String testCasePackageName(String packagefullname) {
        String[] splitArray = packagefullname.split("\\.");
        int length = splitArray.length;
        String packageName = splitArray[length - 2];
        return packageName;
    }


}