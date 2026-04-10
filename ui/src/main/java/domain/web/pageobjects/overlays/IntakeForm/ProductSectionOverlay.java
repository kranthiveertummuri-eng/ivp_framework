package domain.web.pageobjects.overlays.IntakeForm;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import data.SystemProperties;
import data.sobjectfields.ProductFields;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.FullViewEditComponent;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICPDBrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;
import org.openqa.selenium.Keys;
import utils.JavaScriptFunction;
import utils.TimeUtils;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getCaseProcessingComponents;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getLightingCombobox;
import static utils.JavaScriptFunction.*;

public class ProductSectionOverlay implements IProductSectionOverlay {
    int timeout = 50;
    SelenideElement modalParent = $x(".//*[contains(@class,'modal-body scrollable')]");
    //SelenideElement modalParent = $x("//div[@class='modal-container slds-modal__container']");
    SelenideElement modalParentVaccineSubsection = $("class.modal-container.slds-modal__container");
    //Product Modal Locators
    SelenideElement productNameAsReported_Txt = modalParent.$$("lightning-input").find(text("Product Name As Reported")).parent().$x(".//input");
    SelenideElement countryWhereDrugWasObtained_Txt = modalParent.$$("lightning-input").find(text("Country where Drug was obtained")).parent().$x(".//input");
    SelenideElement drugAuthorizationCountry_Txt = modalParent.$$("lightning-input").find(text("Drug Authorization Country")).parent().$x(".//input");
    SelenideElement concentration_Txt = modalParent.$$("lightning-input").find(exactText("Concentration")).parent().$x(".//input");
    SelenideElement contactNameTxt = modalParent.$$("lightning-input").find(exactText(UiSheetLabelsFromSnowflake_A_C.CONTACT_NAME__DEVICE__MANUFACTURER_DETAILS.getLocalizedLabel())).parent().$x(".//input");
    SelenideElement infusionDrugCheckbox = modalParent.$x(".//span[text()='"+ UiSheetLabelsFromSnowflake_D_L.INFUSION_DRUG__DRUG_VACCINE__PRODUCT_INFORMATION.getLocalizedLabel()+"']//following::input[1]");
    SelenideElement concentrationUnit_Txt = $x(".//input[@name='" + SystemProperties.CORE_PACKAGE + "__Concentration_Strength_Unit__c']");
    SelenideElement formulation_Txt = modalParent.$$("lightning-input").find(exactText("Formulation")).parent().$x(".//input");
    SelenideElement actionTaken_Txt = modalParent.$$("lightning-input").find(exactText("Action Taken")).parent().$x(".//input");
    SelenideElement firstDose_Txt = modalParent.$x(".//input[contains(@name,'First_Dose__c')]");
    SelenideElement firstDoseNullFlavor = $x(".//input[contains(@name,'First_Dose')]//ancestor::div[contains(@class,'PartialDate')]//child::div[@class='customShow'][2]//child::input[contains(@name,'NF_Toggle')]");
    SelenideElement lastDoseNullFlavor = $x(".//input[contains(@name,'Last_Dose')]//ancestor::div[contains(@class,'PartialDate')]//child::div[@class='customShow'][2]//child::input[contains(@name,'NF_Toggle')]");
    SelenideElement lastDose_Txt = modalParent.$x(".//input[contains(@name,'Last_Dose__c')]");
    SelenideElement cumulativeDosage_Txt = modalParent.$x(".//input[contains(@name,'Cumulative_Dose__c')]");
    SelenideElement cumulativeDosageUnit_Txt = modalParent.$x(".//input[contains(@name,'Cumulative_Dose_Unit')]");
    SelenideElement productName_Txt = modalParent.$x(".//input[contains(@name,'Name_As_Reported_EN')]");
    SelenideElement genericName_Txt = modalParent.$$("label").find(exactText("Generic Name")).parent().$x(".//textarea");
    SelenideElement cpdBrowserLaunchBtn = modalParent.$x(".//button[@title='Company Product Browser']");
    SelenideElement whoDrugBrowserLaunchBtn = modalParent.$x(".//button[@title='WHODrug Browser']");
    SelenideElement saveButton = $x("//button[text()='Save']");
    SelenideElement cancelButton = modalParent.$x(".//button[text()='Cancel']");
    SelenideElement devicedetails = modalParent.$x(".//span[text()='Device Details']");
    SelenideElement manufacturerdetails = modalParent.$x(".//span[text()='Manufacturer Details']");
    SelenideElement initialreporter = modalParent.$x(".//span[text()='Initial Reporter']");
    SelenideElement investigatorsitedetails = modalParent.$x(".//span[text()='Investigator Site Details']");
    SelenideElement investigatorcontactdetails = modalParent.$x(".//span[text()='Investigator Contact Details']");
    SelenideElement investigationnumbers = modalParent.$x(".//span[text()='Investigation Numbers']");
    SelenideElement investigationdetails = modalParent.$x(".//span[text()='Investigation Details']");
    SelenideElement productindicator = modalParent.$x(".//label[text()='Product Indicator']");
    SelenideElement productidentifier = modalParent.$x(".//label[text()='Product Identifier']");
    SelenideElement producttype = modalParent.$x(".//label[text()='Product Type']");
    SelenideElement productnameasreported = modalParent.$x(".//label[text()='Product Name As Reported']");
    SelenideElement productNameAsReported_TxtDEVA = modalParent.$x(".//input[@name='DIVPBASE__Product_Name_As_Reported_EN__c']");
    SelenideElement productname = modalParent.$x(".//label[text()='Product Name']");
    SelenideElement brandname = modalParent.$x(".//label[text()='Brand Name']");
    SelenideElement genericname = modalParent.$x(".//label[text()='Generic Name']");
    SelenideElement typeofdevice = modalParent.$x(".//label[text()='Type of Device']");
    SelenideElement modelnumber = modalParent.$x(".//label[text()='Model Number']");
    SelenideElement batchlotnumber = modalParent.$x(".//label[text()='Batch / Lot Number']");
    SelenideElement catalognumber = modalParent.$x(".//label[text()='Catalog Number']");
    SelenideElement expirationdate = modalParent.$x(".//label[text()='Expiration Date']");
    SelenideElement serialnumber = modalParent.$x(".//label[text()='Serial Number']");
    SelenideElement uniqueidentifier = modalParent.$x(".//label[text()='Unique Identifier (UDI) #']");
    SelenideElement operatorofdevice = modalParent.$x(".//label[text()='Operator of Device']");
    SelenideElement otheroperator = modalParent.$x(".//label[text()='Other Operator']");
    SelenideElement implantationdate = modalParent.$x(".//label[text()='Implantation Date']");
    SelenideElement explantationdate = modalParent.$x(".//label[text()='Explantation Date']");
    SelenideElement reprocessedsingleusedevice = modalParent.$x(".//span[text()='Reprocessed Single-Use Device?']");
    SelenideElement deviceavailableforevaluation = modalParent.$x(".//label[text()='Device available for evaluation?']");
    SelenideElement deviceservicedbythirdparty = modalParent.$x(".//label[text()='Device Serviced by Third Party?']");
    SelenideElement gestationperiodatexposure = modalParent.$x(".//label[text()='Gestation Period at Exposure']");
    SelenideElement gestationunit = modalParent.$x(".//label[text()='Gestation Period At Exposure']//following::label[text()='Unit'][1]");
    SelenideElement approximateageofdevice = modalParent.$x(".//label[text()='Approximate Age of Device']");
    SelenideElement deviceunit = modalParent.$x(".//label[text()='Approximate Age of Device']//following::label[text()='Unit'][1]");
    SelenideElement locationWhereEventOccurred = modalParent.$x(".//label[text()='Location where Event Occurred']");
    SelenideElement devicesoftwareversion = modalParent.$x(".//label[text()='Device Software Version']");
    SelenideElement manufacturername = modalParent.$x(".//label[text()='Manufacturer Name']");
    SelenideElement manufacturerstreetaddress1 = modalParent.$x("(.//label[text()='Street Address'])[1]");
    SelenideElement manufacturerstreetaddress1TextBox = modalParent.$x("(.//label[text()='Street Address'])[1]/..//input");
    SelenideElement manufacturerstreetaddress2 = modalParent.$x("(.//label[text()='Street Address'])[2]");
    SelenideElement manufacturerstreetaddress2TextBox = modalParent.$x("(.//label[text()='Street Address'])[2]/..//input");
    SelenideElement manufacturercity = modalParent.$x("(.//label[text()='City'])[1]");
    SelenideElement manufacturerpostalcode = modalParent.$x("(.//label[text()='Postal Code'])[1]");
    SelenideElement manufacturercountry = modalParent.$x("(.//label[text()='Country'])[1]");
    SelenideElement manufacturerstateorprovince = modalParent.$x("(.//label[text()='State or Province'])[1]");
    SelenideElement manufacturerphonenumber = modalParent.$x("(.//label[text()='Phone Number'])[1]");
    SelenideElement manufacturerfaxnumber = modalParent.$x("(.//label[text()='Fax Number'])[1]");
    SelenideElement manufactureremailaddress = modalParent.$x("(.//label[text()='Email Address'])[1]");
    SelenideElement initialreporterfordevices = modalParent.$x(".//label[text()='Initial Reporter for Devices']");
    SelenideElement investigatorsitename1 = modalParent.$x("(.//label[text()='Site Name'])[1]");
    SelenideElement investigatorsitename1TextBox = modalParent.$x(".//span[text()= 'Investigator Site Details']/parent::h3/parent::div//label[text()='Site Name']/../div/input");
    SelenideElement investigatorstreetaddress1 = modalParent.$x("(.//label[text()='Street Address'])[3]");
    SelenideElement investigatorstreetaddress2 = modalParent.$x("(.//label[text()='Street Address'])[3]");
    SelenideElement investigatorSitestreetaddressTextBox = modalParent.$x(".//span[text()= 'Investigator Site Details']/parent::h3/parent::div//label[text()='Street Address']/../div/input");
    SelenideElement investigatorContactstreetaddressTextBox = modalParent.$x(".//span[text()= 'Investigator Contact Details']/parent::h3/parent::div//label[text()='Street Address']/../div/input");
    SelenideElement investigatorSitestreetaddress2TextBox = modalParent.$x(".//span[text()= 'Investigator Site Details']/parent::h3/parent::div//label[text()=' Street Address 2 ']/../div/input");
    SelenideElement investigatorContactstreetaddress2TextBox = modalParent.$x(".//span[text()= 'Investigator Contact Details']/parent::h3/parent::div//label[text()=' Street Address 2 ']/../div/input");
    SelenideElement investigatorcity1 = modalParent.$x("(.//label[text()='City'])[2]");
    SelenideElement investigatorpostalcode1 = modalParent.$x("(.//label[text()='Postal Code'])[2]");
    SelenideElement investigatorcountry1 = modalParent.$x("(.//label[text()='Country'])[2]");
    SelenideElement investigatorstateorprovince1 = modalParent.$x("(.//label[text()='State or Province'])[2]");
    SelenideElement investigatorphonenumber1 = modalParent.$x("(.//label[text()='Phone Number'])[2]");
    SelenideElement investigatorfaxnumber1 = modalParent.$x("(.//label[text()='Fax Number'])[2]");
    SelenideElement investigatoremailaddress1 = modalParent.$x("(.//label[text()='Email Address'])[2]");
    SelenideElement investigatortitle = modalParent.$x(".//label[text()='Title / Salutation']");
    SelenideElement investigatorfirstname = modalParent.$x(".//label[text()='First Name']");
    SelenideElement investigatormiddlename = modalParent.$x(".//label[text()='Middle Name']");
    SelenideElement investigatorlastname = modalParent.$x(".//label[text()='Last Name']");
    SelenideElement investigatorsitename2 = modalParent.$x("(.//label[text()='Site Name'])[2]");
    SelenideElement investigatorcity2 = modalParent.$x("(.//label[text()='City'])[3]");
    SelenideElement investigatorpostalcode2 = modalParent.$x("(.//label[text()='Postal Code'])[3]");
    SelenideElement investigatorcountry2 = modalParent.$x("(.//label[text()='Country'])[3]");
    SelenideElement investigatorstateorprovince2 = modalParent.$x("(.//label[text()='State or Province'])[3]");
    SelenideElement investigatorphonenumber2 = modalParent.$x("(.//label[text()='Phone Number'])[3]");
    SelenideElement investigatorfaxnumber2 = modalParent.$x("(.//label[text()='Fax Number'])[3]");
    SelenideElement investigatoremailaddress2 = modalParent.$x("(.//label[text()='Email Address'])[3]");
    SelenideElement investigationnumbertype = modalParent.$x(".//label[text()='Investigation Number Type']");
    SelenideElement investigationnumber = modalParent.$x(".//label[text()='Investigation Number']");
    SelenideElement mrfreport = modalParent.$x(".//label[text()='MFR Report #']");
    SelenideElement deviceevaluatedbymanufacturer = modalParent.$x(".//label[text()='Device Evaluated by Manufacturer?']");
    SelenideElement devicenotevaluatedbymanufacturer = modalParent.$x(".//label[text()='Device not Evaluated by Manf. -Code']");
    SelenideElement devicemanufacturerdate = modalParent.$x(".//label[text()='Device Manufactured Date']");
    SelenideElement labeledforsingleuse = modalParent.$x(".//label[text()='Labeled for Single Use?']");
    SelenideElement datereceivedbymanufacturer = modalParent.$x(".//label[text()='Date received by Manufacturer']");
    SelenideElement usageofdevice = modalParent.$x(".//label[text()='Usage of Device']");
    SelenideElement additionalmanufacturernarrative1 = modalParent.$x("(.//label[text()='Additional Manufacturer Narrative'])[1]");
    SelenideElement additionalmanufacturernarrative2 = modalParent.$x("(.//label[text()='Additional Manufacturer Narrative'])[2]");
    SelenideElement correcteddata1 = modalParent.$x(".//span[text()='Corrected Data']");
    SelenideElement correcteddata2 = modalParent.$x(".//label[text()='Corrected Data']");
    SelenideElement therapydates = modalParent.$x("(.//span[text()='Therapy Dates'])[2]");
    SelenideElement importerproblemcodes = modalParent.$x("(.//span[text()='Importer Problem Codes'])[2]");
    SelenideElement investigatorproblemcodes = modalParent.$x("(.//span[text()='Investigator Problem Codes'])[2]");
    SelenideElement evaluationcodes = modalParent.$x("(.//span[text()='Evaluation Codes'])[2]");
    SelenideElement remedialactions = modalParent.$x("(.//span[text()='Remedial Actions'])[2]");
    SelenideElement vaccinationdetails = modalParent.$x(".//span[text()='Vaccination Details']");
    SelenideElement physiciandetails = modalParent.$x(".//span[text()='Physician Details']");
    SelenideElement firstdose = modalParent.$x(".//label[text()='First Dose']");
    SelenideElement vaccinetype = modalParent.$x(".//label[text()='Vaccine Type']");
    SelenideElement routeofadministration = modalParent.$x(".//label[text()='Route of Administration']");
    SelenideElement vaccinationsite = modalParent.$x(".//label[text()='Vaccination Site']");
    SelenideElement concentration = modalParent.$x(".//label[text()='Concentration']");
    SelenideElement concentrationunit = modalParent.$x(".//label[text()='Unit']");
    SelenideElement formulation = modalParent.$x(".//label[text()='Formulation']");
    SelenideElement marketauthorizationholder = modalParent.$x(".//label[text()='Market Authorization Holder']");
    SelenideElement vaccinebatchnumber = modalParent.$x(".//label[text()='Batch / Lot Number']");
    SelenideElement vaccinenumberofdoses = modalParent.$x(".//label[text()='Number of Doses']");
    SelenideElement vaccinepurchasedby = modalParent.$x(".//label[text()='Vaccine Purchased By']");
    SelenideElement vaccinemanufacturernumber = modalParent.$x(".//label[text()='Manufacturer Number']");
    SelenideElement vaccinegestationperiodatexposure = modalParent.$x(".//label[text()='Gestation Period at Exposure']");
    SelenideElement vaccinegestationperiodatexposureunit = modalParent.$x(".//label[text()='Unit']");
    SelenideElement reportingphysician = modalParent.$x(".//label[text()='Reporting / Responsible Physician']");
    SelenideElement productFormulationNullFlavor = modalParent.$x(".//label[text()='Formulation']/following::input[contains(@name, '_NF_Toggle')][1]");
    SelenideElement genericProduct_Chkbox = modalParent.$x(".//span[text()='Generic Product']//following::input[1]");
    SelenideElement biosimilarProduct_Chkbox = modalParent.$x(".//span[text()='Biosimilar Product']//following::input[1]");
    SelenideElement cumulativeDoseToFirstEvent_Txt = modalParent.$$("label").findBy(text("Cumulative Dose to first Event")).parent().$x(".//input");
    SelenideElement timeBetweenFirstDosePrimaryEvent_Txt = modalParent.$$("label").findBy(text("Time between First Dose / Primary Event")).parent().$x(".//input");
    SelenideElement timeBetweenLastDosePrimaryEvent_Txt = modalParent.$$("label").findBy(text("Time between Last Dose / Primary Event")).parent().$x(".//input");
    SelenideElement timeBetweenLastDosePrimaryEventUnit_Txt = modalParent.$$("label").findBy(text("Time between Last Dose / Primary Event [Unit]")).parent().$x(".//input");
    //SelenideElement gestationPeriodAtExposure_Txt = modalParent.$$("label").findBy(text("Gestation Period At Exposure")).parent().$x(".//input");
    SelenideElement gestationPeriodAtExposure_Txt = $x("//input[contains(@name,'Gestation_Period_At_Exposure')]");
    SelenideElement approximateAgeOfDevice_Txt = $x("//input[contains(@name,'Device_Age__c')]");
    SelenideElement compoundedProductCheckbox = $x("//input[@name='" + ProductFields.COMPOUNDED_PRODUCT.getName() + "']");
    SelenideElement otcCheckbox = $x("//input[@name='" + ProductFields.OTC_PRODUCT.getName() + "']");
    SelenideElement batchLotNumber_Txt = modalParent.$x(".//span[text()='Batch / Lot Number']//following::input[2]");
    SelenideElement additionalInformation_label = modalParent.$x(".//span[text()='Additional Information']");
    SelenideElement reporter_txt = modalParent.$x(".//label[text()='Reporting/Responsible Physician']");
    SelenideElement manufacturer_Txt = modalParent.$$("lightning-input").find(exactText("Manufacturer Number")).parent().$x(".//input");
    SelenideElement checkDeviceEvaluatedByManufacturer = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Device_Evaluated_By_Manufacturer__c']");
    SelenideElement checkLabeledForSingleUse = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Device_Labelled_For_Single_Use__c']");
    SelenideElement checkAdditionalManufacturerNarrative = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Device_Was_Data_Corrected__c']");
    SelenideElement checkCorrectedData = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Device_Manufacturer_Narrative_Exists__c']");
    SelenideElement formulationField = $x("//input[contains(@name,'" + SystemProperties.CORE_PACKAGE + "__Formulation__c') and contains(@id,'input')]");
    SelenideElement modelNumberField = $x("//input[contains(@name,'" + SystemProperties.CORE_PACKAGE + "__Device_Model_Number__c') and contains(@id,'input-')]");
    SelenideElement typeOfDeviceField = $x("//input[contains(@name,'Device_Type__c') and contains(@id,'input-')]");
    SelenideElement manufacturerNameField = $x("//input[contains(@name,'" + SystemProperties.CORE_PACKAGE + "__Device_Manufacturer_Name__c') and contains(@id,'input-')]");
    SelenideElement otherLocationWhereEventOccurredField = $x("//input[contains(@name,'" + SystemProperties.CORE_PACKAGE + "__Device_Event_Location_Other_EN__c') and contains(@id,'input-')]");
    SelenideElement reportEvent = modalParent.$x(".//div[text()='Type of Reportable Event']//following::button[@title='Move selection to Chosen']//lightning-primitive-icon");
    SelenideElement gestationPeriod_Txt = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Gestation_Period_At_Exposure__c']");
    SelenideElement concentrationStrength_Txt = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Concentration_Strength__c']");
    SelenideElement wasDeviceLabeledSterile_Chkbox = modalParent.$x(".//span[text()='Was the device labeled sterile?']//following::input[1]");
    SelenideElement nonEvaluationJustification_Txt = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__Non_Evaluation_Justification__c']");
    SelenideElement procode_Txt = $x("//input[@name='" + SystemProperties.CORE_PACKAGE + "__FDA_Product_Code__c']");

    private final FullViewEditComponent fullViewEditComponent = new FullViewEditComponent(ProductFields.PRODUCT_SOBJECT_NAME);

    @Override
    public IProductSectionOverlay pressEnter() {
        productNameAsReported_Txt.pressEnter();
        Selenide.sleep(10000);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectProductIndicator(String productIndicator) {
        JavaScriptFunction.waitForPageLoad();
        getCaseProcessingComponents(modalParent, "Product Indicator", this).selectItem(productIndicator);
        JavaScriptFunction.waitForPageLoad();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectProductType(String productType) {
        Selenide.sleep(8000);
        getLightingCombobox(modalParent, "Product Type", this).selectItem(productType);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setProductNameAsReported(String productNameAsReported) {
        waitForPageLoadNew();
        productNameAsReported_Txt.shouldBe(visible, Duration.ofSeconds(150)).shouldBe(enabled, Duration.ofSeconds(150)).setValue(productNameAsReported);
        modalParent.click();
        waitForPageLoadNew();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectCountryWhereDrugWasObtained(String countryWhereDrugWasObtained) {
        Selenide.sleep(2000);
        selectItem(modalParent, ".//label[text()='Country Where Drug was Obtained']", countryWhereDrugWasObtained);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectDrugAuthorizationCountry(String drugAuthorizationCountry) {
        Selenide.sleep(2000);
        selectItem(modalParent, ".//label[text()='Drug Authorization Country']", drugAuthorizationCountry);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setConcentration(String concentration) {
        concentration_Txt.shouldBe(visible, Duration.ofSeconds(45)).shouldBe(enabled, Duration.ofSeconds(45)).clear();
        concentration_Txt.shouldBe(visible, Duration.ofSeconds(45)).shouldBe(enabled, Duration.ofSeconds(45)).setValue(concentration);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectConcentrationUnit(String concentrationUnit) {
        Selenide.sleep(2000);
        concentrationUnit_Txt.shouldBe(visible, Duration.ofSeconds(45)).shouldBe(enabled, Duration.ofSeconds(45)).clear();
        selectItem(modalParent, ".//label[text()='Concentration [Unit]']", concentrationUnit);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectFormulation(String formulation) {
        Selenide.sleep(2000);
        selectItem(modalParent, ".//label[text()='Formulation']", formulation);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectFormulationWithClear(String formulation) {
        fullViewEditComponent.fillAndSelectInputField(ProductFields.FORMULATION, formulation);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }


    @Override
    public IProductSectionOverlay selectactionTaken(String actionTaken) {
        Selenide.sleep(2000);
        //SelenideElement parent=$x("//div[@class='modal-container slds-modal__container']");
        selectItem(modalParent, ".//label[text()='Action Taken']", actionTaken);
        //selectItem(parent, ".//label[text()='Action Taken']", actionTaken);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay checkGenericProduct() {
        genericProduct_Chkbox.shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay checkBiosimilarProduct() {
        biosimilarProduct_Chkbox.shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyGenericProductNotDisplayed() {
        genericProduct_Chkbox.shouldNot(visible);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyBiosimilarProductNotDisplayed() {
        biosimilarProduct_Chkbox.shouldNot(visible);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectRouteOfAdministration(String RouteOfAdministration) {
        Selenide.sleep(2000);
        selectItem(modalParent, ".//label[text()='Route of Administration']", RouteOfAdministration);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }


    @Override
    public IProductSectionOverlay selectVaccinationSite(String vaccinationSite) {
        Selenide.sleep(2000);
        selectItem(modalParent, ".//label[text()='Vaccination Site']", vaccinationSite);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectVaccinationSiteFullView(String vaccinationSite) {
        fullViewEditComponent.fillAndSelectInputField("Vaccination Site", vaccinationSite);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setBatchLotNumber(String batchLotNumber) {
        batchLotNumber_Txt.shouldBe(visible, Duration.ofSeconds(40)).shouldBe(enabled).setValue(batchLotNumber);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setManufacturerNumber(String manufacturerNumber) {
        manufacturer_Txt.shouldBe(visible, Duration.ofSeconds(40)).shouldBe(enabled).setValue(manufacturerNumber);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectReportingPhysician(String reporter) {
        Selenide.sleep(2000);
        selectItem(modalParent, ".//label[text()='Reporting/Responsible Physician']", reporter);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay expandAdditionalInformation() {
        JavaScriptFunction.scrollIntoView(additionalInformation_label);
        additionalInformation_label.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }


    @Override
    public IProductSectionOverlay selectNumberOfDoses(String numDoseValue) {
        Selenide.sleep(2000);
        selectItem(modalParent, ".//label[text()='Number Of Doses']", numDoseValue);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectVaccinePurchasedBy(String vaccinePurchasedBy) {
        Selenide.sleep(2000);
        selectItem(modalParent, ".//label[text()='Vaccine Purchased By']", vaccinePurchasedBy);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setFirstDose(String firstDoseDay, String firstDoseMonth, String firstDoseYear) {
        firstDose_Txt.shouldBe(visible, Duration.ofSeconds(40)).shouldBe(enabled, Duration.ofSeconds(40));
        firstDose_Txt.clear();
        firstDose_Txt.sendKeys(firstDoseDay);
        Selenide.sleep(2000);
        firstDose_Txt.sendKeys(firstDoseMonth);
        Selenide.sleep(2000);
        firstDose_Txt.sendKeys(firstDoseYear);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay fillFirstDose(String firstDose) {
        firstDose_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).setValue(firstDose);
        modalParent.click();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectNullFlavorInFirstDose(String nullFlavor) {
        firstDoseNullFlavor.shouldBe(visible, Duration.ofSeconds(70)).shouldBe(enabled).execute(jsClick());
        getLightingCombobox(modalParent, "First Dose (NullFlavor)", this).selectItem(nullFlavor);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectNullFlavorInLastDose(String nullFlavor) {
        lastDoseNullFlavor.shouldBe(visible, Duration.ofSeconds(70)).shouldBe(enabled).execute(jsClick());
        getLightingCombobox(modalParent, "Last Dose (NullFlavor)", this).selectItem(nullFlavor);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setLastDose(String lastDoseDay, String lastDoseMonth, String lastDoseYear) {
        lastDose_Txt.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled, Duration.ofSeconds(5));
        lastDose_Txt.clear();
        lastDose_Txt.sendKeys(lastDoseDay);
        Selenide.sleep(500);
        lastDose_Txt.sendKeys(lastDoseMonth);
        Selenide.sleep(500);
        lastDose_Txt.sendKeys(lastDoseYear);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay fillLastDose(String lastDose) {
        lastDose_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).setValue(lastDose);
        modalParent.click();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setCumulativeDosage(String cumulativeDosage) {
        cumulativeDosage_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).setValue(cumulativeDosage);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectCumulativeDosageUnit(String cumulativeDosageUnit) {
        Selenide.sleep(2000);
        cumulativeDosageUnit_Txt.shouldBe(visible, Duration.ofSeconds(45)).shouldBe(enabled, Duration.ofSeconds(45)).clear();
        selectItem(modalParent, ".//label[text()='Cumulative Dosage [Unit]']", cumulativeDosageUnit);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setCumulativeDoseToFirstEvent(String cumulativeDoseToFirstEvent) {
        cumulativeDoseToFirstEvent_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).setValue(cumulativeDoseToFirstEvent);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectCumulativeDoseToFirstEventUnit(String cumulativeDoseToFirstEventUnit) {
        selectItem(modalParent, ".//label[text()='Cumulative Dose To First Event [Unit]']", cumulativeDoseToFirstEventUnit);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setTimeBetweenLastDosePrimaryEvent(String timeBetweenLastDosePrimaryEvent) {
        timeBetweenLastDosePrimaryEvent_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).setValue(timeBetweenLastDosePrimaryEvent);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectTimeBetweenLastDosePrimaryEventUnit(String timeBetweenLastDosePrimaryEventUnit) {
        selectItem(modalParent, ".//label[text()='Time between Last Dose / Primary Event [Unit]']", timeBetweenLastDosePrimaryEventUnit);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setGestationPeriodAtExposure(String gestationPeriodAtExposure) {
        gestationPeriodAtExposure_Txt.shouldBe(visible, Duration.ofSeconds(40)).shouldBe(enabled, Duration.ofSeconds(40)).setValue(gestationPeriodAtExposure);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectGestationPeriodAtExposureUnit(String gestationPeriodAtExposureUnit) {
        Selenide.sleep(2000);
        selectItem(modalParent, ".//label[text()='Gestation Period at Exposure [Unit]']", gestationPeriodAtExposureUnit);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setApproximateAgeOfDevice(String approximateAgeOfDevice) {
        approximateAgeOfDevice_Txt.shouldBe(visible, Duration.ofSeconds(40)).shouldBe(enabled, Duration.ofSeconds(40)).setValue(approximateAgeOfDevice);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectApproximateAgeOfDeviceUnit(String approximateAgeOfDeviceUnit) {
        Selenide.sleep(2000);
        selectItem(modalParent, ".//label[text()='Approximate Age of Device [Unit]']", approximateAgeOfDeviceUnit);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setTimeBetweenFirstDosePrimaryEvent(String timeBetweenFirstDosePrimaryEvent) {
        timeBetweenFirstDosePrimaryEvent_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).setValue(timeBetweenFirstDosePrimaryEvent);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectTimeBetweenFirstDosePrimaryEventUnit(String timeBetweenFirstDosePrimaryEventUnit) {
        selectItem(modalParent, ".//label[text()='Time between First Dose / Primary Event [Unit]']", timeBetweenFirstDosePrimaryEventUnit);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }


    @Override
    public IProductFullView clickOnSaveButton() {
        fullViewEditComponent.clickOnSaveButton();
        return UnifiedPageFactory.getProductFullView();
    }




    @Override
    public IIntakeItemScreen saveProductDetails() {
        waitForPageLoadNew();
        SelenideElement saveButton = $x("//div[contains(@id,'content_')]//button[text()='Save']");
        saveButton.shouldBe(enabled, Duration.ofSeconds(30));
        saveButton.scrollIntoView(true);
        saveButton.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickCancel() {
        cancelButton.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IProductSectionOverlay verifyProductName(String expectedProductName) {
        productName_Txt.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(attribute("value", expectedProductName));
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyGenericName(String expectedGenericName) {
        genericName_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldHave(attribute("value", expectedGenericName));
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyProductNameAsReported(String expectedProductNameAsReported) {
        productNameAsReported_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        productNameAsReported_Txt.shouldHave(attribute("value", expectedProductNameAsReported));
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setProductNameAsReportedDEVA(String productNameAsReported) {
        productNameAsReported_TxtDEVA.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(5)).setValue(productNameAsReported);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectCompoundedProduct() {
        compoundedProductCheckbox.shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectOTCProduct() {
        otcCheckbox.shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyCountryWhereDrugWasObtained(String expectedCountryWhereDrugWasObtained) {
        countryWhereDrugWasObtained_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        countryWhereDrugWasObtained_Txt.shouldHave(attribute("value", expectedCountryWhereDrugWasObtained));
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyDrugAuthorizationCountry(String expectedDrugAuthorizationCountry) {
        drugAuthorizationCountry_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        drugAuthorizationCountry_Txt.shouldHave(attribute("value", expectedDrugAuthorizationCountry));
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyConcentration(String expectedConcentration) {
        concentration_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        concentration_Txt.shouldHave(attribute("value", expectedConcentration));
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyConcentrationUnit(String expectedConcentrationUnit) {
        concentrationUnit_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        concentrationUnit_Txt.shouldHave(attribute("value", expectedConcentrationUnit));
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyFormulation(String expectedFormulation) {
        formulation_Txt.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        formulation_Txt.shouldHave(attribute("value", expectedFormulation));
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifySectionsDeviceSelected() {
        devicedetails.isDisplayed();
        manufacturerdetails.isDisplayed();
        initialreporter.isDisplayed();
        investigatorsitedetails.isDisplayed();
        investigatorcontactdetails.isDisplayed();
        investigationnumbers.isDisplayed();
        investigationdetails.isDisplayed();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifySectionsVaccineSelected() {
        vaccinationdetails.isDisplayed();
        physiciandetails.isDisplayed();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyDeviceDetails() {
        productindicator.isDisplayed();
        productidentifier.isDisplayed();
        producttype.isDisplayed();
        productnameasreported.isDisplayed();
        productname.isDisplayed();
        brandname.isDisplayed();
        genericname.isDisplayed();
        typeofdevice.isDisplayed();
        modelnumber.isDisplayed();
        batchlotnumber.isDisplayed();
        catalognumber.isDisplayed();
        expirationdate.isDisplayed();
        serialnumber.isDisplayed();
        uniqueidentifier.isDisplayed();
        operatorofdevice.isDisplayed();
        otheroperator.isDisplayed();
        implantationdate.isDisplayed();
        explantationdate.isDisplayed();
        reprocessedsingleusedevice.isDisplayed();
        deviceavailableforevaluation.isDisplayed();
        deviceservicedbythirdparty.isDisplayed();
        gestationperiodatexposure.isDisplayed();
        gestationunit.isDisplayed();
        approximateageofdevice.isDisplayed();
        deviceunit.isDisplayed();
        locationWhereEventOccurred.isDisplayed();
        devicesoftwareversion.isDisplayed();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyManufacturerDetails() {
        manufacturername.isDisplayed();
        manufacturerstreetaddress1.isDisplayed();
        manufacturerstreetaddress2.isDisplayed();
        manufacturercity.isDisplayed();
        manufacturerpostalcode.isDisplayed();
        manufacturercountry.isDisplayed();
        manufacturerstateorprovince.isDisplayed();
        manufacturerphonenumber.isDisplayed();
        manufacturerfaxnumber.isDisplayed();
        manufactureremailaddress.isDisplayed();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyInitialReporter() {
        initialreporterfordevices.isDisplayed();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyInvestigatorSiteDetails() {
        investigatorsitename1.isDisplayed();
        investigatorstreetaddress1.isDisplayed();
        investigatorcity1.isDisplayed();
        investigatorpostalcode1.isDisplayed();
        investigatorcountry1.isDisplayed();
        investigatorstateorprovince1.isDisplayed();
        investigatorphonenumber1.isDisplayed();
        investigatorfaxnumber1.isDisplayed();
        investigatoremailaddress1.isDisplayed();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyInvestigatorContactDetails() {
        investigatortitle.isDisplayed();
        investigatorfirstname.isDisplayed();
        investigatormiddlename.isDisplayed();
        investigatorlastname.isDisplayed();
        investigatorsitename2.isDisplayed();
        investigatorstreetaddress2.isDisplayed();
        investigatorcity2.isDisplayed();
        investigatorpostalcode2.isDisplayed();
        investigatorcountry2.isDisplayed();
        investigatorstateorprovince2.isDisplayed();
        investigatorphonenumber2.isDisplayed();
        investigatorfaxnumber2.isDisplayed();
        investigatoremailaddress2.isDisplayed();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyInvestigationNumbers() {
        investigationnumbertype.isDisplayed();
        investigationnumber.isDisplayed();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyInvestigationDetails() {
        mrfreport.isDisplayed();
        deviceevaluatedbymanufacturer.isDisplayed();
        devicenotevaluatedbymanufacturer.isDisplayed();
        devicemanufacturerdate.isDisplayed();
        labeledforsingleuse.isDisplayed();
        datereceivedbymanufacturer.isDisplayed();
        usageofdevice.isDisplayed();
        additionalmanufacturernarrative1.isDisplayed();
        additionalmanufacturernarrative2.isDisplayed();
        correcteddata1.isDisplayed();
        correcteddata2.isDisplayed();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyVaccinationFields() {
        productindicator.isDisplayed();
        productidentifier.isDisplayed();
        producttype.isDisplayed();
        productnameasreported.isDisplayed();
        productname.isDisplayed();
        genericname.isDisplayed();
        firstdose.isDisplayed();
        vaccinetype.isDisplayed();
        routeofadministration.isDisplayed();
        vaccinationsite.isDisplayed();
        concentration.isDisplayed();
        concentrationunit.isDisplayed();
        formulation.isDisplayed();
        marketauthorizationholder.isDisplayed();
        vaccinebatchnumber.isDisplayed();
        vaccinenumberofdoses.isDisplayed();
        vaccinepurchasedby.isDisplayed();
        vaccinemanufacturernumber.isDisplayed();
        vaccinegestationperiodatexposure.isDisplayed();
        vaccinegestationperiodatexposureunit.isDisplayed();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyPhysicianDetails() {
        reportingphysician.isDisplayed();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public ICPDBrowserOverlay launchCPDBrowser() {
//        cpdBrowserLaunchBtn.shouldBe(visible,Duration.ofSeconds(10)).shouldBe(enabled,Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(cpdBrowserLaunchBtn);
        cpdBrowserLaunchBtn.execute(jsClick());
        return CaseIntakePageFactory.getCPDBrowserOverlay();
    }

    @Override
    public IWhoDrugBrowserOverlay launchWhoDrugBrowser() {
        whoDrugBrowserLaunchBtn.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getWhoDrugBrowserOverlay();
    }


    public void selectItem(SelenideElement parent, String comboBoxLabelXpath, String item) {
        SelenideElement comboboxInput = parent.$x(comboBoxLabelXpath).parent().parent().parent().parent().$x(".//input");
        comboboxInput.setValue(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }

    @Override
    public IProductSectionOverlay verifyDeviceEvaluatedByManufacturer() {
        // eleDeviceEvaluatedbyManufacturer.shouldBe(enabled, Duration.ofSeconds(10)).click();
        checkDeviceEvaluatedByManufacturer.shouldBe(enabled, Duration.ofSeconds(10)).scrollIntoView(true).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyLabeledForSingleUse() {
        // eleDeviceEvaluatedbyManufacturer.shouldBe(enabled, Duration.ofSeconds(10)).click();
        checkLabeledForSingleUse.shouldBe(enabled, Duration.ofSeconds(10)).scrollIntoView(true).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyAdditionalManufacturerNarrative() {
        // eleDeviceEvaluatedbyManufacturer.shouldBe(enabled, Duration.ofSeconds(10)).click();
        checkAdditionalManufacturerNarrative.shouldBe(enabled, Duration.ofSeconds(10)).scrollIntoView(true).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyCorrectedData() {
        // eleDeviceEvaluatedbyManufacturer.shouldBe(enabled, Duration.ofSeconds(10)).click();
        checkCorrectedData.shouldBe(enabled, Duration.ofSeconds(10)).scrollIntoView(true).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setSiteName(String siteName) {
        investigatorsitename1TextBox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled, Duration.ofSeconds(5)).setValue(siteName);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setInvestigatorSiteAddress(String siteAddress1) {
        investigatorSitestreetaddressTextBox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled, Duration.ofSeconds(5)).setValue(siteAddress1);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setInvestigatorSiteAddress2(String siteAddress2) {
        investigatorSitestreetaddress2TextBox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled, Duration.ofSeconds(5)).setValue(siteAddress2);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setInvestigatorContactAddress(String siteAddress1) {
        investigatorContactstreetaddressTextBox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled, Duration.ofSeconds(5)).setValue(siteAddress1);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setInvestigatorContactAddress2(String siteAddress1) {
        investigatorContactstreetaddress2TextBox.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled, Duration.ofSeconds(5)).setValue(siteAddress1);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectDifferentValue(String labelName, String labelValue) {
        getCaseProcessingComponents(modalParent, this).selectItem(modalParent, labelName, labelValue);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setModelNumber(String number) {
        Selenide.sleep(8000);
        modelNumberField.shouldBe(visible, Duration.ofSeconds(20)).setValue(number);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay clearFormulationField() {
        formulationField.shouldBe(visible, Duration.ofSeconds(20));
        formulationField.clear();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay clearConcentrationField() {
        SelenideElement concentrationField = $x("//input[contains(@name,'" + SystemProperties.CORE_PACKAGE + "__Concentration_Strength__c') and contains(@id,'input-')]");
        concentrationField.shouldBe(visible, Duration.ofSeconds(20));
        Selenide.sleep(5000);
        concentrationField.clear();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay clearConcentrationUnitField() {
        SelenideElement concentrationUnitField = $x("//input[contains(@name,'" + SystemProperties.CORE_PACKAGE + "__Concentration_Strength_Unit__c') and contains(@id,'input-')]");
        concentrationUnitField.shouldBe(visible, Duration.ofSeconds(30));
        Selenide.sleep(5000);
        concentrationUnitField.clear();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay clearModelNumberField() {
        modelNumberField.shouldBe(visible, Duration.ofSeconds(20)).clear();
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setManufacturerNameField(String name) {
        manufacturerNameField.shouldBe(visible, Duration.ofSeconds(20)).setValue(name);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay clickOnEditButtonForConcentrationField() {
        SelenideElement editButton = $x("//div[@id='" + SystemProperties.CORE_PACKAGE + "__CSR_Product__c']//tbody//tr[2]//button[@name='edit']");
        editButton.shouldBe(visible, Duration.ofSeconds(20));
        editButton.execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay editTextBoxValue(String labelName, String labelValue) {
        SelenideElement textboxField = $x("//label[text()='" + labelName + "']/parent::lightning-input//input");
        textboxField.shouldBe(visible, Duration.ofSeconds(5)).shouldBe(enabled, Duration.ofSeconds(5)).setValue(labelValue);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectLocationWhereEventOccurred(String locationWhereEventOccurredData) {
        Selenide.sleep(2000);
        selectItem(modalParent, ".//label[text()='Location where Event Occurred']", locationWhereEventOccurredData);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setOtherLocationWhereEventOccurred(String otherLocationWhereEventOccurred) {
        otherLocationWhereEventOccurredField.shouldBe(visible, Duration.ofSeconds(40)).setValue(otherLocationWhereEventOccurred);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectTypeOfReportableEvent(String event) {
        SelenideElement source = $x(".//span[text()='Available']//following::span[text()='" + event + "']");
        source.execute(jsClick());
        reportEvent.shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyAdditionalManufacturerNarrativeCheckBoxNotSelected() {
        checkAdditionalManufacturerNarrative.shouldBe(hidden, Duration.ofSeconds(10)).scrollIntoView(true).shouldNotBe(selected);
        checkCorrectedData.shouldBe(hidden, Duration.ofSeconds(10)).scrollIntoView(true).shouldNotBe(selected);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyCorrectedDataCheckBoxNotSelected() {
        checkCorrectedData.shouldBe(hidden, Duration.ofSeconds(10)).scrollIntoView(true).shouldNotBe(selected);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyGestationPeriod() {
        gestationPeriod_Txt.scrollIntoView(true).shouldBe(empty);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyApproximateAgeOfDevice() {
        approximateAgeOfDevice_Txt.scrollIntoView(true).shouldBe(empty);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay verifyConcentrationStrength() {
        concentrationStrength_Txt.scrollIntoView(true).shouldBe(empty);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectDeviceReportType(String value) {
        Selenide.sleep(2000);
        getLightingCombobox(modalParent, "Device Report Type",this).selectItem(value);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectClassificationOfIncident(String value) {
        Selenide.sleep(2000);
        getLightingCombobox(modalParent, "Classification of Incident",this).selectItem(value);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectWasTheDeviceLabeledSterile() {
        Selenide.sleep(2000);
        wasDeviceLabeledSterile_Chkbox.shouldBe(enabled, Duration.ofSeconds(10)).execute(jsClick());
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay selectAvailabilityForEvaluation(String value) {
        Selenide.sleep(2000);
        getLightingCombobox(modalParent, "Availability of Device for Evaluation",this).selectItem(value);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setNonEvaluationJustification(String value) {
        nonEvaluationJustification_Txt.shouldBe(enabled, Duration.ofSeconds(20)).setValue(value);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setProcode(String value) {
        procode_Txt.shouldBe(enabled, Duration.ofSeconds(20)).setValue(value);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setContactName(String contactName) {
        contactNameTxt.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled, Duration.ofSeconds(45)).clear();
        contactNameTxt.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled, Duration.ofSeconds(45)).setValue(contactName);
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IProductSectionOverlay setInfusionDrug(Boolean isInfusionDrug) {
        if(isInfusionDrug) {
            infusionDrugCheckbox.shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(jsClick());
        }
        return CaseIntakePageFactory.getProductSectionOverlay();
    }
}
