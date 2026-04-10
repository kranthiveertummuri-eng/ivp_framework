package domain.web.page_objects_unified.pages;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import reporting.ExtentReports.ExtentTestManager;
import utils.JavaScriptFunction;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class ProductInformationFullViewEdit implements IProductInformationFullViewEdit {

    SelenideElement products_ProdNameAsRepo_xpath = $x("//label[text()='Product Name As Reported' or text()='Product Name as Reported']/parent::*//input");
    SelenideElement products_GenericNameTxtBox_xpath = $x("//label[text()='Generic Name']/parent::*//textarea");
    SelenideElement products_EncodeGreenIcon_xpath = $x("(//td[@class='product_encoded'])[2]");

    //Product information fields xpath before edit
    SelenideElement products_GenericNameTxtBoxBefore_xpath = $x("//span[text()='Generic Name']/parent::*//lightning-formatted-text");
    SelenideElement products_ProductIndicatorBefore_xpath = $x("//span[text()='Product Indicator']/parent::*//lightning-formatted-text");
    SelenideElement products_ProductNameBefore_xpath = $x("//span[text()='Product Name']/parent::*//lightning-formatted-text");
    SelenideElement products_CountrywhereDrugwasobtainedBefore_xpath = $x("//label[text()='Country Where Drug was Obtained']/parent::*//lightning-formatted-text");
    SelenideElement products_ConcentrationBefore_xpath = $x("//span[text()='Concentration']/parent::*/div");
    SelenideElement products_FormulationBefore_xpath = $x("//label[text()='Formulation']/parent::*//lightning-formatted-text");
    SelenideElement products_CompoundedProductBefore_xpath = $x("//span[text()='Compounded Product']/ancestor::lightning-input//input");
    SelenideElement products_OTCProductBefore_xpath = $x("//span[text()='OTC Product']/ancestor::lightning-input//input");
    SelenideElement products_DrugAuthCountryBefore_xpath = $x("//label[text()='Drug Authorization Country']/parent::*/lightning-formatted-text");
    SelenideElement products_EditBtn_xpath = $x("(//button[@title='Edit'])[2]");


    @Override
    public IProductInformationFullViewEdit VerifyProductFields() {

        JavaScriptFunction.waitForPageLoad();
        products_GenericNameTxtBoxBefore_xpath.should(Condition.exist);
        products_ProductIndicatorBefore_xpath.should(Condition.exist);
        products_ProductNameBefore_xpath.should(Condition.exist);
        products_CountrywhereDrugwasobtainedBefore_xpath.should(Condition.exist);
        products_ConcentrationBefore_xpath.should(Condition.exist);
        products_FormulationBefore_xpath.should(Condition.exist);
        products_CompoundedProductBefore_xpath.should(Condition.exist);
        products_OTCProductBefore_xpath.should(Condition.exist);
        products_DrugAuthCountryBefore_xpath.should(Condition.exist);
        return UnifiedPageFactory.getProductEditFullViewPage();
    }

    @Override
    public IProductInformationFullViewEdit VerifyEncodeGreenIconSuccess() {

        JavaScriptFunction.waitForPageLoad();
        products_EncodeGreenIcon_xpath.should(Condition.exist);
        return UnifiedPageFactory.getProductEditFullViewPage();
    }

    @Override
    public IProductInformationFullViewEdit ClickOnEditButton() {
        JavaScriptFunction.waitForPageLoad();
        products_EditBtn_xpath.click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getProductEditFullViewPage();
    }

    @Override
    public IProductInformationFullViewEdit VerifyCpdIconGreenColor() {
        JavaScriptFunction.waitForPageLoad();

        return UnifiedPageFactory.getProductEditFullViewPage();
    }

    @Override
    public IProductInformationFullViewEdit VerifyProductFieldValues(String fieldName, String expectedValue) {
        SelenideElement eleme = $x("//section[contains(@class,'tabContent active')]/div[contains(@class,'active')]//*[text()='" + fieldName + "']/parent::*//lightning-formatted-text");
        if (fieldName.equalsIgnoreCase("concentration")) {
            eleme = $x("//section[contains(@class,'tabContent active')]/div[contains(@class,'active')]//*[text()='" + fieldName + "']/parent::*//lightning-formatted-number");
        }
        JavaScriptFunction.waitForPageLoad();
        String valueFetched = eleme.shouldBe(visible, Duration.ofSeconds(10)).getText();
        if (expectedValue == null) {
            expectedValue = "";
        }
        ExtentTest extentTest = ExtentTestManager.getTest().createNode("Verifying Encoding of " + fieldName + " in ProductFullViewPage");
        if (expectedValue.equalsIgnoreCase(valueFetched)) {
            extentTest.log(Status.PASS, "Matched values of field :" + fieldName + " ==>Expected : " + expectedValue + " & Actual : " + valueFetched);
        } else {
            extentTest.log(Status.FAIL, "MisMatched values of field :" + fieldName + " ==>Expected : " + expectedValue + " but Actual : " + valueFetched);
        }

        return UnifiedPageFactory.getProductEditFullViewPage();

    }
}
