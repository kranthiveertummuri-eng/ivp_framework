package utils;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import engine.DriverUtils;
import reporting.ExtentReports.ExtentTestManager;
import synapsert.JiraTCResultCollector;
import synapsert.TestExecutionStatus;

import java.util.HashMap;
import java.util.Map;

public class AssertionUtils {
    public static Map<String, String> screenshots = new HashMap<>();

    public static void addingResults(String jiraID, TestExecutionStatus result) {
        String testName = jiraID.trim();
        JiraTCResultCollector.storingResults(testName, result);
        insertInfoInReport(jiraID);
        String screenshot = screenShotEmbedHtmlWithJiraID(jiraID, result);
        JiraTCResultCollector.testCaseScreenShots.put(jiraID, screenshot);

    }


    public static void insertInfoInReport(String testCaseName) {
        Markup m = MarkupHelper.createLabel(DriverUtils.screenShotEmbedHtml(DriverUtils.getScreenshotAS64(), testCaseName + ".img"), ExtentColor.TRANSPARENT);
        ExtentTestManager.getTest().createNode(testCaseName, testCaseName + ": Passed Successfully").log(Status.PASS, m);


    }

    public static String screenShotEmbedHtmlWithJiraID(String jiraId, TestExecutionStatus result) {
        String html = null;
        String screenshot = DriverUtils.getScreenshotFullPageAS64();
        if (result.equals(TestExecutionStatus.Passed)) {
            html = "<a href=\"data:image/png;base64," + screenshot + "\" data-featherlight=\"image\"><span class=\"badge white-text green\">" + jiraId + ".img" + "</span></a>\n";
        } else
            html = "<a href=\"data:image/png;base64," + screenshot + "\" data-featherlight=\"image\"><span class=\"badge white-text red\">" + jiraId + ".img" + "</span></a>\n";

        JiraTCResultCollector.testCaseScreenShots.put(jiraId, html);
        return html;
    }

}
