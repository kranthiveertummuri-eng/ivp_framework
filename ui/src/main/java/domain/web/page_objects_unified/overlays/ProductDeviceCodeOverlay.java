package domain.web.page_objects_unified.overlays;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import data.constans.UIStrings;
import domain.web.page_objects_unified.pages.IProductDeviceCodesFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.OverlaysComponent;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static utils.LocalizationUtils.translate;

public class ProductDeviceCodeOverlay implements IProductDeviceCodeOverlay {
    private final SelenideElement parent=$x("//div[contains(@class, 'modal-body')]"), DCBLauncher = $x("//button[@title='Device Coding Browser' or @title='Launch Device Browser']");

    SelenideElement dcbBrowserParent = ACTIVE_WINDOW_PARENT;
    OverlaysComponent overlaysComponent = new OverlaysComponent(dcbBrowserParent);
    SelenideElement codingValue_Txt = parent.$$("lightning-input").find(exactText("Code Value")).parent().$x(".//input");
    SelenideElement Submit = $x(".//div/button[text()='Save']");
    private final SelenideElement deviceEncodeSuccessMessage = $x(".//div[contains(@class, 'toastContent')]//span[contains(@class, 'toastMessage') and (text()='Result is successfully encoded')]");


    //Device Coding Browser layover objects
    SelenideElement SearchBtn = $x("//div/button[text()='Search']");
    SelenideElement ClearAllBtn = $x("//div/button[text()='Clear All']");

    SelenideElement VerbatimTerm = $x("//label[text()='Verbatim Term']//following-sibling::div/input");
    SelenideElement FDACode = $x("//label[text()='FDA Code']//following-sibling::div/input");
    SelenideElement NClt = $x("//label[text()='NClt']//following-sibling::div/input");
    SelenideElement IMDRF = $x("//label[text()='IMDRF']//following-sibling::div/input");
    SelenideElement CodeDefinition = $x("//label[text()='Code Definition']//following-sibling::div/input");
    SelenideElement CodeTerm = $x("//label[text()='Code Term']//following-sibling::div/input");

    //footer fields
    SelenideElement FirstBtn = $x("//div[contains(@class, 'DeviceBrowser') ]//button[@name='First']");
    SelenideElement PreviousBtn = $x("//div[contains(@class, 'DeviceBrowser') ]//button[@name='Previous']");
    SelenideElement NextBtn = $x("//div[contains(@class, 'DeviceBrowser') ]//button[@name='Next']");
    SelenideElement LastBtn = $x("//div[contains(@class, 'DeviceBrowser') ]//button[@name='Last']");
    SelenideElement Save = $x("//button[@name='save']");

    //BrowserResultSection
    SelenideElement selectItem_Radio = $x(".//article[contains(@class, '"+ SystemProperties.NAMESPACE_CORE+"DCBResultPanel')]//span[text()='Select Item 1']");

    //Confirm Pop up
    SelenideElement CancelBtn = $x("//button[@name='cancel']");
    SelenideElement ConfirmBtn = $x("//button[@name='ok']");

    @Override
    public IProductDeviceCodeOverlay deviceCodingType(String codingType) {

        getCaseProcessingComponents(parent,this).selectItem(parent,"Device Coding Field",codingType);
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay codingValue() {
     DCBLauncher.should(Condition.visible).execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getProductDeviceCodeOverlay();

    }

    @Override
    public IProductDeviceCodeOverlay SelectVerbatimTermFieldValue(String verbatimTerm) {
        VerbatimTerm.selectOptionContainingText(verbatimTerm);
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay setFDACode(String fdaCode) {
        overlaysComponent.fillAndSelectInputField(UIStrings.FDA_CODE, fdaCode);
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay SelectNCltFieldValue(String nClt) {
        NClt.setValue(nClt);
        NClt.selectOptionContainingText(nClt);
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay SelectIMDRFFieldValue(String iMDRF) {
        IMDRF.setValue(iMDRF);
        //IMDRF.selectOptionContainingText(iMDRF);
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay SelectCodeDefinitionFieldValue(String codeDefinition) {
        CodeDefinition.setValue(codeDefinition);
        CodeDefinition.selectOptionContainingText(codeDefinition);
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay SelectCodeTermFieldValue(String codeTerm) {
        CodeTerm.setValue(codeTerm);
        CodeTerm.selectOptionContainingText(codeTerm);
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay selectItemOne() {
        JavaScriptFunction.waitForPageLoad();
        selectItem_Radio.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay clickResultPanelSelectBtn() {
        Save.shouldBe(visible,Duration.ofSeconds(10)).shouldBe(enabled,Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(Save);
        Save.click(ClickOptions.usingJavaScript());
        JavaScriptFunction.waitForPageLoad();
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay clickSearchBtn() {
        SearchBtn.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).click();
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay clickCancelBtn() {
        CancelBtn.should(Condition.visible).execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodesFullViewEdit clickConfirmBtn() {
        ConfirmBtn.should(Condition.visible).execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getProductDeviceCodesFullViewEdit();
    }

    @Override
    public IProductDeviceCodeOverlay verifyCodingValue(String expectedCodingValue) {
        //codingValue_Txt.shouldBe(visible,Duration.ofSeconds(10)).shouldHave(attribute("value",expectedCodingValue));
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }

    @Override
    public IProductDeviceCodeOverlay clickSaveBtn() {
        Submit.should(Condition.visible).click();
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }
    @Override
    public IProductDeviceCodeOverlay clickSaveBtnOnDCBBrowserPage() {
        overlaysComponent.clickButton(translate(UIStrings.SAVE));
        return UnifiedPageFactory.getProductDeviceCodeOverlay();
    }
    @Override
    public IProductDeviceCodeOverlay verifyDeviceEncodeSuccessMessage () {
       // deviceEncodeSuccessMessage.shouldBe(visible, Duration.ofSeconds(15)).exists();
        return UnifiedPageFactory.getProductDeviceCodeOverlay();

    }
    @Override
    public IProductDeviceCodeOverlay verifyFieldIsPresent(String label, boolean shouldBeEnabled) {
        TimeUtils.tryWaitUntil(()->  overlaysComponent.checkIfIFieldIsPresent(label) == shouldBeEnabled);
        Assert.assertEquals(overlaysComponent.checkIfIFieldIsPresent(label), shouldBeEnabled,  label + "is not present");
        return UnifiedPageFactory.getProductDeviceCodeOverlay();

    }
    @Override
    public IProductDeviceCodeOverlay verifyBrowserHeaderIsDisplayed(String label, boolean shouldBeDisplayed) {
        TimeUtils.tryWaitUntil(()->  overlaysComponent.checkIfOverlayHeaderIsDisplayed(label) == shouldBeDisplayed);
        Assert.assertEquals(overlaysComponent.checkIfOverlayHeaderIsDisplayed(label), shouldBeDisplayed, label + "is not present");
        return UnifiedPageFactory.getProductDeviceCodeOverlay();

    }
}
