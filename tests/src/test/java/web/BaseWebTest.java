package web;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import domain.web.FeatureContext;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import engine.DriverConfigurator;
import engine.DriverUtils;
import helpers.Environment;
import lombok.extern.java.Log;
import data.models.caseintake.InboxComponentModel;
import org.aeonbits.owner.ConfigFactory;
import org.apache.commons.lang3.StringUtils;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.SessionId;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;
import org.testng.xml.XmlSuite;
import reporting.ExtentReports.ExtentTestManager;
import reporting.ExtentReports.TestCaseReportPaths;
import reporting.LightningCustomEmailReport;
import reporting.suiteExecutionTimeStamp;
import salesforce.SalesforceClient;
import salesforce.SalesforceController;
import synapsert.SerializeArtifacts;
import utils.TestContext;
import utils.TestData;
import utils.TestListener;

import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import static data.SystemProperties.*;
import static reporting.ExtentReports.TestCaseReportPaths.reportsPathWithTestCaseThreadIDMap;
import static utils.JavaScriptFunction.waitForHTML;

@Log
@Listeners({TestListener.class, LightningCustomEmailReport.class})
public class BaseWebTest {
    private final static ConcurrentMap<String, Object> ENV_PROPERTIES = new ConcurrentHashMap<>();
    protected static Environment testEnvironment;

    @BeforeSuite(alwaysRun = true)
    protected void beforeSuite(ITestContext context) {
        suiteExecutionTimeStamp.startTime= System.currentTimeMillis();
        if (StringUtils.isNotEmpty(context.getSuite().getParameter("retry_count"))) {
            ConfigFactory.setProperty("retry_count", context.getSuite().getXmlSuite().getParameter("retry_count"));
        } else {
            ConfigFactory.setProperty("retry_count", "0");
        }
        if (PARALLEL_MODE != null && THREAD_COUNT != null) {
            context.getSuite().getXmlSuite().setParallel(XmlSuite.ParallelMode.getValidParallel(PARALLEL_MODE));
            context.getSuite().getXmlSuite().setThreadCount(Integer.parseInt(THREAD_COUNT));
        }
        TestData.readAndStoreTestData(TESTS_ARTIFACTS_FOLDER_PATH + "Output-" + environmentName.toUpperCase() + ".csv");
    }

    @Parameters({"environment"})
    @BeforeSuite(description = "Initialize web driver configuration", alwaysRun = true)
    protected void configureEnvironment() {
        ConfigFactory.setProperty("env", PTE_CODE);
        testEnvironment = ConfigFactory.create(Environment.class);
        DriverConfigurator.configure();//this method doesn't open the browser yet
    }


    @AfterMethod(alwaysRun = true, description = "After method")
    protected void tearDown(Method method, ITestResult testResult, ITestContext testContext) {
        if (testResult.getStatus() == 3) {
            ExtentTestManager.getTest().getExtent().removeTest(ExtentTestManager.getTest());
            testContext.getFailedTests().removeResult(testResult);
            TestCaseReportPaths.reportsPathTestCasesMultiMap.get(reportsPathWithTestCaseThreadIDMap.get((int) (long) (Thread.currentThread().getId())));
            TestCaseReportPaths.reportsPathTestCasesMultiMap.removeAll(reportsPathWithTestCaseThreadIDMap.get((int) (long) (Thread.currentThread().getId())));
            reportsPathWithTestCaseThreadIDMap.remove(reportsPathWithTestCaseThreadIDMap.get((int) (long) (Thread.currentThread().getId())));
        } else {
            ExtentTestManager.endTest(ExtentTestManager.getTest());
        }
       /* if (ENV_PROPERTIES.isEmpty()) {
            ofNullable(getProperties().getProperty("java.vm.version")).ifPresent(p -> ENV_PROPERTIES.put("java_version", p));
            ofNullable(getProperties().getProperty("os.name")).ifPresent(p -> ENV_PROPERTIES.put("os_name", p));
            ofNullable(System.getenv("GITLAB_USER_NAME")).ifPresent(p -> ENV_PROPERTIES.put("gitlab_user_name", p));
            ofNullable(testEnvironment.getEnvUrl()).ifPresent(p -> ENV_PROPERTIES.put("URL", p));
            ENV_PROPERTIES.putAll(((RemoteWebDriver) WebDriverRunner.getWebDriver()).getCapabilities().asMap());
        }*/
        TestContext.resetValues();
    }

    @AfterClass(alwaysRun = true)
    public void clearApiClients() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            SessionId sessionid = ((RemoteWebDriver) WebDriverRunner.getWebDriver()).getSessionId();
            log.info("Session is -> " + sessionid);
            log.info(LocalDateTime.now().toString());
            DriverUtils.stop();
        }
        // Handles token expiration
        SalesforceClient.clearClients();
    }

    @AfterSuite(alwaysRun = true)
    protected void afterSuite() {
        SerializeArtifacts.serialize();
        suiteExecutionTimeStamp.endTime= System.currentTimeMillis();
    }

    @AfterClass(alwaysRun = true)
    public void clearFeatureContext() {
        FeatureContext.resetContext();
    }

    private void cleanUpInboxes(String id) {
        SalesforceController.deleteInbox(id);
    }

    private void cleanUpIntakes(String id) {
        SalesforceController.deleteIntake(id);
    }

    protected InboxComponentModel getUpdatedIntakeModel() {
        String intakeNumber = new IntakeItemRecordPage().recordPageHeader().getInboxName();
        String intakeId = APIPageFactory.getIntakeQuery().getIntakeIdByIntakeName(intakeNumber);
        InboxComponentModel inboxItemModel = InboxComponentModel.builder()
                .intakeItem(intakeNumber)
                .id(intakeId)
                .build();
        log.info(inboxItemModel.toString());
        Selenide.refresh();
        waitForHTML();
        return inboxItemModel;
    }
}
