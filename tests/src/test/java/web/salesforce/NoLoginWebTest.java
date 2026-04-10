package web.salesforce;

import com.aventstack.extentreports.ExtentTest;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.FeatureExecutor;
import reporting.ExtentReports.ExtentTestManager;
import web.BaseWebTest;

import java.util.ArrayList;
import java.util.List;

public abstract class NoLoginWebTest extends BaseWebTest {
    private final List<Feature> features = new ArrayList<>();
    public NoLoginWebTest add(Feature feature) {
        features.add(feature);
        return this;
    }
    public void trigger() {
        List<Feature> featuresToExecute = new ArrayList<>(features);
        features.clear();
        new FeatureExecutor(featuresToExecute).execute();
    }

    protected void executeBeforeClass(Class executionClass, Runnable beforeClass) {
        ExtentTest beforeClassTest = ExtentTestManager.startTest(executionClass.getName() + " setup", "Setup", executionClass.getPackageName());
        try {
            beforeClass.run();
            ExtentTestManager.getTest().pass("Setup passed");
        } catch (Throwable e) {
            e.printStackTrace();
            ExtentTestManager.getTest().fail("Setup failed");
        } finally {
            ExtentTestManager.endTest(beforeClassTest);
        }
    }

    protected void executeBeforeMethod(Runnable beforeMethod) {
        try {
            beforeMethod.run();
            ExtentTestManager.getTest().pass("Setup passed");
        } catch (Throwable e) {
            e.printStackTrace();
            ExtentTestManager.getTest().fail("Setup failed");
        }
    }
}
