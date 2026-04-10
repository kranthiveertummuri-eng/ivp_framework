package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewEditComponent;
import org.testng.Assert;
import utils.JavaScriptFunction;
import data.constans.UIStrings;
import utils.LocalizationUtils;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.TimeUtils.waitABit;

public class ProductIndicationFullViewEdit implements IProductIndicationFullViewEdit {
    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]");
    SelenideElement ProductIndicationEditBtn = $x("//button[@title='Edit']");

    //Edit page
    SelenideElement IndicationMedDRALLTEdit = $x(" //label[text()='Indication - MedDRA LLT']/parent::*//lightning-formatted-text");
    SelenideElement IndicationMedDRAPTEdit = $x(" //label[text()='Indication - MedDRA PT']/parent::*//lightning-formatted-text");
    SelenideElement Indicationreported_TextAreaEdit = $x("//label[text()='Indication As Reported']/parent::*//input");
    SelenideElement IndicationsuccessMessage = $x("//li[contains(text(),'Encoded successfully.')]");
    SelenideElement IndicationcloseBtn = $x(" //button[contains(text(),'Close')]");

    private SelenideElement productIndicationNewEditParent = $x("(//div[contains(@class, 'windowViewMode-maximized active') or contains(@class, 'slds-modal__container')])[last()]");
    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(productIndicationNewEditParent);

    @Override
    public IProductIndicationFullViewEdit clickOnProductIndicationEditButton() {
        Selenide.sleep(5000);
        JavaScriptFunction.waitForPageLoad();
        ProductIndicationEditBtn.click();
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit VerifyMedraFieldAutoPopulationInEditPage(String medraLLT, String medraPT) {
        JavaScriptFunction.waitForPageLoad();
        String actualLLT = IndicationMedDRALLTEdit.getText();
        System.out.println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$" + actualLLT);
        String expectedLLT = "Fever";
        Assert.assertEquals(actualLLT, expectedLLT);

        String actualPT = IndicationMedDRAPTEdit.getText();
        String expectedPT = "Pyrexia";
        Assert.assertEquals(actualPT, expectedPT);

        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit VerifyEncodedSuccessfullMessageEditPage(String indicationName) {
        JavaScriptFunction.waitForPageLoad();
        Indicationreported_TextAreaEdit.setValue(indicationName).pressEnter();
        IndicationsuccessMessage.exists();
        IndicationcloseBtn.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit setIndicationAsReportedAndPressEnter(String indicationAsReported) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(UIStrings.INDICATION_AS_REPORTED, indicationAsReported);
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit selectIndicationAsReportedNFValue(String nfValue) {
        getCaseProcessingComponents(productIndicationNewEditParent, this).nullFlavorToggleOnOff("Indication_Reported", "On");
        getCaseProcessingComponents(productIndicationNewEditParent,UIStrings.INDICATION_AS_REPORTED+" (NullFlavor)", this).selectPickList(nfValue);
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductFullView clickSave() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductIndicationFullViewEdit clickSaveAndNew() {
        fullViewEditComponent.clickSaveAndNew();
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit verifyEncodedSuccessfullyMessageAndClickClose() {
        Assert.assertTrue(fullViewEditComponent.checkIfEncodedSuccessfullyMessageExist());
        fullViewEditComponent.clickButton(UIStrings.CLOSE);
        JavaScriptFunction.waitForHTML(); waitABit();
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit verifyMedDraEncodedFailureMessageAndClickClose() {
        Assert.assertTrue(fullViewEditComponent.checkIfMedDraEncodedFailureMessageExist());
        fullViewEditComponent.clickButton(UIStrings.CLOSE);
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit verifyIndicationAsReportedLabel() {
        fullViewEditComponent.checkIfFieldIsVisible(UIStrings.INDICATION_AS_REPORTED);
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit verifyIndicationAsReportedMaxLength(String length) {
        Assert.assertEquals(length, fullViewEditComponent.getFieldTextMaxLength(UIStrings.INDICATION_AS_REPORTED));
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit verifyToolTip(String label, String toolTip) {
        Assert.assertEquals(toolTip,fullViewEditComponent.getToolTipTextMessage(label),
                "ToolTip text message for label "+label+" is incorrect");
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit verifyIndicationMedDRALLTLabel() {
        productIndicationNewEditParent.$x(".//*[text()='"+UIStrings.INDICATION_MED_DRA_LLT+"']")
                .shouldBe(Condition.visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }


    @Override
    public IProductIndicationFullViewEdit verifyIndicationMedDRAPTLabel() {
        productIndicationNewEditParent.$x(".//*[text()='"+UIStrings.INDICATION_MED_DRA_PT+"']")
                .shouldBe(Condition.visible, Duration.ofSeconds(20));
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }


    @Override
    public IProductIndicationFullViewEdit verifyIndicationAsReportedValue(String value) {
        JavaScriptFunction.waitForHTML(); waitABit(); Selenide.sleep(5000);
        Assert.assertEquals(value,fullViewEditComponent.getFieldInputText(UIStrings.INDICATION_AS_REPORTED));
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit verifyIndicationAsReportedNFValue(List<String> value) {
        waitForHTML();
        $x("//*[contains(text(),'" + UIStrings.INDICATION_AS_REPORTED + "')]/ancestor::div[contains(@class,'customS')]/parent::*//input[contains(@name,'_NF_Toggle')]")
                .shouldBe(Condition.exist,Duration.ofSeconds(25)).execute(jsClick());
        Assert.assertEquals(value,fullViewEditComponent.getPickListValues(UIStrings.INDICATION_AS_REPORTED+" (NullFlavor)"));
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit selectNFIndicationAsReportedValue(String value) {

        getCaseProcessingComponents(parent,UIStrings.INDICATION_AS_REPORTED+" (NullFlavor)", this).selectPickList(value);
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }


    @Override
    public IProductIndicationFullViewEdit verifyIndicationMedDRAPTValue(String value) {
        Assert.assertEquals(value, fullViewEditComponent.getFieldMedDraText(UIStrings.INDICATION_MED_DRA_PT));
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullViewEdit verifyIndicationMedDRALLTValue(String value) {
        Assert.assertEquals(value,  fullViewEditComponent.getFieldMedDraText(UIStrings.INDICATION_MED_DRA_LLT));
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }


}