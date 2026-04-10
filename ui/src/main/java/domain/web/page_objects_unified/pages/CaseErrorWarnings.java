package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.*;
import data.SystemProperties;
import org.testng.Assert;
import reporting.ExtentReports.ExtentTestManager;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.INLINE_CENTER;

public class CaseErrorWarnings implements ICaseErrorWarnings {
    private final SelenideElement caseErrorWarningWidgetParent = $x("//"+SystemProperties.NAMESPACE_CORE.toLowerCase()+"-case-error-and-warning-new[@class='" + SystemProperties.NAMESPACE_CORE + "CaseErrorAndWarning']");
    private final SelenideElement caseErrorWarningViewAllButton = $x("//button[@title='View All']");
    private final SelenideElement caseErrorWarningRecalculateButton = $x("//button[@title='Recalculate']");
    private final SelenideElement caseErrorWarningCollapseExpandButton = $x("//*[contains(text(),'Case Errors / Warnings')]/ancestor::span/following-sibling::div//*[@title='Delete']");
    private final SelenideElement caseErrorWarningSection = $x("//*[contains(text(),'Case Errors')]");

    @Override
    public ICaseErrorWarnings clickWarningIcon(String Message) {
        SelenideElement txtEle = null;
        txtEle = $x("//lightning-base-formatted-text[text()='" + Message + "']//ancestor::tr//th//button[@name='ErrorsAndWarnings']");
        txtEle.execute(jsClick());
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings clickWarningIconinFullview(String Message) {
        SelenideElement txtEle = null;
        txtEle = $x("//section[contains(@class,'tabContent active')]//span[contains(text(), 'Severity')]/ancestor::span[contains(@class, '_Grid')]//td[contains(@data-label, 'Message')]//lightning-base-formatted-text[text()='" + Message + "']//ancestor::tr//th//button[@name='ErrorsAndWarnings']");
        txtEle.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings verifyCaseErrorWarningMessageinFullview(String Message) {
        SelenideElement txtEle = null;
        txtEle = $x("//section[contains(@class,'tabContent active')]//ancestor::span//td[contains(@data-label, 'Message')]//lightning-base-formatted-text[text()='" + Message + "']");
        System.out.println("Expected:" + Message + " -- Actual:" + txtEle.getText());
        txtEle.shouldHave(text(Message));
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings verifyCaseErrorWarningMessageNotAvailableInFullView(String Message) {
        Selenide.sleep(10000);
        JavaScriptFunction.waitForPageLoad();
        caseErrorWarningSection.scrollIntoView(INLINE_CENTER);
        ElementsCollection txtEle = $$x("//*[contains(text(),'"+Message+"')]");
        if (txtEle.size() < 1) {
            ExtentTestManager.getTest().pass("DVC warning/Error is not present.");
        } else {
            ExtentTestManager.getTest().fail("DVC warning/Error is present.");
        }
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings verifyCaseErrorWarningSectioninFullview(String Section) {
        SelenideElement txtEle = null;
        txtEle = $x("//section[contains(@class,'tabContent active')]//span[contains(text(), 'Section')]/ancestor::span[contains(@class, '_Grid')]//td[contains(@data-label, 'Section')]//lightning-base-formatted-text[text()='" + Section + "']");
        System.out.println("Expected:" + Section + " -- Actual:" + txtEle.getText());
        txtEle.shouldHave(text(Section));
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings scrollToCaseErrorWarningCard() {
        caseErrorWarningRecalculateButton.shouldBe(visible, Duration.ofSeconds(10)).scrollIntoView(true);
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings verifyCaseErrorWarningHeader() {
        SelenideElement txtEle = null;
        txtEle = $x("(//span[@class='slds-accordion__summary-content slds-card__header-title']//span)[2]");
        txtEle.exists();
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings verifyCaseErrorWarningMessage(String expValue) {
        SelenideElement txtEle = null;
        txtEle = $x("//lightning-base-formatted-text[text()='" + expValue + "']");
        System.out.println("Expected:" + expValue + " -- Actual:" + txtEle.getText());
        txtEle.shouldHave(text(expValue),Duration.ofSeconds(20)).scrollIntoView(INLINE_CENTER);
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings verifyCaseErrorWarningMessage(String expValue, boolean status, int count) {
        SelenideElement txtEle = null;
        txtEle = $x("//lightning-base-formatted-text[text()='" + expValue + "']");
        if(status) {
            txtEle.shouldHave(text(expValue), Duration.ofSeconds(20)).scrollIntoView(INLINE_CENTER);
            verifyCaseErrorWidgetRecordsCount(expValue,count);
        }else {
            verifyCaseErrorWidgetRecordsCount(expValue,count);
        }
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings verifyCaseErrorWarningSectionName(String expValue) {
        SelenideElement txtEle = null;
        txtEle = $x("//lightning-base-formatted-text[text()='" + expValue + "']");
        System.out.println("Expected:" + expValue + " -- Actual:" + txtEle.getText());
        txtEle.shouldHave(text(expValue));
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings clickCaseErrorandWarning(String expValue) {
        SelenideElement txtEle = null;
        txtEle = $x("//lightning-base-formatted-text[text()='" + expValue + "']/parent::*/parent::*/parent::*/parent::*/parent::*/child::th//button");
        txtEle.shouldBe(exist,TimeUtils.TIMEOUT_XL).execute(jsClick());
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings clickCaseErrorandWarningViewALLBtn() {
        if (caseErrorWarningViewAllButton.exists()) {
            caseErrorWarningViewAllButton.click(ClickOptions.usingJavaScript());
        }
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings clickCaseErrorandWarningRecalculateBtn() {
        caseErrorWarningRecalculateButton.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseErrorWarnings();
    }

    @Override
    public ICaseErrorWarnings clickCaseErrorandWarningCollpasExpandBtn() {
        caseErrorWarningCollapseExpandButton.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getCaseErrorWarnings();
    }
    @Override
    public ICaseErrorWarnings verifyWarningIconIsDisplayedUnderCaseErrorsWarningWidget() {
        SelenideElement warningIcon = caseErrorWarningWidgetParent.$x(".//lightning-primitive-icon[.//@data-key='warning']");
        warningIcon.shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER);
        waitForHTML();
        Assert.assertTrue(warningIcon.isDisplayed(), "'Warning' icon is not displayed");
        return UnifiedPageFactory.getCaseErrorWarnings();
    }
    @Override
    public ICaseErrorWarnings verifyErrorIconIsDisplayedUnderCaseErrorsWarningWidget() {
        Selenide.refresh();
        waitForHTML();
        SelenideElement warningIcon = caseErrorWarningWidgetParent.$x(".//lightning-primitive-icon[.//@data-key='error']");
        warningIcon.shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER);
        waitForHTML();
        Assert.assertTrue(warningIcon.isDisplayed(), "'Error' icon is not displayed");
        return UnifiedPageFactory.getCaseErrorWarnings();
    }
    @Override
    public ICaseErrorWarnings verifyCaseErrorWidgetRecordsCount(int recordsCount) {
        ElementsCollection caseErrorsRecords = caseErrorWarningWidgetParent.$$x(".//table//tbody//tr");
        caseErrorsRecords.last().shouldBe(visible, TimeUtils.TIMEOUT_XL).scrollIntoView(INLINE_CENTER);
        waitForHTML();
        Assert.assertEquals(caseErrorsRecords.size(), recordsCount);
        return UnifiedPageFactory.getCaseErrorWarnings();
    }
 @Override
    public ICaseErrorWarnings verifyCaseErrorWidgetRecordsCount(String message,int recordsCount) {
        ElementsCollection caseErrorsRecords = caseErrorWarningWidgetParent.$$x(".//table//tbody//tr //*[text()='"+message+"']");
        if(recordsCount>0) {
            caseErrorsRecords.last().shouldBe(visible, TimeUtils.TIMEOUT_XXL).scrollIntoView(INLINE_CENTER);
            Assert.assertEquals(caseErrorsRecords.shouldHave(CollectionCondition.size(recordsCount), TimeUtils.TIMEOUT_XXL).size(),recordsCount);
        }
        else {
            caseErrorWarningWidgetParent.scrollIntoView(true);
          Assert.assertEquals(caseErrorsRecords.shouldHave(CollectionCondition.size(recordsCount), TimeUtils.TIMEOUT_XXL).size(),recordsCount);
        }
     return UnifiedPageFactory.getCaseErrorWarnings();
    }

}
