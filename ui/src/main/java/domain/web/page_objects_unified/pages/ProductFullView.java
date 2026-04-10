package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.*;
import data.SystemProperties;
import data.dto.AdditionalProductCategoriesGridDto;
import data.dto.LicenseForAdditionalProductCategoriesGridDto;
import data.enums.caseintake.Button;
import data.picklists.ActivityIndicator;
import data.picklists.LicenseProductTypeSnowflake;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import org.apache.commons.lang3.StringUtils;
import data.sobjectfields.IntakeFields;
import data.sobjectfields.ProductFields;
import db.models.RefProductHierarchyModel;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TimeUtils;
import data.constans.UIStrings;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$x;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;
import static utils.JavaScriptFunction.jsClick;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.LocalizationUtils.translate;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.TimeUtils.waitABit;

public class ProductFullView implements IProductFullView {
    private final SelenideElement parent = GlobalHeader.ACTIVE_WINDOW_PARENT;
    private final SelenideElement additionalInformation_label = $x("(//span[text()='Additional Information']//parent::*//button)[1]/lightning-primitive-icon");
    private final SelenideElement additionalInformationlabel = parent.$x(".//span[text()='Additional Information']");
    private final SelenideElement substanceName = $x("//button[contains(text(),'IVP Ingredient 1')]");
    private final SelenideElement additionalInfBtn = parent.$x("(//div[contains(@id,'AdditionalInformation_section_open')]/button)[last()]");
    private final SelenideElement cpdBrowserIcon = $x("//button[@title='Company Product Browser']//lightning-primitive-icon");
    private final SelenideElement identifier = $x("//input[@name='" + SystemProperties.NAMESPACE_CORE + "__Product_Identifier__c']");
    private final SelenideElement uniqueIdentifier = parent.$$("span").findBy(exactText("Unique Identifier (UDI) #"));
    private final SelenideElement editButtonFullView = parent.$$("button").findBy(exactText("Edit"));

    private final SelenideElement closeSubstanceGridTabButton = Selenide.$x(".//button[.//span[text()='" + UIStrings.CLOSE_SUBSTANCE_INFORMATION + "']]");

    private final String fieldFormat = ".//div//*[text()='%s']/..//lightning-formatted-text";
    private final SelenideElement
            productName = parent.$x(".//span[text()='Product Name']").parent().$x(".//lightning-formatted-text"),
            genericName = parent.$x(".//span[text()='Generic Name']").parent().$x(".//lightning-formatted-text"),
            concentration = parent.$x(".//span[text()='Concentration']").parent().$x(".//lightning-formatted-number"),
            unit = parent.$x(".//label[text()='Concentration [Unit]']").parent().$x(".//lightning-formatted-text"),
            formulation = parent.$x(".//label[text()='Formulation']").parent().$x(".//lightning-formatted-text"),
            additionalInformationLabel = $x("(//span[text()='Additional Information']//parent::*//button)[1]/lightning-primitive-icon"),
            closeSection = Selenide.$$x(".//li//button[@type='button' and starts-with(@title,'Close ')]").filter(visible).last(),
            newButton = parent.$x(".//span[contains(@id,'_CSR_Product_Vaccine_Event_Info__c')]//button[@title='" + LocalizationUtils.translate(Button.NEW.getName()) + "']");


    private GridComponent gridComponent = new GridComponent(parent);
    private FullViewComponent fullViewComponent = new FullViewComponent(ProductFields.PRODUCT_SOBJECT_NAME);
    private SelenideElement vaccinationDetailsSection = GlobalHeader.ACTIVE_WINDOW_PARENT.$x(".//div[contains(@class, 'slds-section')][.//text()='" + UIStrings.VACCINATION_DETAILS + "']");
    private ElementsCollection vaccinationDetailsSectionFieldLabels = vaccinationDetailsSection.$$x(".//div[contains(@class,'slds-col')]//label");

    @Override
    public IProductFullViewEdit clickOnEditButtonFullView() {
        fullViewComponent.clickComponentEdit();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullView verifyTypeofReportableEventValue(String value) {

        // added wait because newly added value is taking time to update in UI,
        // below method is returning old value due to which assertion is getting failed
        Selenide.sleep(20000);
        String actual = fullViewComponent.getFieldText(UIStrings.TYPE_OF_REPORTABLE_EVENT);

        Assert.assertEquals(value, actual);

        return UnifiedPageFactory.getProductFullView();
    }


    @Override
    public IProductFullView clickOnSaveButtonFullView() {
        getCaseProcessingComponents(parent, this).clickOnSaveButtonFullView();
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView clickCPDBrowser() {
        cpdBrowserIcon.shouldBe(enabled, TimeUtils.TIMEOUT_XXL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView clickAdditionalInfoSection() {
        additionalInfBtn.shouldBe(visible, TimeUtils.TIMEOUT_XL).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView clickSubstanceName() {
        substanceName.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public ISubstanceInformationFullViewPage clickOnSubstanceInGrid(String substanceName) {
        gridComponent.clickOnCellButtonThatContainsText(RelatedList.SUBSTANCE_INFORMATION.getText(), substanceName);
        return UnifiedPageFactory.getSubstanceInformationFullView();
    }

    @Override
    public IProductFullView verifyFirstDoseDate(String firstDose) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, UiSheetLabelsFromSnowflake_D_L.FIRST_DOSE__DRUG_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), firstDose);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLastDoseDate(String lastDose) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, UiSheetLabelsFromSnowflake_D_L.LAST_DOSE__DRUG_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), lastDose);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyStrength(String strength) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Strength", strength);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifySubstanceInformationUnit(String substanceInfoUnit) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Unit", substanceInfoUnit);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyProductIdentifierinEdit(String identifierValue) {
        String str = identifier.getValue();
        Assert.assertEquals(str, "Non-Study Product");
        System.out.println("Actual - " + str);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyGenericName(String genericNameValue) {
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate(ProductFields.GENERIC_NAME_EN.getLabel())), genericNameValue);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyDrugAuthorization(String drugAuthorization) {
        TimeUtils.tryWaitUntil(() -> fullViewComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_D_L.DRUG_AUTHORIZATION_COUNTRY__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DRUG_AUTHORIZATION_COUNTRY__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), drugAuthorization);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyFormulationNF(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Formulation (NullFlavor)", nfValue);
        return UnifiedPageFactory.getProductFullView();
    }

    // Additional Information
    @Override
    public IProductFullView verifyManufacturer(String manufacturer) {
        Assert.assertEquals(fullViewComponent.getFieldText("Manufacturer"), manufacturer);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLicenseCountryRegion(String licenseCountry) {
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.LICENSE_COUNTRY_REGION), licenseCountry);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyMarketAuthorizationHolder(String holder) {
        Assert.assertEquals(fullViewComponent.getFieldText("Market Authorization Holder"), holder);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLicenseCodeType(String licenseCodeType) {
        Assert.assertEquals(fullViewComponent.getFieldTextByPartialFieldName(ProductFields.LICENSE_NUMBER_TYPE.getLabel()), licenseCodeType);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLicenseCodeTypeValueBelongsToLicenseCodeTypesList(List<String> licenseCodeTypes) {
        TimeUtils.tryWaitUntil(() -> licenseCodeTypes.contains(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.LICENSE_CODE_TYPE))));
        Assert.assertTrue(licenseCodeTypes.contains(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.LICENSE_CODE_TYPE))), "License Code Type is not present in expected License Code Types list: " + licenseCodeTypes);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLicenseName(String licenseName) {
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.LICENSE_NAME), licenseName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLicenseNameValueBelongsToLicenseNamesList(List<String> licenseNames) {
        TimeUtils.tryWaitUntil(() -> licenseNames.contains(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.LICENSE_NAME))));
        Assert.assertTrue(licenseNames.contains(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.LICENSE_NAME))), "License Name is not present in expected License Names list: " + licenseNames);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLicenseNumber(String licenseNumber) {
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate("License Number")), licenseNumber);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLicenseNumberValueBelongsToLicenseNumbersList(List<String> licenseNumbers) {
        TimeUtils.tryWaitUntil(() -> licenseNumbers.contains(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.LICENSE_NUMBER))));
        Assert.assertTrue(licenseNumbers.contains(fullViewComponent.getFieldText(LocalizationUtils.translate(UIStrings.LICENSE_NUMBER))), "License Number is not present in expected License Numbers list: " + licenseNumbers);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLicenseProductType(String licenseProductType) {
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.LICENSE_PRODUCT_TYPE), licenseProductType);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyMpId(String mpid) {
        TimeUtils.tryWaitUntil(() -> mpid.equals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel())));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_M_Z.MPID__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel()), mpid);
        return UnifiedPageFactory.getProductFullView();
    }
    @Override
    public IProductFullView verifyMpIdVersionDateNumber(String mpidVersionDateNumber) {
        TimeUtils.tryWaitUntil(() -> mpidVersionDateNumber.equals(fullViewComponent.getFieldText(UIStrings.MPID_VERSION_DATE_NUMBER__WITH_SPACE)));
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.MPID_VERSION_DATE_NUMBER__WITH_SPACE), mpidVersionDateNumber);
        return UnifiedPageFactory.getProductFullView();
    }

    // Product Administration
    @Override
    public IProductFullView verifyFirstDoseNF(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "First Dose NF", nfValue);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyFirstDose(String date) {
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate("First Dose")), date.toUpperCase());
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLastDoseNF(String nfValue) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Last Dose NF", nfValue);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLastDose(String date) {
        Assert.assertEquals(fullViewComponent.getFieldText(LocalizationUtils.translate("Last Dose")), date.toUpperCase());
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyCumulativeDosage(String Dosage, String Unit) {
        return null;
    }

    @Override
    public IProductFullView verifyCompoundedProduct_CB(String flag) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "Compounded Product", flag);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyOTCProduct_CB(String flag) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "OTC Product", flag);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyGenericProduct_CB(String flag) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "Generic Product", flag);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyBiosimilarProduct_CB(String flag) {
        getCaseProcessingComponents(parent, this).verifySelectDeselectCheckbox(parent, "Biosimilar Product", flag);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyCumulativeDosageToFirstEvent(String dosage, String unit) {
//        Assert.assertTrue(fullViewComponent.getNumberFieldText(UiSheetLabelsFromSnowflake_A_L.CUMULATIVE_DOSE_TO_FIRST_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()).startsWith(dosage));
        Assert.assertTrue(fullViewComponent.getNumberFieldText(LocalizationUtils.translate(UIStrings.CUMULATIVE_DOSE_TO_FIRST_EVENT).toString()).startsWith(dosage));
        Assert.assertEquals(getFieldText(UiSheetLabelsFromSnowflake_A_C.CUMULATIVE_DOSE_TO_FIRST_EVENT_UNIT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()), unit);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyTimeBetweenFirstDose(String Time, String Unit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), Time, Unit);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyValueOfNumberField(String label, String value) {
        getCaseProcessingComponents(parent, this).verifyNumberInFullView(parent, label, value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyValueOfTextField(String label, String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, label, value);
        return UnifiedPageFactory.getProductFullView();
    }


    @Override
    public IProductFullView verifyVaccinationFacilityLabel() {
        fullViewComponent.checkIfFieldIsVisible(UIStrings.VACCINATION_FACILITY);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyVaccinationFacilityTypeLabel() {
        fullViewComponent.checkIfFieldIsVisible(UIStrings.VACCINATION_FACILITY_TYPE);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyMilitaryFlagLabel() {
        fullViewComponent.checkIfFieldIsVisible(UIStrings.MILITARY_FLAG);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyVaccinationFacilityValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.VACCINATION_FACILITY), value);
        return UnifiedPageFactory.getProductFullView();
    }
    @Override
    public IProductFullView verifyVaccinationFacilityNFValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.VACCINATION_FACILITY.concat(UIStrings.NULL_FLAVOR_PREFIX)), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyProcodeValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.PROCODE), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyWasTheDeviceLabeledSterile(boolean status) {
        if (status)
            Assert.assertTrue(fullViewComponent.isCheckboxSelected(UIStrings.WAS_THE_DEVICE_LABELED_STERILE));
        else
            Assert.assertFalse(fullViewComponent.isCheckboxSelected(UIStrings.WAS_THE_DEVICE_LABELED_STERILE));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyDeviceReportTypeValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.DEVICE_REPORT_TYPE), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyWarningMessageForNonEvaluationJustification(String value) {
        Assert.assertEquals(fullViewComponent.getFieldWarning(UIStrings.NON_EVALUATION_JUSTIFICATION), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyWarningMessageForProductAdministrationField(String label, String errorMessage,boolean status) {
       if(status)
        Assert.assertEquals(fullViewComponent.getFieldWarning(label),errorMessage);
       else
           Assert.assertFalse(fullViewComponent.getFieldWarningStatus(label));

        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyNonEvaluationJustification(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.NON_EVALUATION_JUSTIFICATION), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyClassificationOfIncidentValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.CLASSIFICATION_OF_INCIDENT), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyAvailabilityDeviceForEvaluationValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.AVAILABILITY_OF_DEVICE_FOR_EVALUATION), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyFormulationEDQMValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UIStrings.Formulation_EDQM), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyContactNameValue(String value) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CONTACT_NAME__DEVICE__MANUFACTURER_DETAILS.getLocalizedLabel()), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyVaccinationFacilityTypeValue(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, UIStrings.VACCINATION_FACILITY_TYPE, value);
        return UnifiedPageFactory.getProductFullView();
    }
    @Override
    public IProductFullView verifyVaccinationFacilityTypeNFValue(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, UIStrings.VACCINATION_FACILITY_TYPE.concat(UIStrings.NULL_FLAVOR_PREFIX), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyMilitaryFlagValue(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, UIStrings.MILITARY_FLAG, value);
        return UnifiedPageFactory.getProductFullView();
    }
    @Override
    public IProductFullView verifyMilitaryFlagNFValue(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, UIStrings.MILITARY_FLAG.concat(UIStrings.NULL_FLAVOR_PREFIX), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyTimeBetweenLastDose(String Time, String Unit) {
        getCaseProcessingComponents(parent, this).verifyComboUnitInFullView(parent, "Time between Last Dose / Primary Event", Time, Unit);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyTypeOfDevice(String typeOfDevice) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Type of Device", typeOfDevice);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView expandAdditionalInformationSection() {
        additionalInformationLabel.scrollIntoView(true);
        additionalInformationLabel.shouldBe(visible, Duration.ofSeconds(15)).shouldBe(enabled).execute(jsClick());
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyBrandName(String brandName) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Brand Name", brandName);
        return UnifiedPageFactory.getProductFullView();
    }

    public IProductFullView verifyUniqueIdentifier(String uniqueIdentifier) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Unique Identifier (UDI) #", uniqueIdentifier);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyModelNumber(String modelnumber) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Model Number", modelnumber);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyCatalogNumber(String catalognum) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Catalog Number", catalognum);
        return UnifiedPageFactory.getProductFullView();
    }

    public IProductFullView verifyVaccineType(String vaccineType) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, "Vaccine Type", vaccineType);
        return UnifiedPageFactory.getProductFullView();
    }

    public IProductFullView verifyFieldUniqueIdentifierPresent() {
        uniqueIdentifier.should(visible, Duration.ofSeconds(10));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyExpirationDate(String expirationDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(IntakeFields.EXPIRATION_DATE.getLabel()), expirationDate);
        return UnifiedPageFactory.getProductFullView();
    }


    @Override
    public IProductFullView verifyDrugTakenBeyondExpiryDateLabel(String label) {
        fullViewComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getProductFullView();
    }


    @Override
    public IProductFullView verifyCounterfeitLabel(String label) {
        fullViewComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyTypeofReportableEventLabel() {
        fullViewComponent.checkIfFieldIsVisible(UIStrings.TYPE_OF_REPORTABLE_EVENT);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyBestDoctorLabel(String label) {
        fullViewComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getProductFullView();
    }


    @Override
    public IProductFullView verifyImplantationDate(String implantationDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(UIStrings.IMPLANTATION_DATE), implantationDate);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyExplantationDate(String explantationDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(UIStrings.EXPLANTATION_DATE), explantationDate);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyWHODrugCodeValue(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(UIStrings.WHO_DRUG_CODE), value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyDateReturnedToManufacturing(String dateReturnedToManufacturing) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(UIStrings.DATE_RETURNED_TO_MANUFACTURER), dateReturnedToManufacturing);
        return UnifiedPageFactory.getProductFullView();
    }


    @Override
    public IProductFullView verifyDeviceManufacturingDate(String deviceManufacturingDate) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(UIStrings.DEVICE_MANUFACTURED_DATE), deviceManufacturingDate);
        return UnifiedPageFactory.getProductFullView();
    }


    @Override
    public IProductFullView verifyDateReceivedByManufacture(String dateReceivedByManufacture) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(UIStrings.DATE_RECEIVED_BY_MANUFACTURER), dateReceivedByManufacture);
        return UnifiedPageFactory.getProductFullView();
    }


    // Related lists
    @Override
    public IProductFullView verifyThatSubstanceInformationGridContainsItem(String substanceInformation) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextExists(LocalizationUtils.translate(RelatedList.SUBSTANCE_INFORMATION.getText()), substanceInformation));
        Assert.assertTrue(gridComponent.checkIfRowWithTextExists(LocalizationUtils.translate(RelatedList.SUBSTANCE_INFORMATION.getText()), substanceInformation), substanceInformation + " does not match");
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyThatProductIndicationGridContainsItem(String productIndication) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextExists(translate(RelatedList.PRODUCT_INDICATION.getText()), productIndication));
        Assert.assertTrue(gridComponent.checkIfRowWithTextExists(RelatedList.PRODUCT_INDICATION.getText(), productIndication));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyProductIndicationGridValues(List<String> indicationList) {
        Assert.assertEquals(gridComponent.getListOfGridColumnValues(LocalizationUtils.translate(RelatedList.PRODUCT_INDICATION.getText()), UiSheetLabelsFromSnowflake_D_L.INDICATION_AS_REPORTED__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel()).size(), indicationList.size());
        Assert.assertEquals(Set.copyOf(gridComponent.getListOfGridColumnValues(LocalizationUtils.translate(RelatedList.PRODUCT_INDICATION.getText()), UiSheetLabelsFromSnowflake_D_L.INDICATION_AS_REPORTED__DRUG_VACCINE_COSMETIC__PRODUCT_INDICATION.getLocalizedLabel())), Set.copyOf(indicationList));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyThatDosageInformationGridContainsItem(String dosageInformation) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextExists(translate(RelatedList.DOSAGE_INFORMATION.getText()), dosageInformation));
        Assert.assertTrue(gridComponent.checkIfRowWithTextExists(RelatedList.DOSAGE_INFORMATION.getText(), dosageInformation));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyThatConstituentInformationGridContainsItem(String constituentInformation) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextExists(translate(RelatedList.CONSTITUENT_INFORMATION.getText()), constituentInformation));
        Assert.assertTrue(gridComponent.checkIfRowWithTextExists(RelatedList.CONSTITUENT_INFORMATION.getText(), constituentInformation));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyConstituentInformationGridValues(List<String> constituents) {
        Assert.assertEquals(gridComponent.getListOfGridColumnValues(LocalizationUtils.translate(RelatedList.CONSTITUENT_INFORMATION.getText()), LocalizationUtils.translate(UIStrings.CONSTITUENT_PART)).size(), constituents.size());
        Assert.assertEquals(Set.copyOf(gridComponent.getListOfGridColumnValues(LocalizationUtils.translate(RelatedList.CONSTITUENT_INFORMATION.getText()), LocalizationUtils.translate(UIStrings.CONSTITUENT_PART))), Set.copyOf(constituents));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifySubstanceInformationGridValues(List<String> substanceList) {
        Assert.assertEquals(gridComponent.getListOfGridColumnValues(LocalizationUtils.translate(RelatedList.SUBSTANCE_INFORMATION.getText()), UiSheetLabelsFromSnowflake_M_Z.SUBSTANCE_NAME__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel()).size(), substanceList.size());
        Assert.assertEquals(Set.copyOf(gridComponent.getListOfGridColumnValues(LocalizationUtils.translate(RelatedList.SUBSTANCE_INFORMATION.getText()), UiSheetLabelsFromSnowflake_M_Z.SUBSTANCE_NAME__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel())), Set.copyOf(substanceList));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyThatConstituentInformationGridIsNotPresent() {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfGridIsDisplayed(RelatedList.CONSTITUENT_INFORMATION.getText()));
        TimeUtils.tryWaitUntil(() -> !gridComponent.checkIfGridIsDisplayed(RelatedList.CONSTITUENT_INFORMATION.getText()));
        Assert.assertFalse(gridComponent.checkIfGridIsDisplayed(RelatedList.CONSTITUENT_INFORMATION.getText()));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView expandSubstanceInformation() {
        gridComponent.expandGrid(RelatedList.SUBSTANCE_INFORMATION.getText());
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyToolTip(String label, String toolTip) {
        Assert.assertEquals(toolTip, fullViewComponent.getToolTipTextMessage(label),
                "ToolTip text message for label " + label + " is incorrect");
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyDVCMessageForProductNameAsReported(String message,boolean status) {
        if(!(status))
            Assert.assertFalse(fullViewComponent.getFieldWarningStatus(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel()));
        else {
            String actualMessage = fullViewComponent.getFieldWarning(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel());
            Assert.assertEquals(message, actualMessage,
                    "DVC text message for label is incorrect" + actualMessage);
        }
         return UnifiedPageFactory.getProductFullView();
    }
    @Override
    public IProductFullView verifyDVCMessageForProductType(String message,boolean status) {
        if(!(status))
            Assert.assertFalse(fullViewComponent.getFieldWarningStatus(UiSheetLabelsFromSnowflake_M_Z.PRODUCT_TYPE__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()));
        else {
            String actualMessage = fullViewComponent.getFieldWarning(UiSheetLabelsFromSnowflake_M_Z.PRODUCT_TYPE__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel());
            Assert.assertEquals(message, actualMessage,
                    "DVC text message for label is incorrect" + actualMessage);
        }
         return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView clickOnViewAllSubstanceInformation() {
        gridComponent.clickViewAllButtonOnExpandedGrid(RelatedList.SUBSTANCE_INFORMATION.getText());
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView expand(String field) {
        gridComponent.expandGrid(field);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyJDrugCode(String jDrugCode) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, LocalizationUtils.translate(ProductFields.JDRUG_CODE.getLabel()), jDrugCode);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyGridContainsItem(String gridName, String columnName, String expectedValue) {
        TimeUtils.tryWaitUntil(() -> expectedValue.equals(gridComponent.getCellText(gridName, expectedValue, columnName)));
        Assert.assertEquals(gridComponent.getCellText(gridName, expectedValue, columnName), expectedValue);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IQAInvestigationFullView clickOnQAInvestigationInGrid(String qaInvestigation) {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.QA_INVESTIGATIONS.getText()), qaInvestigation);
        return UnifiedPageFactory.getQAInvestigationFullView();
    }

    @Override
    public IQAInvestigationFullViewEdit clickNewQAInvestigations() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.QA_INVESTIGATIONS.getText()));
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IQAInvestigationFullViewEdit clickQAInvestigationEditIcon(String cellText) {
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.QA_INVESTIGATIONS.getText()), cellText);
        return UnifiedPageFactory.getQAInvestigationFullViewEdit();
    }

    @Override
    public IProductDeviceCodesFullViewEdit clickNewProductDeviceCodes() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.PRODUCT_DEVICE_CODES.getText()));
        return UnifiedPageFactory.getProductDeviceCodesFullViewEdit();
    }

    @Override
    public IProductIndicationFullViewEdit clickNewProductIndication() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.PRODUCT_INDICATION.getText()));
        return UnifiedPageFactory.getProductIndicationFullViewEditPage();
    }

    @Override
    public IProductIndicationFullView clickOnIndicationInGrid(String indicationAsReported) {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.PRODUCT_INDICATION.getText()), indicationAsReported);
        return UnifiedPageFactory.getProductIndicationFullView();
    }

    @Override
    public IProductFullView clickOnConstituentInGrid(String constituentPart) {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.CONSTITUENT_INFORMATION.getText()), constituentPart);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProdDosageFullViewEdit clickNewDosageInformation() {
        gridComponent.clickNewButtonOnGrid(LocalizationUtils.translate(RelatedList.DOSAGE_INFORMATION.getText()));
        JavaScriptFunction.waitForHTML(); waitABit();
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullViewEdit clickDosageInformationEditIcon(String cellText) {
        gridComponent.clickOnEditButtonInRowThatContainsText(LocalizationUtils.translate(RelatedList.DOSAGE_INFORMATION.getText()), cellText);
        return UnifiedPageFactory.getProdDosageFullViewEditPage();
    }

    @Override
    public IProdDosageFullView clickOnDosageInformationInGrid(String cellText) {
        gridComponent.clickOnCellButtonThatContainsText(LocalizationUtils.translate(RelatedList.DOSAGE_INFORMATION.getText()), cellText);
        return UnifiedPageFactory.getProdDosageFullViewPage();
    }

    @Override
    public IProductFullView verifyAdditionalProductCategoriesGridSize(int recordsCount) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumnValues(translate(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText()), translate(UIStrings.PRODUCT_NAME)).size() == recordsCount);
        Assert.assertEquals(gridComponent.getListOfGridColumnValues(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), UIStrings.PRODUCT_NAME).size(), recordsCount);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyAdditionalProductCategoriesGridContainsItem(String productName) {
        TimeUtils.tryWaitUntil(() -> gridComponent.checkIfRowWithTextExists(translate(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText()), productName));
        Assert.assertTrue(gridComponent.checkIfRowWithTextExists(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), productName));
        return UnifiedPageFactory.getProductFullView();
    }

    private List<LicenseForAdditionalProductCategoriesGridDto> getAdditionalProductCategoriesValues() {
        List<String> expectedProductNamesList = gridComponent.getListOfGridColumnValues(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), UIStrings.PRODUCT_NAME);
        List<String> expectedProductTypesList = gridComponent.getListOfGridColumnValues(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), UIStrings.LICENSE_PRODUCT_TYPE);
        List<String> expectedActiveIndicatorsList = gridComponent.getListOfGridColumnValues(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), UIStrings.ACTIVE);
        List<LicenseForAdditionalProductCategoriesGridDto> additionalLicenses = new ArrayList<>();
        for (int i = 0; i < expectedProductNamesList.size(); i++) {
            LicenseForAdditionalProductCategoriesGridDto.LicenseForAdditionalProductCategoriesGridDtoBuilder dtoBuilder = LicenseForAdditionalProductCategoriesGridDto.builder()
                    .productName(expectedProductNamesList.get(i))
                    .licenseProductType(LicenseProductTypeSnowflake.valueOf(expectedProductTypesList.get(i).toUpperCase()));
            if (!expectedActiveIndicatorsList.isEmpty()) {
                dtoBuilder.active(ActivityIndicator.valueOf(expectedActiveIndicatorsList.get(i)));
            }
            additionalLicenses.add(dtoBuilder.build());
        }
        return additionalLicenses;
    }

    private List<AdditionalProductCategoriesGridDto> getAdditionalProductCategories() {
        List<String> expectedProductNamesList = gridComponent.getListOfGridColumnValues(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), UIStrings.PRODUCT_NAME);
        List<String> expectedProductTypesList = gridComponent.getListOfGridColumnValues(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), UIStrings.LICENSE_PRODUCT_TYPE);
        List<AdditionalProductCategoriesGridDto> additionalProductCategories = new ArrayList<>();
        for (int i = 0; i < expectedProductNamesList.size(); i++) {
            additionalProductCategories.add(AdditionalProductCategoriesGridDto.builder()
                    .productName(expectedProductNamesList.get(i))
                    .licenseProductType(expectedProductTypesList.get(i))
                    .build());
        }
        return additionalProductCategories;
    }

    private List<RefProductHierarchyModel> getAdditionalProductCategoriesValuesIfNoActiveColumn() {
        List<String> expectedProductNamesList = gridComponent.getListOfGridColumnValues(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), UIStrings.PRODUCT_NAME);
        List<String> expectedProductTypesList = gridComponent.getListOfGridColumnValues(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), UIStrings.LICENSE_PRODUCT_TYPE);
        List<RefProductHierarchyModel> additionalLicenses = new ArrayList<>();
        for (int i = 0; i < expectedProductNamesList.size(); i++) {
            additionalLicenses.add(RefProductHierarchyModel.builder()
                    .productNameLocalized(expectedProductNamesList.get(i))
                    .licenseProductTypeLocalized(expectedProductTypesList.get(i))
                    .build());
        }
        return additionalLicenses;
    }

    @Override
    public IProductFullView verifyLicenseProductTypeInAdditionalProductCategoriesGrid(String productName, String licenseProductType) {
        TimeUtils.tryWaitUntil(() -> licenseProductType.equals(gridComponent.getCellText(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), productName, UIStrings.LICENSE_PRODUCT_TYPE)));
        Assert.assertEquals(licenseProductType, gridComponent.getCellText(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), productName, UIStrings.LICENSE_PRODUCT_TYPE));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLabelsUnderSection(String section, List<String> labels) {
        Assert.assertEquals(fullViewComponent.getLabelsFromSection(section), labels);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifySectionIsVisible(String section) {
        Assert.assertTrue(fullViewComponent.checkIfSectionIsPresent(section));
        JavaScriptFunction.waitForHTML();
        waitABit();
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLabelsNotPresentUnderSection(String section, List<String> labels) {
        Assert.assertFalse(fullViewComponent.getLabelsFromSection(section).containsAll(labels));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyActiveInAdditionalProductCategoriesGrid(String productName, String active) {
        TimeUtils.tryWaitUntil(() -> active.equals(gridComponent.getCellText(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), productName, UIStrings.ACTIVE)));
        Assert.assertEquals(active, gridComponent.getCellText(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText(), productName, UIStrings.ACTIVE));
        return UnifiedPageFactory.getProductFullView();
    }

    public IProductFullView verifyAdditionalProductCategoriesGridColumns(List<String> gridColumns) {
        TimeUtils.tryWaitUntil(() -> gridComponent.getListOfGridColumns(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText()).size() > 0);
        Assert.assertEquals(gridComponent.getListOfGridColumns(RelatedList.ADDITIONAL_PRODUCT_CATEGORIES.getText()), gridColumns);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyHierarchyFields(boolean isCoded) {
        Selenide.sleep(3000);
        if (isCoded) {
            assertTrue(productName.getText().length() > 1, "Product Name field is not populated!");
            assertTrue(genericName.getText().length() > 1, "Generic Name field is not populated!");
            //Concentration is removed from the product layout
//            assertTrue(concentration.exists(), "Concentration field is not populated!");
//            assertTrue(unit.exists(), "Unit field is not populated!");
//            assertTrue(formulation.getText().length() > 1, "Formulation field is not populated!");
        } else {
            assertFalse(productName.getText().length() > 1, "Product Name field is not populated!");
            assertFalse(genericName.getText().length() > 1, "Generic Name field is not populated!");
            //Concentration is removed from the product layout
//            assertFalse(concentration.getText().length() > 1, "Concentration field is not populated!");
            //            assertFalse(unit.getText().length() > 1, "Unit field is not populated!");
            assertFalse(formulation.getText().length() > 1, "Formulation field is not populated!");
        }
        return UnifiedPageFactory.getProductFullView();
    }


    @Override
    public IProductFullView verifyProductIndication(String indicateValue) {
        Assert.assertEquals(fullViewComponent.getFieldText("Product Indicator"), indicateValue);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyCorrectedDataDetails(String correctedDataDetails) {
        Assert.assertEquals(fullViewComponent.getFieldText("Corrected Data (Details)"), correctedDataDetails);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyAdditionalManufacturerNarrative(String additionalManufacturerNarrative) {
        Assert.assertEquals(fullViewComponent.getFieldText("Additional Manufacturer Narrative"), additionalManufacturerNarrative);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyProductIdentifier(String identifierValue) {
        TimeUtils.tryWaitUntil(() -> identifierValue.equals(fullViewComponent.getFieldText(ProductFields.PRODUCT_IDENTIFIER.getLabel())));
        Assert.assertEquals(fullViewComponent.getFieldText(ProductFields.PRODUCT_IDENTIFIER.getLabel()), identifierValue);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyProductType(String typeValue) {
        Assert.assertEquals(fullViewComponent.getFieldText("Product Type"), typeValue);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyProductNameAsReported(String prodNameRepoValue) {
        Assert.assertEquals(fullViewComponent.getFieldText(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel()), prodNameRepoValue);
        return UnifiedPageFactory.getProductFullView();
    }


    @Override
    public IProductFullView verifyProductName(String prodNameValue) {
        Assert.assertEquals(fullViewComponent.getFieldText(ProductFields.PRODUCT_NAME_EN.getLabel()), prodNameValue);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyCountryWhereDrugobtained(String countryDrug) {
        TimeUtils.tryWaitUntil(() -> fullViewComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_A_C.COUNTRY_WHERE_DRUG_WAS_OBTAINED__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.COUNTRY_WHERE_DRUG_WAS_OBTAINED__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), countryDrug);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyDrugAuthorizationCountry(String drugAuthorization) {
        TimeUtils.tryWaitUntil(() -> fullViewComponent.checkIfFieldExists(UiSheetLabelsFromSnowflake_D_L.DRUG_AUTHORIZATION_COUNTRY__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()));
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.DRUG_AUTHORIZATION_COUNTRY__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), drugAuthorization);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyActionTaken(String actionTaken) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.ACTION_TAKEN__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), actionTaken);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyComments(String comments) {
        Assert.assertEquals(fullViewComponent.getFieldText("Comments"), comments);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyTimeBetweenFirstDose(Double time, String unit) {
        Assert.assertEquals(fullViewComponent.getNumberFieldText(UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()).replaceAll(",", StringUtils.EMPTY), time.toString());
        Assert.assertEquals(getFieldText(UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT_UNIT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()), unit);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyTimeBetweenLastDose(Double time, String unit) {
        Assert.assertEquals(fullViewComponent.getNumberFieldText(UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()).replaceAll(",", StringUtils.EMPTY), time.toString());
        Assert.assertEquals(getFieldText(UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT_UNIT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()), unit);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyGestationPeriod(String period, String unit) {
        Assert.assertEquals(fullViewComponent.getNumberFieldText(UiSheetLabelsFromSnowflake_D_L.GESTATION_PERIOD_AT_EXPOSURE__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()), period);
        Assert.assertEquals(getFieldText(UiSheetLabelsFromSnowflake_D_L.GESTATION_PERIOD_AT_EXPOSURE_UNIT__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()), unit);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyCompoundProduct(boolean isCompoundProduct) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_A_C.COMPOUNDED_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isCompoundProduct);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyOTCProduct(boolean isOTCProduct) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.OTC_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isOTCProduct);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyGenericProduct(boolean isGenericProduct) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_D_L.GENERIC_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isGenericProduct);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyInfusionDrug(boolean isInfusionDrug) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_D_L.INFUSION_DRUG__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel()), isInfusionDrug);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyBiosimilarProduct(boolean isBiosimilarProduct) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_A_C.BIOSIMILAR_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isBiosimilarProduct);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyInteraction(String interaction) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_D_L.INTERACTION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), interaction);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyContraindicated(String contraindicated) {
        Assert.assertEquals(fullViewComponent.getFieldText(UiSheetLabelsFromSnowflake_A_C.CONTRAINDICATED__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), contraindicated);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyDrugNotAdministered(boolean isDrugNotAdministered) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(ProductFields.DRUG_NOT_ADMINISTERED.getLabel()), isDrugNotAdministered);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyMedicationError(boolean isMedicationError) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.MEDICATION_ERROR__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isMedicationError);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyOffLabelUse(boolean isOffLabelUse) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.OFF_LABEL_USE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isOffLabelUse);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyMisuse(boolean isMisuse) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.MISUSE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isMisuse);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyAbuse(boolean isAbuse) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_A_C.ABUSE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isAbuse);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyOccupationalExposure(boolean isOccupationalExposure) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.OCCUPATIONAL_EXPOSURE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isOccupationalExposure);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyOverdose(boolean isOverdose) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_M_Z.OVERDOSE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isOverdose);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyCounterfeit(boolean isCounterfeit) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_A_C.COUNTERFEIT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isCounterfeit);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyExposureViaSemen(boolean isExposureViaSemen) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_D_L.EXPOSURE_VIA_SEMEN_DRUG_TAKEN_BY_FATHER__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isExposureViaSemen);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyDrugTakenBeyondExpiryDate(boolean isDrugTakenBeyondExpiryDate) {
        Assert.assertEquals(fullViewComponent.isCheckboxSelected(UiSheetLabelsFromSnowflake_D_L.DRUG_TAKEN_BEYOND_EXPIRY_DATE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), isDrugTakenBeyondExpiryDate);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyFormulation(String formulation) {
        Assert.assertEquals(fullViewComponent.getFieldText(ProductFields.FORMULATION.getLabel()), formulation);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyFormulationEDQM(String formulationEDQM) {
        Assert.assertEquals(fullViewComponent.getFieldText(ProductFields.FORMULATION_EDQM.getLabel()), formulationEDQM);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyConcentration(String concentration) {
        String concentrationExpectedWholeNumber = concentration.replaceAll("\\.0*", "");
        String concentrationActualWholeNumber = fullViewComponent.getFieldText(ProductFields.CONCENTRATION.getLabel()).replaceAll("\\.0*", "");
        Assert.assertEquals(concentrationActualWholeNumber, concentrationExpectedWholeNumber);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyConcentrationUnit(String concentrationUnit) {
        Assert.assertEquals(fullViewComponent.getFieldText(ProductFields.CONCENTRATION_UNIT_ID.getLabel()), concentrationUnit);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyLicenseCountry(String licenseCountryRegion) {
        Assert.assertEquals(fullViewComponent.getFieldText(ProductFields.LICENSE_COUNTRY_EN.getLabel()), licenseCountryRegion);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyApprovalName(String approvalName) {
        Assert.assertEquals(fullViewComponent.getFieldText(ProductFields.APPROVAL_NAME.getLabel()), approvalName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyApprovalNameIsNot(String approvalName) {
        Assert.assertNotEquals(fullViewComponent.getFieldText(ProductFields.APPROVAL_NAME.getLabel()), approvalName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyClinicalName(String clinicalName) {
        Assert.assertEquals(fullViewComponent.getFieldText(ProductFields.CLINICAL_NAME.getLabel()), clinicalName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyGridValueForSectionAndColumn(String section, String row, String column, String expectedValue) {
        Assert.assertEquals(gridComponent.getCellTextNew(section, row, column), expectedValue);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyGridRowDisplayedForSectionWithValuesInTwoColumns(String section, String column1, String column1Value, String column2, String column2Value) {
        $x("//div[contains(@class,'csrGridBorder')][.//span[text()='" + section + "']]//tr[.//lightning-primitive-cell-factory[@data-label='" + column1 + "']//button[text()='" + column1Value + "']][.//lightning-primitive-cell-factory[@data-label='" + column2 + "']//lightning-base-formatted-text[text()='" + column2Value + "']]")
                .shouldBe(visible, TimeUtils.TIMEOUT_XL);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyGridValueForSectionAndColumnWithRowNumber(String section, String row, String column, int rowNumber, String expectedValue) {
        $x("(//div[contains(@class,'csrGridBorder')][.//span[text()='" + section + "']]//tr[.//button[@title='" + row + "']]//td[.//lightning-primitive-cell-factory[@data-label='" + column + "']]//lightning-base-formatted-text)[" + rowNumber + "]")
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .shouldHave(text(expectedValue));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyGridEditButtonDisabledForSectionWithValuesInTwoColumns(String section, String column1, String column1Value, String column2, String column2Value) {
        SelenideElement editButton = $x("//div[contains(@class,'csrGridBorder')][.//span[text()='" + section + "']]//tr[.//lightning-primitive-cell-factory[@data-label='" + column1 + "']//button[text()='" + column1Value + "']][.//lightning-primitive-cell-factory[@data-label='" + column2 + "']//lightning-base-formatted-text[text()='" + column2Value + "']]//button[@name='edit']");
        editButton.shouldBe(visible, Duration.ofSeconds(20))
                .shouldBe(disabled);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyOtherUsageOfDevice(String otherUsageOfDevice) {
        Assert.assertEquals(fullViewComponent.getFieldText(ProductFields.OTHER_USAGE_OF_DEVICE.getLabel()), otherUsageOfDevice);
        return UnifiedPageFactory.getProductFullView();
    }


    @Override
    public IProductFullView expandDosageInformation() {
        gridComponent.expandGrid(RelatedList.DOSAGE_INFORMATION.getText());
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public void closeRecordTab() {
        closeSection.shouldHave(Condition.visible).execute(JavaScriptFunction.jsClick());
    }

    @Override
    public IProductFullView verifyTranslationButtonIsVisible(boolean isOn) {
        Assert.assertEquals(fullViewComponent.isTranslationButtonOn(), isOn);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView clickOnTranslationButton() {
        fullViewComponent.clickOnTranslationButton();
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyTranslatedFields(List<String> fields) {
        List<String> multilingualFields = fullViewComponent.getMultilingualFields();
        Assert.assertTrue(new HashSet<>(multilingualFields).containsAll(fields));
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyNdcOrUniqueID(String value) {
        getCaseProcessingComponents(parent, this).verifyTextInFullView(parent, UiSheetLabelsFromSnowflake_M_Z.NDC_NUMBER_OR_UNIQUE_ID__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), value);
        return UnifiedPageFactory.getProductFullView();
    }

    private String getFieldText(final String fieldName) {
        return parent.$x(String.format(fieldFormat, fieldName)).getText();
    }

    public IProductFullView closeSubstanceGridTab() {
        if (closeSubstanceGridTabButton.isDisplayed()) {
            closeSubstanceGridTabButton.click();
        }
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullViewEdit verifyVaccinationDetailsFields(List<String> vaccinationDetailsFields) {
        TimeUtils.tryWaitUntil(() -> !vaccinationDetailsSectionFieldLabels.first().text().isBlank(), TimeUtils.TIMEOUT_XL);
        vaccinationDetailsSectionFieldLabels.first().scrollIntoView(INLINE_CENTER);
        waitForHTML();
        Assert.assertEquals(vaccinationDetailsSectionFieldLabels.texts(), vaccinationDetailsFields);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullView clickOnVaccineEventInformationNewButton() {
        waitForHTML();
        newButton.shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyNamePartInventedName(String inventedName) {
        Assert.assertEquals(fullViewComponent.getFieldText("Name part - Invented name"), inventedName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyNamePartScientificName(String scientificName) {
        Assert.assertEquals(fullViewComponent.getFieldText("Name part - Scientific name"), scientificName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyNamePartTrademarkName(String trademarkName) {
        Assert.assertEquals(fullViewComponent.getFieldText("Name part - Trademark name"), trademarkName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyNamePartStrengthName(String strengthName) {
        Assert.assertEquals(fullViewComponent.getFieldText("Name part - Strength name"), strengthName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyNamePartFormName(String formName) {
        Assert.assertEquals(fullViewComponent.getFieldText("Name part - Form name"), formName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyNamePartContainerName(String containerName) {
        Assert.assertEquals(fullViewComponent.getFieldText("Name part - Container name"), containerName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyNamePartDeviceName(String deviceName) {
        Assert.assertEquals(fullViewComponent.getFieldText("Name part - Device name"), deviceName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifyNamePartIntendedUseName(String intendedUseName) {
        Assert.assertEquals(fullViewComponent.getFieldText("Name part - Intended use name"), intendedUseName);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifySubstanceStrength(String substanceName, String value) {
        TimeUtils.tryWaitUntil(() -> value.equals(gridComponent.getCellText(RelatedList.SUBSTANCE_INFORMATION.getText(), LocalizationUtils.translate(substanceName), UiSheetLabelsFromSnowflake_M_Z.STRENGTH__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel())));
        String actual = gridComponent.getCellText(translate(RelatedList.SUBSTANCE_INFORMATION.getText()), translate(substanceName), UiSheetLabelsFromSnowflake_M_Z.STRENGTH__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel());
        Assert.assertEquals(actual, value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifySubstanceStrengthUnit(String substanceName, String value) {
        TimeUtils.tryWaitUntil(() -> value.equals(gridComponent.getCellText(RelatedList.SUBSTANCE_INFORMATION.getText(), LocalizationUtils.translate(substanceName), UiSheetLabelsFromSnowflake_M_Z.STRENGTH_UNIT__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel())));
        String actual = gridComponent.getCellText(translate(RelatedList.SUBSTANCE_INFORMATION.getText()), translate(substanceName), UiSheetLabelsFromSnowflake_M_Z.STRENGTH_UNIT__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel());
        Assert.assertEquals(actual, value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifySubstanceTermIDVersion(String substanceName, String value) {
        TimeUtils.tryWaitUntil(() -> value.equals(gridComponent.getCellText(RelatedList.SUBSTANCE_INFORMATION.getText(), LocalizationUtils.translate(substanceName), UiSheetLabelsFromSnowflake_M_Z.SUBSTANCE_TERMID_VERSION__DRUG_VACCINE__SUBSTANCE_INFORMATION.getLocalizedLabel())));
        String actual = gridComponent.getCellText(translate(RelatedList.SUBSTANCE_INFORMATION.getText()), translate(substanceName), UiSheetLabelsFromSnowflake_M_Z.SUBSTANCE_TERMID_VERSION__DRUG_VACCINE__SUBSTANCE_INFORMATION.getLocalizedLabel());
        Assert.assertEquals(actual, value);
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public IProductFullView verifySubstanceTermID(String substanceName, String value) {
        TimeUtils.tryWaitUntil(() -> value.equals(gridComponent.getCellText(RelatedList.SUBSTANCE_INFORMATION.getText(), LocalizationUtils.translate(substanceName), UiSheetLabelsFromSnowflake_M_Z.SUBSTANCE_TERMID__DRUG_VACCINE__SUBSTANCE_INFORMATION.getLocalizedLabel())));
        String actual = gridComponent.getCellText(translate(RelatedList.SUBSTANCE_INFORMATION.getText()), translate(substanceName), UiSheetLabelsFromSnowflake_M_Z.SUBSTANCE_TERMID__DRUG_VACCINE__SUBSTANCE_INFORMATION.getLocalizedLabel());
        Assert.assertEquals(actual, value);
        return UnifiedPageFactory.getProductFullView();
    }
}
