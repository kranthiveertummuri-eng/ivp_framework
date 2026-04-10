package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import domain.web.page_objects_unified.overlays.IEPALicensesOverlay;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static utils.JavaScriptFunction.jsClick;
import static utils.SeleniumUtils.INLINE_CENTER;

public class EventProductAssessmentFullView implements IEventProductAssessmentFullView {

    private final SelenideElement parent = $x(".//section[contains(@class,'tabContent active')]"),
    // firstDoseToOnset = parent.$x(".//input[@name='DIVPBASE__First_Dose_To_Onset__c']"),
    // firstDoseToOnsetUnit = parent.$x(".//input[@name='DIVPBASE__First_Dose_To_Onset_Unit__c']"),
    // lastdoseToOnset = parent.$x(".//input[@name='DIVPBASE__Last_Dose_To_Onset__c']"),
    // lastdoseToOnsetUnit = parent.$x(".//input[@name='DIVPBASE__Last_Dose_To_Onset_Unit__c']"),
    dechallenge = parent.$x(".//input[@name='" + SystemProperties.NAMESPACE_CORE + "__Dechallenge__c']"),
            rechallenge = parent.$x(".//input[@name='" + SystemProperties.NAMESPACE_CORE + "__Rechallenge__c']"),
            companyCausalitySource = parent.$x(".//input[@name='" + SystemProperties.NAMESPACE_CORE + "__Company_Causality_Source__c']"),
            reporterCausalitySource = parent.$x(".//input[@name='" + SystemProperties.NAMESPACE_CORE + "__Reporter_Causality_Source__c']"),
            companyCausality = parent.$x(".//input[@name='" + SystemProperties.NAMESPACE_CORE + "__Company_Causality__c']"),
            reporterCausality = parent.$x(".//input[@name='" + SystemProperties.NAMESPACE_CORE + "__Reporter_Causality__c']"),
            companyCausalityMethod = parent.$x(".//input[@name='" + SystemProperties.NAMESPACE_CORE + "__Company_Causality_Method__c']"),
            unsaveddataMessage = parent.$x(".//div[@class='modal-body scrollable slds-modal__content slds-p-around--medium']//p[contains(text(),'You have some unsaved changes. If you continue, you will loose your changes. Do you want to continue')]"),
            unsaveddataMessageCancel = parent.$x("//p[contains(text(),'You have some unsaved changes')]/../../div//button[@name='cancel']"),
            unsaveddataMessageContinue = parent.$x("//p[contains(text(),'You have some unsaved changes')]/../../div//button[@name='ok']"),
            noAssessmentMessage = parent.$x(".//div[text()='No Event-Product assessments found.']"),
            editButton = $x("//div[contains(@class,'windowViewMode-maximized active')]//button[@title='Edit']");
    SelenideElement productInformation = $x("//span[text()='Assessment Overview']//preceding::span[text()='Product Information']");
    ElementsCollection listednessAssessmentSections = $$x("//div[contains(@class, 'IVPBASEProductEventListedness')]//li[.//h3]");

    SelenideElement causalityAssessmentSection = $x("//div[contains(@class, 'IVPBASECSREventProductAssessmentDetail')] //h3 //span[text()='Causality Assessment']");


    @Override
    public IEventProductAssessmentFullView verifyCausalityAssessmentSection() {

        Assert.assertTrue(causalityAssessmentSection.shouldBe(visible, Duration.ofSeconds(25)).exists());

        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyFirstDoseToOnsetDetails(String value, String unit) {
        // firstDoseToOnset.shouldBe(visible,Duration.ofSeconds(5)).getText().equals(value);
        //firstDoseToOnsetUnit.shouldBe(visible,Duration.ofSeconds(5)).getText().equals(unit);
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "First Dose to Start of Event", value, unit);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyLastDoseToOnsetDetails(String value, String unit) {
        // lastdoseToOnset.shouldBe(visible,Duration.ofSeconds(5)).getText().equals(value);
        // lastdoseToOnsetUnit.shouldBe(visible,Duration.ofSeconds(5)).getText().equals(unit);
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Last Dose to Start of Event", value, unit);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyDechallenge(String dechallenge) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Dechallenge", dechallenge);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyrechallenge(String rechallenge) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Rechallenge", rechallenge);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyreporterCausalitySource(String ReporterCausalitySource) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Reporter Causality Source", ReporterCausalitySource);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyreporterCausalityMethod(String ReporterCausalityMethod) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Reporter Causality Method", ReporterCausalityMethod);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyreporterCausality(String ReporterCausality) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Reporter Causality", ReporterCausality);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifycompanyCausality(String CompanyCausality) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Company Causality", CompanyCausality);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifycompanyCausalityMethod(String CompanyCausalityMethod) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Company Causality Method", CompanyCausalityMethod);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifycompanyCausalitySource(String CompanyCausalitySource) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Company Causality Source", CompanyCausalitySource);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyPartnerCausalitySource(String PartnerCausalitySource) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Partner Causality Source", PartnerCausalitySource);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyPartnerCausality(String PartnerCausality) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Partner Causality", PartnerCausality);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyPartnerCausalityMethod(String PartnerCausalityMethod) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Partner Causality Method", PartnerCausalityMethod);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyDechallengecomboSize(int value) {
        dechallenge.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
        dechallenge.parent().parent().$$x(".//div/lightning-base-combobox-item").shouldHave(size(value));
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyrechallengecomboSize(int value) {
        rechallenge.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
        rechallenge.parent().parent().$$x(".//div/lightning-base-combobox-item").shouldHave(size(value));
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifycompanyCausalitySourcecomboSize(int value) {
        companyCausalitySource.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
        companyCausalitySource.parent().parent().parent().$$x(".//following::div//li").shouldHave(size(value));
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyreporterCausalitySourcecomboSize(int value) {
        reporterCausalitySource.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
        reporterCausalitySource.parent().parent().parent().parent().$$x(".//div//li").shouldHave(size(value));
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifycompanyCausalitycomboSize(int value) {
        companyCausality.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
        //  companyCausalityList = companyCausality.parent().parent().parent().parent().find(By.xpath(".//div//li")),
        companyCausality.parent().parent().parent().parent().$$x(".//div//li").shouldHave(size(value));
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyreporterCausalitycomboSize(int value) {
        reporterCausality.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
        // reporterCausalityList = reporterCausality.parent().parent().parent().parent().find(By.xpath(".//div//li")),
        reporterCausality.parent().parent().parent().parent().$$x(".//div//li").shouldHave(size(value));
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifycompanyCausalityMethodcomboSize(int value) {
        companyCausalityMethod.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).click(ClickOptions.usingJavaScript());
        //companyCausalityMethodList = companyCausalityMethod.parent().parent().parent().parent().$x(".//following::div//li"),
        companyCausalityMethod.parent().parent().parent().parent().$$x(".//following::div//li").shouldHave(size(value));
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyUnsavedDataMessage(String message, String buttonName) {
        unsaveddataMessage.shouldBe(enabled, Duration.ofSeconds(3)).shouldBe(visible, Duration.ofSeconds(5)).getText().equals(message);
        if (buttonName.equals("cancel"))
            unsaveddataMessageCancel.shouldBe(visible, Duration.ofSeconds(5)).click(ClickOptions.usingJavaScript());
        else if (buttonName.equals("ok"))
            unsaveddataMessageContinue.shouldBe(visible, Duration.ofSeconds(5)).click(ClickOptions.usingJavaScript());

        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifynoAssessmentRecordMessage(String text) {
        noAssessmentMessage.shouldBe(visible).getText().equals(text);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView clickOnEditButoon() {
        editButton.shouldBe(exist, Duration.ofSeconds(20)).execute(jsClick());
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyProductInformation(String field, String expValue) {
        productInformation.shouldBe(visible, TimeUtils.TIMEOUT_XXL).shouldBe(enabled, TimeUtils.TIMEOUT_XL);
        SelenideElement fieldValue = $x("//*[text()='" + field + "']/ancestor::table//lightning-primitive-cell-factory[@data-label='" + field + "']//lightning-base-formatted-text");
        fieldValue.shouldBe(enabled, TimeUtils.TIMEOUT_XXL);
        System.out.println(field + "Label:: Expected:" + expValue + " -- Actual:" + fieldValue.getText());
        Assert.assertEquals(fieldValue.getText(), expValue);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyThatListednessAssessmentIsNotEmpty() {
        TimeUtils.tryWaitUntil(() -> listednessAssessmentSections.size() > 0);
        Assert.assertTrue(listednessAssessmentSections.size() > 0, "Listedness Assessment is empty");
        listednessAssessmentSections.get(0).scrollIntoView(INLINE_CENTER);
        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyListednessValueForDataSheet(String datasheet, String expValue) {

        String actualValue = $x("//*[text()='" + datasheet + "']/ancestor::tr/th[3] //span").shouldBe(visible, Duration.ofSeconds(20))
                .scrollIntoView(INLINE_CENTER).getText();
        System.out.println(actualValue);
        Assert.assertEquals(expValue, actualValue);

        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }
    @Override
    public IEventProductAssessmentFullView clickOnRadioButton(String eventPT) {

      $x("//*[text()='"+eventPT+"']/ancestor::tr //input[@type='radio']")
              .shouldBe(visible, Duration.ofSeconds(20))
                .scrollIntoView(INLINE_CENTER)
              .execute(jsClick());

        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }

    @Override
    public IEventProductAssessmentFullView verifyDataSheetRowValues(String datasheet, String expValue) {

         $x("//lightning-formatted-text[text()='"+datasheet+"']/ancestor::tr //*[text()='"+expValue+"']")
                .shouldBe(visible, Duration.ofSeconds(20))
                .scrollIntoView(INLINE_CENTER);

        return UnifiedPageFactory.getEventProductAssessmentFullView();
    }


    @Override
    public IEPALicensesOverlay verifyModelWindowIsOpenUpOnLicenseButtonClick(String dataSheet) {

        SelenideElement licenseButton = $x("(//lightning-formatted-text[text()='" + dataSheet + "'])/ancestor::tr/th //button[@title='Licenses']")
                .shouldBe(visible, Duration.ofSeconds(35));
        Selenide.executeJavaScript("arguments[0].focus();", licenseButton);
        licenseButton.sendKeys(Keys.ENTER);
        $x("//*[contains(@class,'modal')] //*[text()='Licenses - " + dataSheet + "']")
                .shouldBe(visible, Duration.ofSeconds(25));
        return UnifiedPageFactory.getEPALicensesOverlay();
    }

}
