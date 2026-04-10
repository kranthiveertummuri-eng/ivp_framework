package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.picklists.*;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import org.testng.Assert;
import utils.LocalizationUtils;
import utils.TimeUtils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;
import static data.enums.caseintake.Button.CANCEL;
import static data.enums.caseintake.Button.SAVE;
import static org.assertj.core.api.Assertions.assertThat;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.SeleniumUtils.getButtonByName;
import static utils.SeleniumUtils.verifyElementDisplayed;

public class InitialFollowUpOverlay implements IInitialFollowUpOverlay {

    private static final String emptyFieldError = "Complete this field.";
    private final SelenideElement parent = $$("h1").find(Condition.or("parent", Condition.exactText("New Case Version"), Condition.exactText("Edit Case Version"))).closest(".modal-container");
    private final SelenideElement cancelButton = parent.$$("button").find(attribute("title",CANCEL.getName())),
            changeSummary = $x("//label[text()='Case Version Change Summary']").parent().$x(".//textarea"),
            manufacturerReceiptDate = $x("//input[@class='slds-input' and (contains(@name,'Manufacturer_Receipt_Date_v1__c') or contains(@name,'MRDDate'))]"),
            localReceiptDate = $x("//input[@class='slds-input' and (contains(@name,'Local_Receipt_Date_v1__c') or contains(@name,'LRDDate'))]"),
            caseCategory = $x("//select[contains(@name,'Case_Category')]"),
            caseType = $x("//button[contains(@aria-label, '" + UIStrings.CASE_TYPE + "')]"),
            countryOfIncidence = $x("//select[contains(@name,'Country_Of_Incidence_')]"),
            centralReceiptDate = $x("//input[@class='slds-input' and (contains(@name,'Central_Receipt_Date') or contains(@name,'CRDDate'))]"),
            mrdFutureErrorMessage = $$("li").findBy(exactText("The Manufacturer receipt date cannot be a future date.")),
            mrdEventErrorMessage = $$("li").findBy(exactText("The MRD cannot be lesser than the earliest event onset date.")),
            mrdPatientErrorMessage = $$("li").findBy(exactText("The MRD cannot be lesser than the patient's DOB.")),
            emptyLocalErrorMessage = $$("span").findBy(exactText("The Local Receipt Date is mandatory.")),
            emptyCentralErrorMessage = $$("span").findBy(exactText("The Central Receipt Date is mandatory.")),
            lessCentralErrorMessage = $$("li").findBy(exactText("The Central receipt date should not be less than Local Receipt Date.")),
            futureCentralErrorMessage = $$("li").findBy(exactText("Central Receipt Date > date cannot be a future date.")),
            caseValidityDropdown = $x("//button[contains(@aria-label, 'Case Validity')]"),
            medicallyConfirmedDropdown = $x("//button[contains(@aria-label, 'Medically confirmed')]"),
            caseCausalityDropdown = $x("//button[contains(@aria-label, 'Case Causality')]"),
            caseListednessDropdown = $x("//button[contains(@aria-label, 'Case Listedness')]"),
            overrideCaseSeriousnessCheckbox = $x("//input[contains(@name, 'Override_Case_Seriousness__c')]"),
            caseSeriousCheckbox = $x("//input[contains(@name, 'Case_Seriousness__c')]"),
            medicallySignificantCheckbox = $x("//input[contains(@name, 'Medically_Significant__c')]"),
            requiringInterventionCheckbox = $x("//input[contains(@name, 'Intervention_Required__c')]"),
            hospitalizationCheckbox = $x("//input[contains(@name, 'Hospitalization__c')]"),
            lifeThreateningCheckbox = $x("//input[contains(@name, 'Life_Threatening__c')]"),
            disablingCheckbox = $x("//input[contains(@name, 'Disabling__c')]"),
            otherSeriousCheckbox = $x("//input[contains(@name, 'Other_Serious__c')]"),
            congenitalAnomalyCheckbox = $x("//input[contains(@name, 'Congenital_Anomaly__c')]"),
            resultInDeathCheckbox = $x("//input[contains(@name, 'Death__c')]"),
            moveSelection = $x("//button[contains(@title, '"+ UIStrings.MOVE_TO_CHOSEN+"')]"),
            caseClassificationAvailable = $x("//div[text()='"+UIStrings.CASE_CLASSIFICATION+"']//following-sibling::div//span[text()='"+UIStrings.AVAILABLE+"']"),
            caseClassificationChosen = $x("(//div[text()='"+UIStrings.CASE_CLASSIFICATION+"']//following-sibling::div//span[text()='"+UIStrings.CHOSEN+"']//following-sibling::div//span)[last()]");
    public SelenideElement fieldByLabel(String label) {
        return $x(String.format("//label[text()='%s']//following-sibling::div/input", label));
    }

    @Override
    public IInitialFollowUpOverlay fillManufacturerReceiptDate(String initialFollowUpModel) {
        manufacturerReceiptDate.clear();
        manufacturerReceiptDate.sendKeys(initialFollowUpModel);
        manufacturerReceiptDate.pressTab();
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay fillLocalReceiptDate(String initialFollowUpModel) {
        localReceiptDate.clear();
        localReceiptDate.sendKeys(initialFollowUpModel);
        localReceiptDate.pressTab();
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay fillCaseCategory(CaseCategorySnowflake caseCategoryValue) {
        caseCategory.selectOption(LocalizationUtils.translate(caseCategoryValue.getLabelLocalized()));
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay fillCountryOfIncidence(CountrySnowflake country) {
        countryOfIncidence.selectOption(LocalizationUtils.translate(country.getLabelLocalized()));
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay selectCaseValidity(String caseValidity) {
        caseValidityDropdown.shouldBe(enabled).click(ClickOptions.usingJavaScript());
        $x(String.format("//span[@title = '%s']", caseValidity)).click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay selectCaseClassification(CaseClassificationValues caseClassificationValue) {
        SelenideElement fieldToSelect = caseClassificationAvailable.$x(".//following-sibling::div//span[text()='"+ caseClassificationValue.getName() +"']");
        fieldToSelect.shouldBe(visible).click(ClickOptions.usingJavaScript());
        moveSelection.shouldBe(visible).execute(jsClick());
        caseClassificationChosen.shouldHave(exactText(caseClassificationValue.getName()));
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay selectCaseType(CaseTypeSnowflake caseTypeValue) {
        caseCategory.shouldNot(visible);
        caseType.shouldBe(enabled).click(ClickOptions.usingJavaScript());
        $x(String.format("//span[@title = '%s']", caseTypeValue.getLabelLocalized())).click();
        caseCategory.shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay selectMedicallyConfirmed(MedicallyConfirmedSnowflake medicallyConfirmedValue) {
        medicallyConfirmedDropdown.shouldBe(enabled).click(ClickOptions.usingJavaScript());
        $x(String.format("//span[@title = '%s']", medicallyConfirmedValue.getLabelLocalized())).click();
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay selectCaseCausality(CaseCausalitySnowflake caseCausalityValue) {
        caseCausalityDropdown.shouldBe(enabled).click(ClickOptions.usingJavaScript());
        $x(String.format("//span[@title = '%s']", caseCausalityValue.getLabelLocalized())).execute(jsClick());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay selectCaseListedness(CaseListednessSnowflake listednessValue) {
        caseListednessDropdown.shouldBe(enabled).click(ClickOptions.usingJavaScript());
        $x(String.format("//span[@title = '%s']", listednessValue.getLabelLocalized())).click();
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay clickOverrideCaseSeriousnessCheckbox() {
        overrideCaseSeriousnessCheckbox.click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay clickCaseSeriousCheckbox() {
        caseSeriousCheckbox.click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay clickMedicallyCheckbox() {
        medicallySignificantCheckbox.click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay clickRequiringInterventionCheckbox() {
        requiringInterventionCheckbox.click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay clickHospitalizationCheckbox() {
        hospitalizationCheckbox.click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay clickLifeThreateningCheckbox() {
        lifeThreateningCheckbox.click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay clickResultInDeathCheckbox() {
        resultInDeathCheckbox.click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay clickDisablingCheckbox() {
        disablingCheckbox.click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay clickCongenitalAnomaly() {
        congenitalAnomalyCheckbox.click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay clickOtherSeriousCheckbox() {
        otherSeriousCheckbox.click(ClickOptions.usingJavaScript());
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
    @Override
    public IInitialFollowUpOverlay fillCentralReceiptDate(String initialFollowUpModel) {
        centralReceiptDate.clear();
        centralReceiptDate.sendKeys(initialFollowUpModel);
        centralReceiptDate.pressTab();
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay fillChangeSummary(String initialFollowUpModel) {
        changeSummary.sendKeys(initialFollowUpModel);
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay verifyMRDisEqualTo(InitialFollowUpComponentModel initialFollowUpModel) {
        try{
            DateFormat userDateFormat = new SimpleDateFormat("MMM d, yyyy");
            DateFormat dateFormatNeeded = new SimpleDateFormat("dd-MMM-yyyy");
            Date date = userDateFormat.parse(initialFollowUpModel.getManufacturerReceiptDate());
            String formattedDate = dateFormatNeeded.format(date);
            //String formattedDate=new SimpleDateFormat("dd-MMM-yyyy").format(initialFollowUpModel.getManufacturerReceiptDate());
            assertThat(manufacturerReceiptDate.getValue()).isEqualToIgnoringCase(formattedDate);
        } catch (ParseException exp) {
            Assert.assertTrue(manufacturerReceiptDate.getValue().contains(initialFollowUpModel.getLocalReceiptDate()));
        }
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay verifyLRDisEqualTo(InitialFollowUpComponentModel initialFollowUpModel) {
        try{
            DateFormat userDateFormat = new SimpleDateFormat("MMM d, yyyy");
            DateFormat dateFormatNeeded = new SimpleDateFormat("dd-MMM-yyyy");
            Date date = userDateFormat.parse(initialFollowUpModel.getLocalReceiptDate());
            String formattedDate = dateFormatNeeded.format(date);
            //String formattedDate=new SimpleDateFormat("dd-MMM-yyyy").format(initialFollowUpModel.getLocalReceiptDate());
            assertThat(localReceiptDate.getValue()).contains(formattedDate.toUpperCase());
        } catch (ParseException exp) {
            Assert.assertTrue(localReceiptDate.getValue().contains(initialFollowUpModel.getLocalReceiptDate()));
        }
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay verifyCRDisEqualTo(InitialFollowUpComponentModel initialFollowUpModel) { waitForHTML();
        try{
            DateFormat userDateFormat = new SimpleDateFormat("MMM d, yyyy");
            DateFormat dateFormatNeeded = new SimpleDateFormat("dd-MMM-yyyy");
            Date date = userDateFormat.parse(initialFollowUpModel.getCentralReceiptDate());
            String formattedDate = dateFormatNeeded.format(date);
            // String formattedDate=new SimpleDateFormat("dd-MMM-yyyy").format(initialFollowUpModel.getLocalReceiptDate());
            assertThat(centralReceiptDate.getValue()).contains(formattedDate.toUpperCase());
        } catch (ParseException exp) {
            Assert.assertTrue(centralReceiptDate.getValue().contains(initialFollowUpModel.getCentralReceiptDate()));
        }
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay verifyMRDFutureErrorDisplayed() {
        clickSave();
        mrdFutureErrorMessage.shouldBe(visible);
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay verifyMRDEventErrorDisplayed() {
        clickSave();
        verifyElementDisplayed(mrdEventErrorMessage, true);
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay verifyMRDPatientErrorDisplayed() {
        clickSave();
        verifyElementDisplayed(mrdPatientErrorMessage, true);
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay verifyEmptyLocalANDCentralErrorDisplayed() {
        clickSave();
        verifyElementDisplayed(emptyLocalErrorMessage, true);
        verifyElementDisplayed(emptyCentralErrorMessage, true);
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay verifyLessCentralErrorDisplayed() {
        clickSave();
        verifyElementDisplayed(lessCentralErrorMessage, true);
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IInitialFollowUpOverlay verifyFutureCentralErrorDisplayed() {
        clickSave();
        verifyElementDisplayed(futureCentralErrorMessage, true);
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public IIntakeItemRecordPage save() {
        clickSave();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage cancel() {
        cancelButton.shouldBe(enabled).execute(jsClick());
        waitForHTML();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IInitialFollowUpOverlay verifyWarningMessage(String field, String errorMessage, boolean isDisplayed) {
        String errorLocator = String.format(".//*[text() = '%s']/ancestor::div[contains(@class, 'warnings')]//li[text() = \"%s\"]", field, errorMessage);
        if (isDisplayed) {
            parent.$x(errorLocator).shouldBe(cssValue("color", "rgba(255, 181, 52, 1)"));
        } else {
            parent.$x(errorLocator).shouldBe(not(visible));
        }
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }

    @Override
    public void verifyFieldShouldNotBeEmptyAlertMessage(String fieldLabel) {
        SelenideElement element = fieldByLabel(fieldLabel);
        element.scrollIntoView(true).click();
        element.pressTab();
        element.shouldHave(attribute("aria-errormessage"));
        element.$x(".//ancestor::lightning-input").$x(".//div[@role='alert']")
                .shouldHave(text(emptyFieldError));
    }

    private void clickSave() {
        getButtonByName(parent, SAVE).shouldBe(enabled).execute(jsClick());
        waitForHTML();
    }
    @Override
    public IInitialFollowUpOverlay verifyCheckBoxDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(medicallySignificantCheckbox, isDisplayed);
        verifyElementDisplayed(requiringInterventionCheckbox, isDisplayed);
        verifyElementDisplayed(hospitalizationCheckbox, isDisplayed);
        verifyElementDisplayed(lifeThreateningCheckbox, isDisplayed);
        verifyElementDisplayed(resultInDeathCheckbox, isDisplayed);
        verifyElementDisplayed(disablingCheckbox, isDisplayed);
        verifyElementDisplayed(congenitalAnomalyCheckbox, isDisplayed);
        verifyElementDisplayed(otherSeriousCheckbox, isDisplayed);
        return CaseIntakePageFactory.getInitialFollowUpOverlay();
    }
}