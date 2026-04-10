package domain.web.pageobjects.overlays.caseintake.recordinformation;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.sobjectfields.ProductFields;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemPage;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class EventProductAssessmentFullView implements IEventProductAssessmentFullView {

    private final SelenideElement parent = $x("//*[@role='tabpanel'][@aria-expanded='true']//section[contains(@class, 'tabContent active')]");
    private final SelenideElement closeSection = Selenide.$$x(".//li//button[@type='button' and starts-with(@title,'Close ')]").filter(visible).last();

    @Override
    public IEventProductAssessmentFullView verifyProductInformationFormulation(String expectedFormulation) {
        Assert.assertEquals(getProductInformationFromTheTable(ProductFields.FORMULATION.getLabel()), expectedFormulation);
        return CaseIntakePageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyProductInformationConcentration(String expectedConcentration) {
        Assert.assertEquals(getProductInformationFromTheTable(ProductFields.CONCENTRATION.getLabel()), expectedConcentration);
        return CaseIntakePageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyProductInformationConcentrationUnit(String expectedConcentrationUnit) {
        Assert.assertEquals(getProductInformationFromTheTable(ProductFields.CONCENTRATION_UNIT_ID.getLabel()), expectedConcentrationUnit);
        return CaseIntakePageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyProductInformationLicenseNumber(String expectedLicenseNumber) {
        Assert.assertEquals(getProductInformationFromTheTable(ProductFields.LICENSE_NUMBER.getLabel()), expectedLicenseNumber);
        return CaseIntakePageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyProductInformationLicenseCodeType(String expectedLicenseCodeType) {
        Assert.assertEquals(getProductInformationFromTheTable(ProductFields.LICENSE_NUMBER_TYPE.getLabel()), expectedLicenseCodeType);
        return CaseIntakePageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyProductInformationLicenseCountry(String expectedLicenseCountry) {
        Assert.assertEquals(getProductInformationFromTheTable(UIStrings.LICENSE_COUNTRY), expectedLicenseCountry);
        return CaseIntakePageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IIntakeItemPage closeRecordTab() {
        closeSection.shouldHave(visible).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    private String getProductInformationFromTheTable(String columnLabel) {
        return parent.$x(".//div[./h3//text()='" + UIStrings.PRODUCT_INFORMATION + "']//lightning-primitive-cell-factory[@data-label='" + columnLabel + "']//lightning-base-formatted-text").shouldBe(Condition.exist, TimeUtils.TIMEOUT_XL).getText();
    }

}
