package reporting.CustomOperations;

import com.aventstack.extentreports.Status;
import org.testng.Assert;
import reporting.ExtentReports.ExtentTestManager;

public class PdfAssertionUtil {

    public void pdfAssertion(boolean condition, String ExpectedResult, String actualElements, String sectionName) {
        try {
            Assert.assertTrue(condition);
            ExtentTestManager.getTest().createNode("Section: " + sectionName)
                    .log(Status.PASS, "Actual List: [" + actualElements + "]")
                    .log(Status.PASS, "Expected List: " + ExpectedResult.toString());
        } catch (AssertionError e) {
            ExtentTestManager.getTest().createNode("Section: " + sectionName)
                    .log(Status.FAIL, "Actual List: [" + actualElements + "]")
                    .log(Status.FAIL, "Expected List: " + ExpectedResult.toString());
            ExtentTestManager.getTest().log(Status.INFO,"Sorting order is incorrect");

        }

    }


}
