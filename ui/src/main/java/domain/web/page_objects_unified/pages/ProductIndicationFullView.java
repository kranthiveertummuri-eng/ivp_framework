package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.SelenideElement;
import domain.web.pageobjects.components.FullViewComponent;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;
import data.constans.UIStrings;

import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;

public class ProductIndicationFullView implements IProductIndicationFullView {
    private final SelenideElement parent = $x("//p[contains(@id,'CSR_Prod_Indication')]");
    SelenideElement ProductIndicationEditBtn = parent.$x(".//button[@title='Edit']");

    //Edit page
    SelenideElement IndicationMedDRALLTEdit = $x(" //label[text()='Indication - MedDRA LLT']/parent::*//lightning-formatted-text");
    SelenideElement IndicationMedDRAPTEdit = $x(" //label[text()='Indication - MedDRA PT']/parent::*//lightning-formatted-text");
    SelenideElement Indicationreported_TextAreaEdit = $x("//label[text()='Indication Reported']/parent::*//input");
    SelenideElement IndicationsuccessMessage = $x("//li[contains(text(),'Encoded successfully.')]");
    SelenideElement IndicationcloseBtn = $x(" //button[contains(text(),'Close')]");
    private final FullViewComponent fullViewComponent = new FullViewComponent(parent);

    @Override
    public IProductIndicationFullView clickOnProductIndicationEditButton() {

        ProductIndicationEditBtn.click(ClickOptions.usingJavaScript());
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getProductIndicationFullView();
    }

    @Override
    public IProductIndicationFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getProductIndicationFullView();
    }

    @Override
    public IProductIndicationFullView verifyProductIndication(String prodIndication) {
        TimeUtils.tryWaitUntil(() -> prodIndication.equals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.INDICATION_AS_REPORTED))));
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.INDICATION_AS_REPORTED)), prodIndication);
        return UnifiedPageFactory.getProductIndicationFullView();
    }

    @Override
    public IProductIndicationFullView verifyProductIndicationNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, UIStrings.INDICATION_AS_REPORTED+" (NullFlavor)", nfValue);
        return UnifiedPageFactory.getProductIndicationFullView();
    }

    @Override
    public IProductIndicationFullView verifyProdIndicationMedDRALLT(String LLT) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Indication - MedDRA LLT", LLT);
        return UnifiedPageFactory.getProductIndicationFullView();
    }

    @Override
    public IProductIndicationFullView verifyProdIndicationMedDRAPT(String PT) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Indication - MedDRA PT", PT);
        return UnifiedPageFactory.getProductIndicationFullView();
    }

}