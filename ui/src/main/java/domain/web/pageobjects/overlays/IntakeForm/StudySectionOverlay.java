package domain.web.pageobjects.overlays.IntakeForm;

import com.codeborne.selenide.*;
import data.SystemProperties;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import org.openqa.selenium.Keys;
import utils.JavaScriptFunction;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.JavaScriptFunction.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class StudySectionOverlay implements IStudySectionOverlay {

    SelenideElement parent = $("div.slds-modal__content.slds-p-around--medium");

    //SelenideElement protocolID_Txt = parent.$$("label").find(text("Protocol ID")).parent().$x(".//input");
    //SelenideElement protocolID_Txt = $x("//input[contains(@name,'DIVPBASE__Study_Number__c') and contains(@id,'input-')]");
    SelenideElement protocolID_Txt = $x("//input[contains(@name,'" + SystemProperties.CORE_PACKAGE + "__Study_Number__c') and contains(@id,'input-')]");
    SelenideElement studyBrowser_Btn = parent.$x(".//button[@title='Study Browser']");
    SelenideElement studySite_Txt = parent.$$("label").find(exactText("Study Site")).parent().$x(".//input");
    SelenideElement studyType_Txt = parent.$$("lightning-input").find(exactText("Study Type")).parent().$x(".//input");
    SelenideElement studyDescription_Txt = parent.$$("label").find(exactText("Study Description")).parent().$x(".//textarea");
    SelenideElement projectID_Txt = parent.$$("lightning-input").find(exactText("Project ID")).parent().$x(".//input");
    SelenideElement studyPhase_Txt = parent.$$("lightning-input").find(exactText("Study Phase")).parent().$x(".//input");
    SelenideElement studyTitle_Txt = parent.$$("label").find(exactText("Study Title")).parent().$x(".//textarea");
    SelenideElement save_Btn = parent.$$("button").find(exactText("Save"));
    SelenideElement cancel_Btn = parent.$$("button").find(exactText("Cancel"));


    SelenideElement studyGroupsParent = $x(".//div[@class='" + SystemProperties.CORE_PACKAGE + "StudyBrowserProtocolPhase']");
    SelenideElement selectButton = studyGroupsParent.$x(".//thead//th//span[text()='Choose a Row to Select']");
    SelenideElement protocolPhase = studyGroupsParent.$x(".//thead//th//span[text()='Protocol Phase']");
    SelenideElement blindingType = studyGroupsParent.$x(".//thead//th//span[text()='Blinding Type']");
    SelenideElement blindingStatus = studyGroupsParent.$x(".//thead//th//span[text()='Blinding Status']");
    SelenideElement startDate = studyGroupsParent.$x(".//thead//th//span[text()='Start Date']");
    SelenideElement endDate = studyGroupsParent.$x(".//thead//th//span[text()='End Date']");

    SelenideElement studyProductParent = $x(".//article[@class='slds-card " + SystemProperties.CORE_PACKAGE + "StudyProducts']");
    SelenideElement studyProductName_Dropdown = studyProductParent.$x(".//select");
    SelenideElement add_BtnStudyGroup = $x("//article[contains(@class,'StudyProducts')]//button[text()='Add']");
    SelenideElement add_BtnStudyProduct = studyProductParent.$x(".//button[text()='Add']");
    ElementsCollection studyProductList = studyProductParent.$$x(".//tbody//tr//lightning-base-formatted-text");
    SelenideElement productNameUnderStudyProduct = studyProductParent.$x(".//tbody//tr//lightning-base-formatted-text");
    SelenideElement studyProductAddAllBtn = studyProductParent.$x(".//button[text()='Add All']");

    @Override
    public IStudySectionOverlay fillProtocolID(String protocolID) {
        protocolID_Txt.shouldBe(visible, Duration.ofSeconds(15)).shouldBe(enabled).clear();
        protocolID_Txt.setValue(protocolID);
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudyBrowserSectionOverlay launchStudyBrowser() {
        studyBrowser_Btn.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getStudyBrowserSectionOverlay();
    }


    @Override
    public IStudySectionOverlay fillStudySite(String studySite) {
        studySite_Txt.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).setValue(studySite);
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay selectBlindingStatus(String blindingStatus) {
        selectItem(parent, "Blinding Status", blindingStatus);
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyStudyType(String StudyType) {
        studyType_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(attribute("value", StudyType));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyStudyDescription(String StudyDescription) {
        studyDescription_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(attribute("value", StudyDescription));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyProjectID(String ProjectID) {
        projectID_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(attribute("value", ProjectID));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyStudySite(String StudySite) {
        studySite_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(attribute("value", StudySite));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyStudyPhase(String StudyPhase) {
        studyPhase_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(attribute("value", StudyPhase));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyStudyTitle(String StudyTitle) {
        studyTitle_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(attribute("value", StudyTitle));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifySelectButtonShouldDisplay() {
        selectButton.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyProtocolPhaseShouldDisplay() {
        protocolPhase.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyBlindingTypeShouldDisplay() {
        blindingType.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyBlindingStatusShouldDisplay() {
        blindingStatus.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyStartDateShouldDisplay() {
        startDate.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyEndDateShouldDisplay() {
        endDate.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyProtocolPhaseCount(int count) {
        ElementsCollection protocolPhaseCount = studyGroupsParent.$$x(".//tbody//tr");
        protocolPhaseCount.shouldHave(size(count));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyProtocolPhaseMultipleRecords() {
        ElementsCollection protocolPhaseCount = studyGroupsParent.$$x(".//tbody//tr");
        protocolPhaseCount.shouldHave(CollectionCondition.sizeGreaterThan(1));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay selectStudyProductName(String StudyProductName) {
        studyProductName_Dropdown.selectOption(StudyProductName);
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay verifyProductNameUnderStudyProducts(String StudyProductName) {
        productNameUnderStudyProduct.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(StudyProductName));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay clickOnAddButtonStudyGroups() {
        waitForPageLoadNew();
        add_BtnStudyGroup.shouldBe(visible, Duration.ofSeconds(20));
        add_BtnStudyGroup.scrollIntoView(true);
        Selenide.sleep(8000);
        add_BtnStudyGroup.execute(jsClick());
        Selenide.sleep(8000);
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay clickOnAddButtonStudyProduct() {
        waitForHTML();
        Selenide.sleep(5000);
        studyProductParent.shouldBe(visible);
        JavaScriptFunction.waitForPageLoadNew();
        add_BtnStudyProduct.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        studyProductList.shouldHave(sizeGreaterThan(0));
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay clickOnAddAllStudyProductBtn() {
        waitForHTML();
        Selenide.sleep(5000);
        studyProductParent.shouldBe(visible);
        JavaScriptFunction.waitForPageLoadNew();
        studyProductAddAllBtn.shouldBe(visible).shouldBe(enabled).click(ClickOptions.usingJavaScript());
        studyProductList.shouldHave(sizeGreaterThan(0));
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay selectBlindingType(String BlindingType) {
        SelenideElement blindingType = $x("(.//lightning-base-formatted-text[text()='" + BlindingType + "']//preceding::span[text()][1])[1]");
        blindingType.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay clickOnSaveButton() {
        save_Btn.shouldBe(visible, Duration.ofSeconds(10)).scrollIntoView(true);
        Selenide.sleep(8000);
        save_Btn.click();
        waitForSpinnerToDisappear();
        waitForPageLoadNew();
        Selenide.sleep(10000);
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay clickOnCancelButton() {
        cancel_Btn.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    public void selectItem(SelenideElement parent, String comboboxName, String item) {
        SelenideElement comboboxInput = parent.$$x(".//label").find(exactText(comboboxName)).parent().parent().parent().parent().$x(".//input");
        comboboxInput.sendKeys(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }

    @Override
    public IStudySectionOverlay fillStudyDescription(String studyDescription) {
        studyDescription_Txt.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).setValue(studyDescription);
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IStudySectionOverlay selectStudyType(String StudyType) {
        selectItem(parent, "Study Type", StudyType);
        return CaseIntakePageFactory.getStudySectionOverlay();
    }
}
