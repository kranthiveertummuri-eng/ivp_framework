package domain.web.page_objects_unified.pages;

import com.aventstack.extentreports.Status;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.testng.Assert;
import reporting.ExtentReports.ExtentTestManager;
import utils.JavaScriptFunction;

import java.util.List;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class ReporterGridView implements IReporterGridView {


    //Grid View
    private final SelenideElement parent = $x("//div[contains(@class, 'slds')]");
    private final SelenideElement editiconReporter = $x("//section[contains(@class,'tabContent active')]//div//button[@name='edit']");
    private final SelenideElement deleteiconReporter = $x("//section[contains(@class,'tabContent active')]//div//button[@name='delete']");
    private final SelenideElement reporterName = $x("//section[contains(@class,'tabContent active')]//div//button[@name='view']");
    private final SelenideElement reporterNewButton = $x("//section[contains(@class,'tabContent active')]//button[@title='New']");


    @Override
    public IReporterGridView verifyReporterNameText(String ReporterName) {
        String Actualreportername = reporterName.getText();
        Assert.assertEquals(Actualreportername, ReporterName);
        return UnifiedPageFactory.getReporterGridView();
    }


    @Override
    public IReporterGridView clickReporterNewButton() {
        JavaScriptFunction.waitForPageLoad();
        waitForSpinnerToDisappear();
        getCaseProcessingComponents(parent, this).clickGridNewButton("Reporters");
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getReporterGridView();
    }

    @Override
    public IReporterGridView clickReporterGridLink(String gridLink) {
        JavaScriptFunction.waitForPageLoad();
        JavaScriptFunction.waitForPageLoad();
        getCaseProcessingComponents(parent, this).clickGridLink("Reporter Name", gridLink);
        return UnifiedPageFactory.getReporterGridView();
    }

    @Override
    public IReporterGridView clickReporterGridEditIcon(String gridLink) {
        Selenide.sleep(5000);
        getCaseProcessingComponents(parent, this).clickGridEditIcon("Reporters", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getReporterGridView();
    }

    @Override
    public IReporterGridView clickReporterGridDeleteIcon(String gridLink) {
        getCaseProcessingComponents(parent, this).clickGridDeleteIcon("Reporters", gridLink);
        waitForSpinnerToDisappear();
        return UnifiedPageFactory.getReporterGridView();
    }

    @Override
    public IReporterGridView clickReorderButton() {
        getCaseProcessingComponents(parent, this).clickGridReorderButton("Reporters");
        return UnifiedPageFactory.getReporterGridView();
    }

    @Override
    public IReporterGridView clickReorderSaveButton() {
        getCaseProcessingComponents(parent, this).clickGridReorderSaveButton("Reporters");
        return UnifiedPageFactory.getReporterGridView();
    }

    @Override
    public IReporterGridView clickReorderCancelButton() {
        getCaseProcessingComponents(parent, this).clickGridReorderCancelButton("Reporters");
        return UnifiedPageFactory.getReporterGridView();
    }

    @Override
    public IReporterGridView performReorderingReporterReorders(String[] linkVal, String reorderOption) {
        getCaseProcessingComponents(parent, this).performReorderingRecords("Reporters", linkVal, reorderOption);
        return UnifiedPageFactory.getReporterGridView();
    }

    @Override
    public IReporterGridView verifyReporterReorderList(List<String> reorderValues) {

        if (reorderValues.equals(getCaseProcessingComponents(parent, this).getReorderLists("Reporters"))) {
            ExtentTestManager.getTest().createNode("Verifying Reporter records after reorder action performed.").log(Status.PASS, "Actual Records:" + getCaseProcessingComponents(parent, this).getReorderLists("Reporters") + " Expected Records:" + reorderValues);
        } else {
            ExtentTestManager.getTest().createNode("Verifying Reporter records after reorder action performed.").log(Status.FAIL, "Actual Records:" + getCaseProcessingComponents(parent, this).getReorderLists("Reporters") + " Expected Records:" + reorderValues);
        }
        return UnifiedPageFactory.getReporterGridView();
    }

    @Override
    public List<String> getReporterReorderList() {

        return getCaseProcessingComponents(parent, this).getReorderLists("Reporters");
    }


}
