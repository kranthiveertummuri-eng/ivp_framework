package domain.web.pageobjects.overlays.IntakeForm;

import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICPDBrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;

public interface IProductSectionOverlay {

    //Press Enter
    IProductSectionOverlay pressEnter();

    //Product Information Section
    IProductSectionOverlay selectProductIndicator(String productIndicator);

    IProductSectionOverlay selectProductType(String productType);

    IProductSectionOverlay setProductNameAsReported(String productNameAsReported);

    IProductSectionOverlay selectCountryWhereDrugWasObtained(String countryWhereDrugWasObtained);

    IProductSectionOverlay selectDrugAuthorizationCountry(String drugAuthorizationCountry);

    IProductSectionOverlay setConcentration(String concentration);

    IProductSectionOverlay selectConcentrationUnit(String concentrationUnit);

    IProductSectionOverlay selectFormulation(String formulation);

    IProductSectionOverlay selectFormulationWithClear(String formulation);

    IProductSectionOverlay selectactionTaken(String actionTaken);

    IProductSectionOverlay checkGenericProduct();

    IProductSectionOverlay checkBiosimilarProduct();

    IProductSectionOverlay verifyGenericProductNotDisplayed();

    IProductSectionOverlay verifyBiosimilarProductNotDisplayed();

    IProductSectionOverlay selectRouteOfAdministration(String RouteOfAdministration);

    IProductSectionOverlay selectVaccinationSite(String vaccinationSite);

    IProductSectionOverlay selectVaccinationSiteFullView(String vaccinationSite);

    IProductSectionOverlay setBatchLotNumber(String batchLotNumber);

    IProductSectionOverlay selectNumberOfDoses(String numDoseValue);

    IProductSectionOverlay selectVaccinePurchasedBy(String vaccinePurchasedBy);

    IProductSectionOverlay setManufacturerNumber(String manufacturerNumber);

    IProductSectionOverlay expandAdditionalInformation();

    IProductSectionOverlay selectReportingPhysician(String reporter);

    //Product Administration Section
    IProductSectionOverlay setFirstDose(String firstDoseDay, String firstDoseMonth, String firstDoseYear);

    IProductSectionOverlay fillFirstDose(String firstDose);

    IProductSectionOverlay selectNullFlavorInFirstDose(String nullFlavor);

    IProductSectionOverlay selectNullFlavorInLastDose(String nullFlavor);

    IProductSectionOverlay setLastDose(String lastDoseDay, String lastDoseMonth, String lastDoseYear);

    IProductSectionOverlay fillLastDose(String lastDose);

    IProductSectionOverlay setCumulativeDosage(String cumulativeDosage);

    IProductSectionOverlay selectCumulativeDosageUnit(String cumulativeDosageUnit);

    IProductSectionOverlay setCumulativeDoseToFirstEvent(String cumulativeDoseToFirstEvent);

    IProductSectionOverlay setTimeBetweenFirstDosePrimaryEvent(String timeBetweenFirstDosePrimaryEvent);

    IProductSectionOverlay selectTimeBetweenFirstDosePrimaryEventUnit(String timeBetweenFirstDosePrimaryEventUnit);

    IProductSectionOverlay selectCumulativeDoseToFirstEventUnit(String cumulativeDoseToFirstEventUnit);

    IProductSectionOverlay setTimeBetweenLastDosePrimaryEvent(String timeBetweenLastDosePrimaryEvent);

    IProductSectionOverlay setGestationPeriodAtExposure(String gestationPeriodAtExposure);

    IProductSectionOverlay selectGestationPeriodAtExposureUnit(String gestationPeriodAtExposureUnit);

    IProductSectionOverlay setApproximateAgeOfDevice(String approximateAgeOfDevice);

    IProductSectionOverlay selectApproximateAgeOfDeviceUnit(String approximateAgeOfDeviceUnit);

    IProductSectionOverlay selectTimeBetweenLastDosePrimaryEventUnit(String timeBetweenLastDosePrimaryEventUnit);

    IProductFullView clickOnSaveButton();

    IIntakeItemScreen saveProductDetails();

    IIntakeItemScreen clickCancel();

    //Verify Methods
    IProductSectionOverlay verifyProductName(String expectedProductName);

    IProductSectionOverlay verifyGenericName(String expectedGenericName);

    IProductSectionOverlay verifyProductNameAsReported(String expectedProductNameAsReported);

    IProductSectionOverlay selectOTCProduct();

    IProductSectionOverlay verifyCountryWhereDrugWasObtained(String expectedCountryWhereDrugWasObtained);

    IProductSectionOverlay verifyDrugAuthorizationCountry(String expectedDrugAuthorizationCountry);

    IProductSectionOverlay verifyConcentration(String expectedConcentration);

    IProductSectionOverlay verifyConcentrationUnit(String expectedConcentrationUnit);

    IProductSectionOverlay verifyFormulation(String expectedFormulation);

    IProductSectionOverlay verifySectionsDeviceSelected();

    IProductSectionOverlay verifySectionsVaccineSelected();

    IProductSectionOverlay verifyDeviceDetails();

    IProductSectionOverlay verifyManufacturerDetails();

    IProductSectionOverlay verifyInitialReporter();

    IProductSectionOverlay verifyInvestigatorSiteDetails();

    IProductSectionOverlay verifyInvestigatorContactDetails();

    IProductSectionOverlay verifyInvestigationNumbers();

    IProductSectionOverlay verifyInvestigationDetails();

    IProductSectionOverlay verifyVaccinationFields();

    IProductSectionOverlay verifyPhysicianDetails();

    IProductSectionOverlay setProductNameAsReportedDEVA(String productNameAsReported);

    IProductSectionOverlay selectCompoundedProduct();

    IProductSectionOverlay verifyDeviceEvaluatedByManufacturer();

    IProductSectionOverlay verifyLabeledForSingleUse();

    IProductSectionOverlay verifyAdditionalManufacturerNarrative();

    IProductSectionOverlay verifyCorrectedData();

    //Launch Product Browser
    ICPDBrowserOverlay launchCPDBrowser();

    IWhoDrugBrowserOverlay launchWhoDrugBrowser();

    IProductSectionOverlay setSiteName(String siteName);

    IProductSectionOverlay setInvestigatorSiteAddress(String siteAddress1);

    IProductSectionOverlay setInvestigatorSiteAddress2(String siteAddress2);

    IProductSectionOverlay setInvestigatorContactAddress(String siteAddress1);

    IProductSectionOverlay setInvestigatorContactAddress2(String siteAddress2);

    IProductSectionOverlay editTextBoxValue(String labelName, String labelValue);

    IProductSectionOverlay selectDifferentValue(String labelName, String labelValue);

    IProductSectionOverlay setModelNumber(String number);

    IProductSectionOverlay clearFormulationField();

    IProductSectionOverlay clearConcentrationField();

    IProductSectionOverlay clearConcentrationUnitField();

    IProductSectionOverlay clearModelNumberField();

    IProductSectionOverlay setManufacturerNameField(String name);

    IProductSectionOverlay clickOnEditButtonForConcentrationField();

    IProductSectionOverlay selectLocationWhereEventOccurred(String locationWhereEventOccurred);

    IProductSectionOverlay setOtherLocationWhereEventOccurred(String otherLocationWhereEventOccurred);

    IProductSectionOverlay selectTypeOfReportableEvent(String event);

    IProductSectionOverlay verifyAdditionalManufacturerNarrativeCheckBoxNotSelected();
    IProductSectionOverlay verifyCorrectedDataCheckBoxNotSelected();
    IProductSectionOverlay  verifyGestationPeriod();
    IProductSectionOverlay  verifyApproximateAgeOfDevice();
    IProductSectionOverlay  verifyConcentrationStrength();

    IProductSectionOverlay selectDeviceReportType(String value);

    IProductSectionOverlay selectClassificationOfIncident(String value);
    IProductSectionOverlay selectWasTheDeviceLabeledSterile();
    IProductSectionOverlay selectAvailabilityForEvaluation(String value);
    IProductSectionOverlay setNonEvaluationJustification(String value);
    IProductSectionOverlay setProcode(String value);
    IProductSectionOverlay setContactName(String contactName);
    IProductSectionOverlay setInfusionDrug(Boolean isInfusionDrug);
}
