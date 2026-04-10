package domain.web.page_objects_unified.pages;

import com.aventstack.extentreports.ExtentTest;
import com.codeborne.selenide.ClickOptions;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.constans.UIStrings;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import reporting.ExtentReports.ExtentTestManager;
import data.sobjectfields.ProductFields;
import domain.web.page_objects_unified.overlays.ICPDBrowserOverlay;
import domain.web.page_objects_unified.overlays.ICPJDrugBrowserOverlay;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.ProductComponentModel;
import org.openqa.selenium.Keys;
import org.testng.Assert;
import utils.*;

import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.components.salesforce.GlobalHeader.ACTIVE_WINDOW_PARENT;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;
import static utils.JavaScriptFunction.*;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.TimeUtils.waitABit;


public class ProductFullViewEdit implements IProductFullViewEdit {

    private final SelenideElement parent = ACTIVE_WINDOW_PARENT;
    SelenideElement additionalInformationExpandButton = $x("//span[text()='Additional Information']/..//button");
    private final SelenideElement dosageStartDate = $x("//input[contains(@name,'__Start_Date__c')]");
    private final SelenideElement dosageEndDate = $x("//input[contains(@name,'__End_Date__c')]");
    private final SelenideElement dosageDose = $x("//label[text()='Dose']/parent::lightning-input/child::div//input[contains(@name,'Dose__c')]");
    private final SelenideElement TimeBwFirstDoseUnit = $x("//input[contains(@name,'Onset_from_First_Dose_Unit__c')]");
    private final SelenideElement TimeBwLastDoseUnit = $x("//input[contains(@name,'Onset_from_Last_Dose_Unit__c')]");
    private final SelenideElement CumulativeUnit = $x("//input[contains(@name,'Cumulative_Dose_To_First_Event_v1__c')]");
    private final SelenideElement EditBtn = $x("(//button[@title='Edit'])[2]");
    private final SelenideElement firstDose = $x("//input[contains(@name,'__First_Dose__c')]");
    private final SelenideElement lastDose = $x("//input[contains(@name,'__Last_Dose__c')]");
    private final SelenideElement nonEvaluationJustification = $x("//input[contains(@name,'Non_Evaluation_Justification__c')]");

    private final SelenideElement formulationEDQM = $x("//input[contains(@name,'Formulation_Text__c')]");
    private final SelenideElement productNameAsReported_Txt = $x("//input[contains(@name,'__Product_Name_As_Reported_JA__c')]");
    private SelenideElement productNewEditParent = $x("(//div[contains(@class, 'windowViewMode-maximized active') or contains(@class, 'slds-modal__container')])[last()]");
    private SelenideElement cpdBrowserIcon = $x("//button[@title='" + LocalizationUtils.translate("Company Product Browser") + "']");
    private SelenideElement jdrugBrowserIcon = productNewEditParent.$x(".//button[@title='" + LocalizationUtils.translate("JDrug Browser") + "']");
    private SelenideElement whoDrugBrowserIcon = productNewEditParent.$x(".//button[@title='WHODrug Browser']");
    private SelenideElement encodeSuccessMessage = $x(".//div[contains(@class, 'toastContent')]//span[contains(@class, 'toastMessage') and (text()='" + LocalizationUtils.translate(UIStrings.THE_PRODUCT_HAS_BEEN_ENCODED_SUCCESSFULLY) + "')]");
    private final SelenideElement additionalInfBtn = $x("(//div[contains(@id,'AdditionalInformation_section_open')]/button)[last()]");

    private FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(productNewEditParent);

    SelenideElement expiration_date = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.EXPIRATION_DATE) + "']/parent::*//input");
    SelenideElement implantation_date = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.IMPLANTATION_DATE) + "']/parent::*//input");
    SelenideElement explantation_date = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.EXPLANTATION_DATE) + "']/parent::*//input");
    SelenideElement date_returned_to_manufacturer = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.DATE_RETURNED_TO_MANUFACTURER) + "']/parent::*//input");
    SelenideElement device_manufactured_date = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.DEVICE_MANUFACTURED_DATE) + "']/parent::*//input");
    SelenideElement date_received_by_manufacturer = $x("//*[text()='" + LocalizationUtils.translate(UIStrings.DATE_RECEIVED_BY_MANUFACTURER) + "']/parent::*//input");
    SelenideElement typeOfReportableEventSelectionButton = $x("//*[text()='"+UIStrings.TYPE_OF_REPORTABLE_EVENT+"']/following::button[@title='Move to Chosen'][1]");
    SelenideElement vaccinationDetailsSection = GlobalHeader.ACTIVE_WINDOW_PARENT.$x(".//div[contains(@class, 'slds-section')][.//text()='" + UIStrings.VACCINATION_DETAILS+"']");
    private ElementsCollection vaccinationDetailsSectionFieldLabels = vaccinationDetailsSection.$$x(".//div[contains(@class,'slds-col')]//label");
    private final SelenideElement TimeBwFirstDose = $x("//input[contains(@name,'Onset_From_First_Dose_v1__c')]");
    private final SelenideElement TimeBwLastDose = $x("//input[contains(@name,'Onset_From_Last_Dose_v1__c')]");
    private final SelenideElement gestationPeriodAtExposure = $x("//input[contains(@name,'Gestation_Period_At_Exposure__c')]");

    private SelenideElement name_Part_Invented_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INVENTED_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Scientific_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_SCIENTIFIC_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Trademark_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_TRADEMARK_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Strength_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_STRENGTH_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Form_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_FORM_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Container_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_CONTAINER_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Device_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_DEVICE_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement name_Part_Intented_Use_Name = $x("//label[text()='" + UiSheetLabelsFromSnowflake_M_Z.NAME_PART_INTENDED_USE_NAME__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel() + "']/parent::* //textarea");
    private SelenideElement bestDoctor = parent.$x(".//label[text()='"+ UIStrings.BEST_DOCTOR +"']").parent().$x(".//input");
    private SelenideElement vaccinationFacility = parent.$x(".//label[text()='"+ UIStrings.VACCINATION_FACILITY +"']").parent().$x(".//input");
    @Override
    public IProductFullViewEdit selectPickListValue(String label, String value) {
        fullViewEditComponent.setValueToComboBoxField(label, value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyToolTip(String label, String toolTip) {
        Assert.assertEquals(toolTip,fullViewEditComponent.getToolTipFirstTextMessage(label),
                "ToolTip text message for label "+label+" is incorrect");
        return UnifiedPageFactory.getProductFullViewEdit();
    }


    @Override
    public IProductFullViewEdit verifyNamePartLabelIsVisibleAndFieldLength(String label) {
      fullViewEditComponent.checkIfFieldIsVisible(label);
      Assert.assertEquals("1000",fullViewEditComponent.getTextFieldTextMaxLength(label));
        return UnifiedPageFactory.getProductFullViewEdit();
    }


    @Override
    public IProductFullViewEdit setNamePartInventedName(String value) {
        name_Part_Invented_Name.shouldBe(visible, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Invented_Name.setValue(value);
        return this;
    }

    @Override
    public IProductFullViewEdit setNamePartScientificName(String value) {
        name_Part_Scientific_Name.shouldBe(visible, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Scientific_Name.setValue(value);
        return this;
    }

    @Override
    public IProductFullViewEdit setNamePartTrademarkName(String value) {
        name_Part_Trademark_Name.shouldBe(visible, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Trademark_Name.setValue(value);
        return this;
    }

    @Override
    public IProductFullViewEdit setNamePartStrengthName(String value) {
        name_Part_Strength_Name.shouldBe(visible, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Strength_Name.setValue(value);
        return this;
    }

    @Override
    public IProductFullViewEdit setNamePartFormName(String value) {
        name_Part_Form_Name.shouldBe(visible, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Form_Name.setValue(value);
        return this;
    }

    @Override
    public IProductFullViewEdit setNamePartContainerName(String value) {
        name_Part_Container_Name.shouldBe(visible, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Container_Name.setValue(value);
        return this;
    }

    @Override
    public IProductFullViewEdit setNamePartDeviceName(String value) {
        name_Part_Device_Name.shouldBe(visible, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Device_Name.setValue(value);
        return this;
    }

    @Override
    public IProductFullViewEdit setNamePartIntentedUseName(String value) {
        name_Part_Intented_Use_Name.shouldBe(visible, TimeUtils.TIMEOUT_XL).clear();
        name_Part_Intented_Use_Name.setValue(value);
        return this;
    }


    @Override
    public IProductFullViewEdit setValueToInputField(String label, String value) {
        fullViewEditComponent.setValueToInputField(label, value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyCumulativeDoseFirstEventPickList(List<String> expectedValues) {
        List<String> actualValues = fullViewEditComponent.getPickListValues(UIStrings.CUMULATIVE_DOSE_TO_FIRST_EVENT_UNIT)
                .stream().sorted().collect(Collectors.toList());
        Assert.assertEquals(expectedValues,actualValues);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit selectProductAdminFieldsUnit(String label, String value) {
        fullViewEditComponent.setValueToComboBoxField(label,value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }


        @Override
    public IProductFullViewEdit setCumulativeDoseToFirstEvent(String value) {
        waitForHTML(); waitABit();
        fullViewEditComponent.setValueToInputField(
                UiSheetLabelsFromSnowflake_A_C
                        .CUMULATIVE_DOSE_TO_FIRST_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()
    ,value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit clearCumulativeDoseToFirstEvent() {
        fullViewEditComponent.clearValueToInputField(UiSheetLabelsFromSnowflake_A_C.CUMULATIVE_DOSE_TO_FIRST_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel());
        return UnifiedPageFactory.getProductFullViewEdit();
    } @Override
    public IProductFullViewEdit setTimeBetweenFirstDosePrimaryEvent(String value) {
        fullViewEditComponent.setValueToInputField(UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()
                ,value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit clearTimeBetweenFirstDosePrimaryEvent() {
        fullViewEditComponent.clearValueToInputField(UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel());
        return UnifiedPageFactory.getProductFullViewEdit();
    } @Override
    public IProductFullViewEdit setTimeBetweenLastDosePrimaryEvent(String value) {
        fullViewEditComponent.setValueToInputField(UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()
                ,value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit clearTimeBetweenLastDosePrimaryEvent() {
        fullViewEditComponent.clearValueToInputField(UiSheetLabelsFromSnowflake_M_Z.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel());

        return UnifiedPageFactory.getProductFullViewEdit();
    } @Override
    public IProductFullViewEdit setGestationPeriodAtExposure(String value) {
        fullViewEditComponent.setValueToInputField(UiSheetLabelsFromSnowflake_D_L.GESTATION_PERIOD_AT_EXPOSURE__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(),
                value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit clearGestationPeriodAtExposure() {
        fullViewEditComponent.clearValueToInputField(UiSheetLabelsFromSnowflake_D_L.GESTATION_PERIOD_AT_EXPOSURE__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel());

        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyTimeBetweenFirstDosePrimaryEventUnitPickList(List<String> expectedValues) {
        List<String> actualValues = fullViewEditComponent.getPickListValues(UIStrings.TIME_BETWEEN_FIRST_DOSE_PRIMARY_EVENT_UNIT)
                .stream().sorted().collect(Collectors.toList());
        Assert.assertEquals(expectedValues,actualValues);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyTimeBetweenLastDosePrimaryEventUnitPickList(List<String> expectedValues) {
        List<String> actualValues = fullViewEditComponent.getPickListValues(UIStrings.TIME_BETWEEN_LAST_DOSE_PRIMARY_EVENT_UNIT)
                .stream().sorted().collect(Collectors.toList());
        Assert.assertEquals(expectedValues,actualValues);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyGestationPeriodExposureUnitPickList(List<String> expectedValues) {
        List<String> actualValues = fullViewEditComponent.getPickListValues(UIStrings.GESTATION_PERIOD_AT_EXPOSURE_UNIT)
                .stream().sorted().collect(Collectors.toList());
        Assert.assertEquals(expectedValues,actualValues);
        return UnifiedPageFactory.getProductFullViewEdit();
    }


    @Override
    public IProductFullViewEdit verifyProductAdministrationSectionFieldType(String label, String value) {
        String actualLength = fullViewEditComponent.getFieldTextInputMode(label);
        Assert.assertEquals(value,actualLength,
                "Length is not matched -->  "+actualLength);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyProductAdministrationSectionLabel(String label) {
        fullViewEditComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyTypeofReportableEventLabel() {
        fullViewEditComponent.checkIfFieldIsVisible(UIStrings.TYPE_OF_REPORTABLE_EVENT);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyTypeofReportableEventValues(List<String> expectedValues) {

        List<String> actualValues = $$x("//*[text()='"+UIStrings.TYPE_OF_REPORTABLE_EVENT+"']/following::ul[1]//li //span[@title]")
                .stream().map(e->e.getAttribute("textContent")).collect(Collectors.toList());
        Assert.assertTrue(actualValues.containsAll(expectedValues));

        return UnifiedPageFactory.getProductFullViewEdit();
    }


    @Override
    public IProductFullViewEdit selectTypeofReportableEvent(String values) {

        $x("//*[text()='"+UIStrings.TYPE_OF_REPORTABLE_EVENT+"']/following::ul[1]//li //span[@title='"+values+"']")
                .shouldBe(exist,Duration.ofSeconds(20)).execute(jsClick());

        typeOfReportableEventSelectionButton.shouldBe(visible,Duration.ofSeconds(20)).execute(jsClick());

        return UnifiedPageFactory.getProductFullViewEdit();
    }



    @Override
    public IProductFullViewEdit setProductType(String productType) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(LocalizationUtils.translate(ProductFields.CALCULATED_PRODUCT_TYPE.getLabel())));
        fullViewEditComponent.setValueToComboBoxField(LocalizationUtils.translate(ProductFields.CALCULATED_PRODUCT_TYPE.getLabel()), productType);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit actionTaken(String value) {
        JavaScriptFunction.waitForPageLoad();
        SelenideElement element = $x("//*[text()='Action Taken']/ancestor::lightning-input/div/input");
        element.setValue(value);
        actions().pause(500).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit drugAuthorizationCountry(String value) {
        JavaScriptFunction.waitForPageLoad();
        SelenideElement element = $x("//*[text()='Drug Authorization Country']/ancestor::lightning-input/div/input");
        element.setValue(value);
        actions().pause(500).sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit setDose(String dose, String doseUnit) {
        getCaseProcessingComponents(parent, this).selectItem(parent, "Dose", dose, doseUnit);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit clearTimeBwFirstDoseUnit() {
        TimeBwFirstDoseUnit.shouldBe(visible, Duration.ofSeconds(5)).clear();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit enterFirstDose(String firstDose) {
        this.firstDose.shouldBe(visible).setValue(firstDose);
        waitABit(TimeUtils.TIMEOUT_M);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit enterLastDose(String lastDose) {
        this.lastDose.shouldBe(visible).setValue(lastDose);
        waitABit(TimeUtils.TIMEOUT_M);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit clearFirstDose() {
        firstDose.shouldBe(visible, TimeUtils.TIMEOUT_XL).clear();
        waitABit();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit clearLastDose() {
        lastDose.shouldBe(visible, Duration.ofSeconds(5)).clear();
        waitABit();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyFirstDoseErrorMessage(String expectedErrorMessage) {
        Assert.assertEquals(fullViewEditComponent.getFieldErrorMessage(UiSheetLabelsFromSnowflake_D_L.FIRST_DOSE__DRUG_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel()), expectedErrorMessage, "Error message for First Dose does not match");
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit clearCumulativeUnit() {
        CumulativeUnit.shouldBe(visible, Duration.ofSeconds(5)).clear();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit clearTimeBwLastDoseUnit() {
        TimeBwLastDoseUnit.shouldBe(visible, Duration.ofSeconds(5)).clear();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit enterDose(String Dose) {
        dosageDose.shouldBe(visible).setValue(Dose);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit enterDoseStartDate(String DoseStartDate) {
        dosageStartDate.shouldBe(visible).setValue(DoseStartDate);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit enterDoseEndDate(String DoseEndDate) {
        dosageEndDate.shouldBe(visible).setValue(DoseEndDate);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override

    public IProductFullViewEdit clickOnEditButton() {
        fullViewEditComponent.clickButton(UIStrings.EDIT);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    public IProductFullViewEdit selectFormulationNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Formulation", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Formulation", nfValue);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit selectLastDoseNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("Last_Dose", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("Last_Dose", nfValue);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit selectFirstDoseNFValue(String nfValue) {
        getCaseProcessingComponents(parent, this).nullFlavorToggleOnOff("First_Dose", "On");
        getCaseProcessingComponents(parent, this).selectNullFlavorOptions("First_Dose", nfValue);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit setProductNameAsReported(String productNameAsReported) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel()), TimeUtils.TIMEOUT_XXXL);
        fullViewEditComponent.setValueToInputField(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel(), productNameAsReported);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit setConcentration(String concentration) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_A_C.CONCENTRATION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), TimeUtils.TIMEOUT_XL);
        fullViewEditComponent.setValueToInputField(UiSheetLabelsFromSnowflake_A_C.CONCENTRATION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), concentration);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit selectConcentrationUnit(String concentrationUnit) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_A_C.CONCENTRATION_UNIT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), TimeUtils.TIMEOUT_XL);
        fullViewEditComponent.setValueToComboBoxField(UiSheetLabelsFromSnowflake_A_C.CONCENTRATION_UNIT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), concentrationUnit);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit selectFormulation(String formulation) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_D_L.FORMULATION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), TimeUtils.TIMEOUT_XL);
        fullViewEditComponent.fillAndSelectInputField(UiSheetLabelsFromSnowflake_D_L.FORMULATION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), formulation);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit setCountryWhereDrugWasObtained(String countryWhereDrugWasObtained) {
        fullViewEditComponent.fillAndSelectInputField(LocalizationUtils.translate(ProductFields.COUNTRY_WHERE_DRUG_WAS_OBTAINED_ID.getLabel()), countryWhereDrugWasObtained);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit setDrugAuthorizationCountry(String drugAuthorizationCountry) {
        fullViewEditComponent.fillAndSelectInputField(LocalizationUtils.translate(ProductFields.DRUG_AUTHORIZATION_COUNTRY_ID.getLabel()), drugAuthorizationCountry);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public ICPDBrowserOverlay clickCPDBrowserIcon() {
        cpdBrowserIcon.shouldBe(exist, TimeUtils.TIMEOUT_XXL).execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getCPDBrowserOverlay();
    }

    @Override
    public ICPJDrugBrowserOverlay clickJDrugBrowserIcon() {
        jdrugBrowserIcon.shouldBe(enabled, TimeUtils.TIMEOUT_XXL).execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getJDrugBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay clickWhoDrugBrowserIcon() {
        whoDrugBrowserIcon.shouldBe(enabled, TimeUtils.TIMEOUT_XXL).execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getWhoDrugBrowserOverlay();
    }

    @Override
    public ICaseDetails clickSave() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IProductFullView clickSaveButtonFullViewEdit() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getProductFullView();
    }

    @Override
    public ICaseDetails clickCancel() {
        fullViewEditComponent.clickOnCancelButton();
        return UnifiedPageFactory.getCaseDetailsPage();
    }

    @Override
    public IProductFullViewEdit enterEmailAddress(String section, String emailAddress) {
        $x("//*[text()='" + section + "']/ancestor::div[1] //*[text()='" + LocalizationUtils.translate(UIStrings.EMAIL_ADDRESS) + "']/parent::*//input").
                shouldBe(visible, Duration.ofSeconds(30)).setValue(emailAddress).sendKeys(Keys.TAB);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit setNonEvaluationJustificationLabel(String value) {
        fullViewEditComponent.setValueToInputField(UIStrings.NON_EVALUATION_JUSTIFICATION, value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyLabelContactName() {
        fullViewEditComponent.checkIfFieldIsVisible(UiSheetLabelsFromSnowflake_A_C.CONTACT_NAME__DEVICE__MANUFACTURER_DETAILS.getLocalizedLabel());
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit verifyContactFieldMaxLength(String value) {
        String actualLength = fullViewEditComponent.getFieldTextMaxLength(UiSheetLabelsFromSnowflake_A_C.CONTACT_NAME__DEVICE__MANUFACTURER_DETAILS.getLocalizedLabel());
        Assert.assertEquals(value,actualLength,"Acutal Max length is not getting matched --> "+actualLength);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit setContactNameValue(String value) {
       fullViewEditComponent.setValueToInputField(UiSheetLabelsFromSnowflake_A_C.CONTACT_NAME__DEVICE__MANUFACTURER_DETAILS.getLocalizedLabel(),value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit verifyMaxLengthForNonEvaluationJustification(String value) {
        String actualLength = fullViewEditComponent.getFieldTextMaxLength(UIStrings.NON_EVALUATION_JUSTIFICATION);
        Assert.assertEquals(value,actualLength,
                "Length is not matched -->  "+actualLength);

        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyEmailAddressDVC(String section, String warning, String DVCMessage) {
        ExtentTest extentTest = ExtentTestManager.getTest().createNode(UIStrings.EMAIL_ADDRESS + " >> Verifying DVC Rule :");
        SelenideElement dvcRuleEle =
                $x("//*[text()='" + section + "']/ancestor::div[1] //div[contains(@class,'business_" + warning + "')]//li[text()='" + DVCMessage + "']");

        if (dvcRuleEle.shouldBe(visible, Duration.ofSeconds(30)).
                scrollIntoView("{behavior: \"auto\", block: \"center\", inline: \"center\"}")
                .exists()) {
        } else {
            Assert.fail(UIStrings.EMAIL_ADDRESS + " >> DVC Rule :" + DVCMessage + " >> Failed");
        }

        return UnifiedPageFactory.getProductFullViewEdit();
    }


    @Override
    public IProductFullViewEdit selectProductIndicator(String productIndicator) {
        fullViewEditComponent.setValueToComboBoxField(LocalizationUtils.translate(ProductFields.PRODUCT_INDICATOR.getLabel()), productIndicator);
        waitForHTML(); waitABit();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit selectDeviceAvailableForEvaluation(String value) {
        fullViewEditComponent.setValueToComboBoxField(LocalizationUtils.translate(UIStrings.DEVICE_AVAILABLE_FOR_EVALUATION), value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit selectProductType(String productType) {
//        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(LocalizationUtils.translate(ProductFields.CALCULATED_PRODUCT_TYPE.getLabel())), TimeUtils.TIMEOUT_XL);
//        fullViewEditComponent.setValueToComboBoxField(LocalizationUtils.translate(ProductFields.CALCULATED_PRODUCT_TYPE.getLabel()), productType);
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(LocalizationUtils.translate(UIStrings.PRODUCT_TYPE)), TimeUtils.TIMEOUT_XL);
        fullViewEditComponent.setValueToComboBoxField(LocalizationUtils.translate(UIStrings.PRODUCT_TYPE), productType);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public ICPJDrugBrowserOverlay pressEnterButtonOnProductNameAsReportedField() {
        productNameAsReported_Txt
                .shouldBe(visible, TimeUtils.TIMEOUT_XL)
                .shouldBe(enabled, TimeUtils.TIMEOUT_XL)
                .pressEnter();
        return UnifiedPageFactory.getJDrugBrowserOverlay();
    }

    @Override
    public IProductFullViewEdit verifyProductName(String productName) {
        TimeUtils.tryWaitUntil(() -> productName.equals(fullViewEditComponent.getFieldInputText(UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), productName);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyGenericName(String genericName) {
        TimeUtils.tryWaitUntil(() -> genericName.equals(fullViewEditComponent.getFieldTextAreaText(UiSheetLabelsFromSnowflake_D_L.GENERIC_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldTextAreaText(UiSheetLabelsFromSnowflake_D_L.GENERIC_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel()), genericName);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyClinicalName(String clinicalName) {
        TimeUtils.tryWaitUntil(() -> clinicalName.equals(fullViewEditComponent.getFieldInputText(ProductFields.CLINICAL_NAME.getLabel())));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(ProductFields.CLINICAL_NAME.getLabel()), clinicalName);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyDrugAuthorization(String drugAuthorizationCountry) {
        TimeUtils.tryWaitUntil(() -> drugAuthorizationCountry.equals(fullViewEditComponent.getFieldTextAreaText(LocalizationUtils.translate(ProductFields.DRUG_AUTHORIZATION_COUNTRY_ID.getLabel()))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.DRUG_AUTHORIZATION_COUNTRY_ID.getLabel())), drugAuthorizationCountry);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyProductIndication(String productIndication) {
        TimeUtils.tryWaitUntil(() -> productIndication.equals(fullViewEditComponent.getFieldTextAreaText(LocalizationUtils.translate(ProductFields.PRODUCT_INDICATOR.getLabel()))));
        Assert.assertEquals(fullViewEditComponent.getTextFromButtonField(LocalizationUtils.translate(ProductFields.PRODUCT_INDICATOR.getLabel())), productIndication);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyProductIdentifier(String productIdentifier) {
        TimeUtils.tryWaitUntil(() -> productIdentifier.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.PRODUCT_IDENTIFIER.getLabel()))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.PRODUCT_IDENTIFIER.getLabel())), productIdentifier);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyProductType(String productType) {
        TimeUtils.tryWaitUntil(() -> productType.equals(fullViewEditComponent.getTextFromButtonField(LocalizationUtils.translate(ProductFields.CALCULATED_PRODUCT_TYPE.getLabel()))));
        Assert.assertEquals(fullViewEditComponent.getTextFromButtonField(LocalizationUtils.translate(ProductFields.CALCULATED_PRODUCT_TYPE.getLabel())), productType);
        return UnifiedPageFactory.getProductFullViewEdit();
    }


    @Override
    public IProductFullViewEdit verifyVaccinationFacility(List<String> expectedValues) {

        List<String> actualValues = fullViewEditComponent.getComboListValue(UIStrings.VACCINATION_FACILITY);
        Assert.assertEquals(expectedValues,actualValues);

         return UnifiedPageFactory.getProductFullViewEdit();
    }  @Override
    public IProductFullViewEdit selectVaccinationFacility(String value) {

        fullViewEditComponent.fillAndSelectInputField(UIStrings.VACCINATION_FACILITY,value);

         return UnifiedPageFactory.getProductFullViewEdit();
    }



    @Override
    public IProductFullViewEdit verifyVaccinationFacilityType(List<String> expectedValues) {

        List<String> actualValues = fullViewEditComponent.getPickListValues(UIStrings.VACCINATION_FACILITY_TYPE)
                .stream().sorted().collect(Collectors.toList());
        Assert.assertEquals(expectedValues,actualValues);

        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit verifyDeviceReportType(List<String> expectedValues) {

        List<String> actualValues = fullViewEditComponent.getPickListValues(UIStrings.DEVICE_REPORT_TYPE);
        Assert.assertEquals(expectedValues,actualValues);

        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit verifyAvailabilityDeviceForEvaluationValues(List<String> expectedValues) {

        List<String> actualValues = fullViewEditComponent.getPickListValues(UIStrings.AVAILABILITY_OF_DEVICE_FOR_EVALUATION);
        Assert.assertEquals(expectedValues,actualValues);

        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit verifyClassificationOfIncident(List<String> expectedValues) {

        List<String> actualValues = fullViewEditComponent.getPickListValues(UIStrings.CLASSIFICATION_OF_INCIDENT);
        Assert.assertEquals(expectedValues,actualValues);

        return UnifiedPageFactory.getProductFullViewEdit();
    }


  @Override
  public IProductFullViewEdit verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue)
  {
      fullViewEditComponent.turnNFToggleOn(label);
      List<String> actual = fullViewEditComponent.getPickListValues(label.concat(UIStrings.NULL_FLAVOR_PREFIX));
      Assert.assertEquals(actual,nfValues);
      fullViewEditComponent.setValueToComboBoxField(label.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);
      return UnifiedPageFactory.getProductFullViewEdit();

  }


    @Override
    public IProductFullViewEdit selectVaccinationFacilityType(String value) {

        getCaseProcessingComponents(parent,UIStrings.VACCINATION_FACILITY_TYPE, this).selectPickList(value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyMilitaryFlag(List<String> expectedValues) {

        List<String> actualValues = fullViewEditComponent.getPickListValues(UIStrings.MILITARY_FLAG);
        Assert.assertEquals(expectedValues,actualValues);

         return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit selectMilitaryFlag(String value) {

        getCaseProcessingComponents(parent,UIStrings.MILITARY_FLAG, this).selectPickList(value);

        return UnifiedPageFactory.getProductFullViewEdit();
    }


    @Override
    public IProductFullViewEdit verifyConcentrationUnit(String concentrationUnit) {
        TimeUtils.tryWaitUntil(() -> concentrationUnit.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.CONCENTRATION_UNIT_ID.getLabel()))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.CONCENTRATION_UNIT_ID.getLabel())), concentrationUnit);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyCountryWhereDrugWasObtained(String countryWhereDrugWasObtained) {
        TimeUtils.tryWaitUntil(() -> countryWhereDrugWasObtained.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.COUNTRY_WHERE_DRUG_WAS_OBTAINED_ID.getLabel()))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.COUNTRY_WHERE_DRUG_WAS_OBTAINED_ID.getLabel())), countryWhereDrugWasObtained);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyMarketAuthorizationHolder(String marketAuthorizationHolder) {
        TimeUtils.tryWaitUntil(() -> marketAuthorizationHolder.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.MARKET_AUTHORIZATION_HOLDER.getLabel()))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.MARKET_AUTHORIZATION_HOLDER.getLabel())), marketAuthorizationHolder);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyLicenseName(String licenseName) {
        TimeUtils.tryWaitUntil(() -> licenseName.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.LICENSE_NAME.getLabel()))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.LICENSE_NAME.getLabel())), licenseName);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyApprovalName(String licenseName) {
        TimeUtils.tryWaitUntil(() -> licenseName.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(UIStrings.APPROVAL_NAME))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(UIStrings.APPROVAL_NAME)), licenseName);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit clickAdditionalInfoSection() {
        additionalInfBtn.shouldBe(visible).click(ClickOptions.usingJavaScript());
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyFormulation(String formulation) {
        TimeUtils.tryWaitUntil(() -> formulation.equals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.FORMULATION_ID.getLabel()))));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.FORMULATION_ID.getLabel())), formulation);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit expandAdditionalInformationSection() {
        additionalInformationExpandButton.scrollTo().shouldBe(exist, TimeUtils.TIMEOUT_XL).shouldBe(enabled).execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit setExpirationDate(String date) {
        return setDate(expiration_date, date);
    }

    @Override
    public IProductFullViewEdit setImplantationDate(String date) {
        return setDate(implantation_date, date);
    }

    @Override
    public IProductFullViewEdit setExplantationDate(String date) {
        return setDate(explantation_date, date);
    }

    @Override
    public IProductFullViewEdit setDateReturnedToManufacturingDate(String date) {
        return setDate(date_returned_to_manufacturer, date);
    }

    @Override
    public IProductFullViewEdit setDeviceManufacturedDate(String date) {
        return setDate(device_manufactured_date, date);
    }

    @Override
    public IProductFullViewEdit setDatereceivedbyManufacturer(String date) {
        return setDate(date_received_by_manufacturer, date);
    }

    @Override
    public IProductFullViewEdit selectDeviceReportTypePickList(String value) {

        getCaseProcessingComponents(parent,UIStrings.DEVICE_REPORT_TYPE,this).selectPickList(value);

        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit checkWasTheDeviceLabeledSterileCheckBox(boolean status) {

fullViewEditComponent.setValueToCheckboxField(UIStrings.WAS_THE_DEVICE_LABELED_STERILE,status);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit selectAvailabilityDeviceForEvaluationPickList(String value) {

        getCaseProcessingComponents(parent,UIStrings.AVAILABILITY_OF_DEVICE_FOR_EVALUATION,this).selectPickList(value);

        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit selectClassificationOfIncidentPickList(String value) {

        getCaseProcessingComponents(parent,UIStrings.CLASSIFICATION_OF_INCIDENT,this).selectPickList(value);

        return UnifiedPageFactory.getProductFullViewEdit();
    }


    @Override
    public IProductFullViewEdit verifyDrugTakenBeyondExpiryDateLabel(String label) {
        fullViewEditComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getProductFullViewEdit();
    }


    @Override
    public IProductFullViewEdit verifyCounterfeitLabel(String label) {
        fullViewEditComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyBestDoctorLabel(String label) {
        fullViewEditComponent.checkIfFieldIsVisible(label);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
 @Override
    public IProductFullViewEdit verifyProcodeLabel() {
        fullViewEditComponent.checkIfFieldIsVisible(UIStrings.PROCODE);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
 @Override
    public IProductFullViewEdit verifyWasTheDeviceLabeledSterileLabel() {
        fullViewEditComponent.checkIfFieldIsVisible(UIStrings.WAS_THE_DEVICE_LABELED_STERILE);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
 @Override
    public IProductFullViewEdit verifyAvailabilityDeviceForEvaluationLabel() {
        fullViewEditComponent.checkIfFieldIsVisible(UIStrings.AVAILABILITY_OF_DEVICE_FOR_EVALUATION);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
 @Override
    public IProductFullViewEdit verifyNonEvaluationJustificationLabelAndFieldIsDisabled() {

     nonEvaluationJustification.shouldBe(disabled,Duration.ofSeconds(25));

     return UnifiedPageFactory.getProductFullViewEdit();
    }
 @Override
    public IProductFullViewEdit verifyFormulationEDQMLabelAndFieldIsDisabled() {

     formulationEDQM.shouldBe(disabled,Duration.ofSeconds(25))
             .scrollIntoView(false);

     return UnifiedPageFactory.getProductFullViewEdit();
    }
 @Override
    public IProductFullViewEdit verifyNonEvaluationJustificationLabelAndFieldIsEnabled() {

        nonEvaluationJustification.shouldBe(enabled,Duration.ofSeconds(25));

        return UnifiedPageFactory.getProductFullViewEdit();
    }
 @Override
    public IProductFullViewEdit verifyDeviceReportTypeLabel() {
        fullViewEditComponent.checkIfFieldIsVisible(UIStrings.DEVICE_REPORT_TYPE);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
 @Override
    public IProductFullViewEdit verifyClassificationOfIncidentLabel() {
        fullViewEditComponent.checkIfFieldIsVisible(UIStrings.CLASSIFICATION_OF_INCIDENT);
        return UnifiedPageFactory.getProductFullViewEdit();
    }


    @Override
    public IProductFullViewEdit verifyDATEErrorMessage(String dvcMessage) {

        $x("//*[text()='" + dvcMessage + "']")
                .shouldBe(visible, Duration.ofSeconds(25))
                .scrollIntoView(INLINE_CENTER)
                .exists();

        return UnifiedPageFactory.getProductFullViewEdit();
    }


    @Override
    public IProductFullViewEdit setDate(SelenideElement element, String date) {
        element.shouldBe(visible, Duration.ofSeconds(20)).scrollIntoView(true).clear();
        element.setValue(date).sendKeys(Keys.TAB);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyJDrugCode(String jDrugCode) {
        TimeUtils.tryWaitUntil(() -> jDrugCode.equals(fullViewEditComponent.getFieldInputText(ProductFields.JDRUG_CODE)));
        Assert.assertEquals(fullViewEditComponent.getFieldInputText(ProductFields.JDRUG_CODE), jDrugCode);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit setValueAndPressEnterProductNameAsReported(String productNameAsReported) {
        fullViewEditComponent.setValueToInputFieldAndPressEnter(LocalizationUtils.translate(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel()), productNameAsReported);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyEncodedSuccessfullyMessage() {
        encodeSuccessMessage.shouldBe(exist, TimeUtils.TIMEOUT_XXL);
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(LocalizationUtils.translate(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel())) == true);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit verifySectionIsVisible(String section) {
        Assert.assertTrue(fullViewEditComponent.checkIfSectionIsPresent(section));
        JavaScriptFunction.waitForHTML(); waitABit();
        Selenide.sleep(5000);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyLabelsUnderSection(String section,List<String> labels) {
        Assert.assertEquals(fullViewEditComponent.getLabelsFromSection(section),labels);
        return UnifiedPageFactory.getProductFullViewEdit();
    }
 @Override
    public IProductFullViewEdit verifyLabelsNotPresentUnderSection(String section, List<String> labels) {
        waitForPageLoadNew();
        Assert.assertFalse(fullViewEditComponent.getLabelsFromSection(section).containsAll(labels));
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit verifyFieldTextUnderSectionForExpandedSection(String subsection, String fieldLabel, String fieldText) {
        $x("//div[@class='slds-section slds-is-open'][.//span[text()='" + subsection + "']]//*[./*[contains(@class,'label') and text()='" + fieldLabel + "']]//lightning-formatted-text").shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldHave(text(fieldText));
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit setProductNameAsReportedPressEnterAndVerifyEncodingMessage(String productNameAsReported) {
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.checkIfFieldIsVisible(LocalizationUtils.translate(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel())), TimeUtils.TIMEOUT_XXXL);
        setValueAndPressEnterProductNameAsReported(productNameAsReported)
                .verifyEncodedSuccessfullyMessage();
        TimeUtils.tryWaitUntil(() -> fullViewEditComponent.getFieldInputText(LocalizationUtils.translate(ProductFields.PRODUCT_NAME_AS_REPORTED_EN.getLabel())).equals(productNameAsReported));
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit setActionTaken(String actionTaken) {
        fullViewEditComponent.fillAndSelectInputField(UiSheetLabelsFromSnowflake_A_C.ACTION_TAKEN__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), actionTaken);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit setNdcOrUniqueId(String value) {
        fullViewEditComponent.setValueToInputField(UiSheetLabelsFromSnowflake_M_Z.NDC_NUMBER_OR_UNIQUE_ID__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit waitUntilDisplayed() {
        TimeUtils.tryWaitUntil(() -> cpdBrowserIcon.isDisplayed(), TimeUtils.TIMEOUT_XL);
        waitABit();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit fillProductFields(ProductComponentModel product) {
        waitUntilDisplayed();
        if (Objects.nonNull(product.getProductNameAsReported())) {
            setProductNameAsReported(product.getProductNameAsReported());
        }
        if (Objects.nonNull(product.getConcentration())) {
            setConcentration(product.getConcentration());
        }
        if (Objects.nonNull(product.getConcentrationUnit())) {
            selectConcentrationUnit(product.getConcentrationUnit());
        }
        if (Objects.nonNull(product.getFormulation())) {
            selectFormulation(product.getFormulation());
        }
        if (Objects.nonNull(product.getFirstDose())) {
            clearFirstDose();
            enterFirstDose(StringUtilInternal.prepareStringForDateInput(product.getFirstDose()));
        }
        if (Objects.nonNull(product.getLastDose())) {
            clearLastDose();
            enterLastDose(StringUtilInternal.prepareStringForDateInput(product.getLastDose()));
        }
        if (Objects.nonNull(product.getBestDoctor())) {
            fillBestDoctor(product.getBestDoctor());
        }
        if (Objects.nonNull(product.getVaccinationFacility())) {
            fillVaccinationFacility(product.getVaccinationFacility());
        }
        if (Objects.nonNull(product.getVaccinationFacilityType())) {
            selectVaccinationFacilityType(product.getVaccinationFacilityType());
        }
        if (Objects.nonNull(product.getMilitaryFlag())) {
            selectMilitaryFlag(product.getMilitaryFlag());
        }
        if (Objects.nonNull(product.getNamePartInventedName())) {
            selectMilitaryFlag(product.getNamePartInventedName());
        }
        if (Objects.nonNull(product.getBatchLotNumberNF())) {
            selectNFValues(product.getLabel(),product.getBatchLotNumberNF());
        }
        waitABit();
        return UnifiedPageFactory.getProductFullViewEdit();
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
    public IProductFullViewEdit fillBestDoctor(String expectedValue) {
        bestDoctor.shouldBe(visible, TimeUtils.TIMEOUT_L).clear();
        bestDoctor.setValue(expectedValue);
        SeleniumUtils.selectFirstItemFromDropDown();
        return UnifiedPageFactory.getProductFullViewEdit();
    }
    @Override
    public IProductFullViewEdit fillVaccinationFacility(String expectedValue) {
        vaccinationFacility.shouldBe(visible, TimeUtils.TIMEOUT_L).clear();
        vaccinationFacility.setValue(expectedValue);
        SeleniumUtils.selectFirstItemFromDropDown();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit clickSaveAndNew() {
        fullViewEditComponent.clickSaveAndNew();
        JavaScriptFunction.waitForHTML();
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit selectDeviceReportType(String value) {
        getLightingCombobox(productNewEditParent, UIStrings.REPORT_TYPE,this).selectItem(value);
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit closeErrorMessage() {
        SelenideElement closeButton = $x("//button[text()='Close']");
        closeButton.shouldBe(visible).execute(jsClick());
        return UnifiedPageFactory.getProductFullViewEdit();
    }

    @Override
    public IProductFullViewEdit selectNFValues(String label, String nfValue) {
        fullViewEditComponent.turnNFToggleOn(label);
        fullViewEditComponent.setValueToSelectField(label.concat(UIStrings.NULL_FLAVOR_PREFIX), nfValue);
        return UnifiedPageFactory.getProductFullViewEdit();

    }
}