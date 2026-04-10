package domain.web.pageobjects.pages.caseprocessing;

import com.codeborne.selenide.SelenideElement;
import data.sobjectfields.ProductFields;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getCaseProcessingComponents;
import static utils.JavaScriptFunction.*;

public class CPProductFullView implements ICPProductFullView {
    private final SelenideElement parent = $x(".//section[@class='tabContent active oneConsoleTab']");
    private final SelenideElement additionalInformation_label = $x("(//span[text()='Additional Information']//parent::*//button)[1]/lightning-primitive-icon");
    private final SelenideElement additionalInformationlabel = parent.$x(".//span[text()='Additional Information']");
    private final SelenideElement substanceName = $x("//button[contains(text(),'IVP Ingredient 1')]");
    private final SelenideElement additionalInfBtn = $x("//*[contains(@id,\"AdditionalInformation_section_open\")]/button");
    private final SelenideElement typeOfDeviceField = $x("//input[contains(@name,'Device_Type__c') and contains(@id,'input-')]");
    FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(ProductFields.PRODUCT_SOBJECT_NAME);

    @Override
    public ICPProductFullView clickOnEditButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnEditButtonFullView();
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView clickAdditionalInfoSection() {
        additionalInfBtn.shouldBe(visible).execute(jsClick());
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView clickSubstanceName() {
        substanceName.shouldBe(visible).execute(jsClick());
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyProductIndication(String indicateValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Indicator", indicateValue);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyFirstDoseDate(String firstDose) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "First Dose", firstDose);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyLastDoseDate(String lastDose) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Last Dose", lastDose);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyStrength(String strength) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Strength", strength);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifySubstanceInformationUnit(String substanceInfoUnit) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Unit", substanceInfoUnit);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifySubstanceInformation(String substanceInfo) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Substance Name", substanceInfo);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyProductIdentifier(String identifierValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Identifier", identifierValue);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyProductType(String typeValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Type", typeValue);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyProductNameAsReported(String prodNameRepoValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Name As Reported", prodNameRepoValue);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyProductName(String prodNameValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Product Name", prodNameValue);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyGenericName(String genericNameValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Generic Name", genericNameValue);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyCountryWhereDrugobtained(String countryDrug) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Country where Drug was obtained", countryDrug);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyDrugAuthorization(String drugAuthorization) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Drug Authorization Country", drugAuthorization);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyConcentration(String concentration) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Concentration", concentration);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyConcentrationUnit(String concentrationUnit) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Unit", concentrationUnit, 0);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyFormulationNF(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Formulation NF", nfValue);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyFormulation(String formulation) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Formulation", formulation);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyActionTaken(String actionTaken) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Action Taken", actionTaken);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    // Additional Information
    @Override
    public ICPProductFullView verifyManufacturer(String manufacturer) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Manufacturer", manufacturer);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyLicenseCountryRegion(String licenseCountry) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "License Country / Region", licenseCountry);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyMarketAuthorizationHolder(String holder) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate("Market Authorization Holder"), holder);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyLicenseType(String licenseType) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "License Type", licenseType);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyLicenseNumber(String licenseNumber) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "License Number", licenseNumber);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    // Product Administration
    @Override
    public ICPProductFullView verifyFirstDoseNF(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "First Dose NF", nfValue);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyFirstDose(String date) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "First Dose", date);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyLastDoseNF(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Last Dose NF", nfValue);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyLastDose(String date) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Last Dose", date);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyCumulativeDosage(String dosage) {
        SelenideElement cumulativeDosageField = $x("//span[text()='Cumulative Dosage']/..//lightning-formatted-number").shouldBe(visible, Duration.ofSeconds(20));
        String fieldValue = cumulativeDosageField.getText();
        Assert.assertEquals(dosage, fieldValue);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyCumulativeDosageUnit(String dosageUnit) {
        $x(".//label[text()='Cumulative Dosage [Unit]']/..//lightning-formatted-text").shouldHave(exactText(dosageUnit), Duration.ofSeconds(20));
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyCompoundedProduct_CB(String flag) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "Compounded Product", flag);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyOTCProduct_CB(String flag) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "OTC Product", flag);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyGenericProduct_CB(String flag) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "Generic Product", flag);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyBiosimilarProduct_CB(String flag) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "Biosimilar Product", flag);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyCumulativeDosageToFirstEvent(String Dosage, String Unit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Cumulative Dose to first Event", Dosage, Unit);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyCumulativeDosageToFirstEvent(String dosage) {
        parent.$x(".//span[text()='Cumulative Dose To First Event']/..//lightning-formatted-number").shouldHave(exactText(dosage));
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyGestationPeriodAtExposure(String value) {
        parent.$x(".//span[text()='Gestation Period At Exposure']/..//lightning-formatted-number").shouldHave(exactText(value));
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyTimeBetweenFirstDose(String Time, String Unit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Time between First Dose / Primary Event", Time, Unit);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyTimeBetweenLastDose(String Time, String Unit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Time between Last Dose / Primary Event", Time, Unit);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyTypeOfDevice(String typeOfDevice) {
        $x("//label[text()='Type of Device']/..//lightning-formatted-text").shouldBe(visible, Duration.ofSeconds(30)).shouldHave(text(typeOfDevice));
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView expandAdditionalInformationSection() {
        JavaScriptFunction.scrollIntoView(additionalInformation_label);
        additionalInformation_label.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyBrandName(String brandName) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Brand Name", brandName);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    public ICPProductFullView verifyUniqueIdentifier(String uniqueIdentifier) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Unique Identifier (UDI) #", uniqueIdentifier);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyModelNumber(String modelnumber) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Type of Device", modelnumber);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyCatalogNumber(String catalognum) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Type of Device", catalognum);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    public ICPProductFullView verifyVaccineType(String vaccineType) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Vaccine Type", vaccineType);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyFieldTextBySectionNameAndFieldName(String sectionName, String fieldName, String expectedText) {
        SelenideElement field = $x("//span[text()='" + sectionName + "']/ancestor::span//lightning-primitive-cell-factory[@data-label='" + fieldName + "']//div/*");
        JavaScriptFunction.scrollIntoView(field);
        field.shouldBe(visible, Duration.ofSeconds(30)).shouldHave(exactText(expectedText));
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView verifyThatSectionContainsRecordWithValueInField(String sectionName, String fieldName, String expectedText) {
        SelenideElement field = $x("//span[text()='" + sectionName + "']/ancestor::span//lightning-primitive-cell-factory[@data-label='" + fieldName + "']//div//*[text()='" + expectedText + "']");
        JavaScriptFunction.scrollIntoView(field);
        field.shouldBe(visible, Duration.ofSeconds(40));
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView clickOnEditButton() {
        SelenideElement editButton = $x("//p[contains(@id,'Product__c')]//button[@title='Edit']");
        editButton.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).execute(jsClick());
        waitForPageLoadNew();
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView setTypeOfDevice(String typeOfDevice) {
        typeOfDeviceField.setValue(typeOfDevice);
        waitForPageLoadNew();
        $x("//span[text()='" + typeOfDevice + "']").click();
        waitForPageLoadNew();
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    public ICPProductFullView clickOnSaveButtonAfterEditing() {
        SelenideElement fieldEditedTab = $x("//span[@title=\"New Activity\"]");
        fieldEditedTab.shouldBe(visible, Duration.ofSeconds(30));
        SelenideElement saveButton = $x("//p[contains(@id,'Product__c')]//button[@title='Save']");
        saveButton.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30)).scrollIntoView(true).execute(jsClick());
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView clearProductFieldValue(String fieldName) {
        SelenideElement fieldValue = $x("//label[text()='" + fieldName + "']/..//input");
        fieldValue.shouldBe(visible, Duration.ofSeconds(30)).clear();
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView clickOnCheckboxWithName(String checkboxName) {
        SelenideElement OTCProductCheckbox = $x("//span[text()='OTC Product']");
        OTCProductCheckbox.shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    public ICPProductFullView setModelNumber(String modelNumber){
        fullViewEditComponent.setValueToInputField(ProductFields.MODEL_NUMBER.getLabel(), modelNumber );
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    public ICPProductFullView setManufacturerName(String manufacturerName) {
        fullViewEditComponent.setValueToInputField(ProductFields.MANUFACTURER_NAME.getLabel(), manufacturerName);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    public ICPProductFullView setConcentration(String concentration){
        fullViewEditComponent.setValueToInputField(ProductFields.CONCENTRATION.getLabel(), concentration);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    public ICPProductFullView setFormulation(String formulation){
        fullViewEditComponent.fillAndSelectInputField(ProductFields.FORMULATION.getLabel(), formulation);
        return CaseProcessingPageFactory.getCPProductFullView();
    }
}
