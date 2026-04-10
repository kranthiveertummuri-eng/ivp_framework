package domain.web.page_objects_unified.pages;


import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.overlays.ICPDBrowserOverlay;
import domain.web.page_objects_unified.overlays.ICPJDrugBrowserOverlay;
import domain.web.page_objects_unified.overlays.IWhoDrugBrowserOverlay;
import data.models.caseintake.ProductComponentModel;

import java.util.List;

public interface IProductFullViewEdit {


    IProductFullViewEdit selectPickListValue(String label, String value);

    IProductFullViewEdit verifyToolTip(String label, String toolTip);

    IProductFullViewEdit verifyNamePartLabelIsVisibleAndFieldLength(String label);

    IProductFullViewEdit setNamePartInventedName(String value);

    IProductFullViewEdit setNamePartScientificName(String value);

    IProductFullViewEdit setNamePartTrademarkName(String value);

    IProductFullViewEdit setNamePartStrengthName(String value);

    IProductFullViewEdit setNamePartFormName(String value);

    IProductFullViewEdit setNamePartContainerName(String value);

    IProductFullViewEdit setNamePartDeviceName(String value);

    IProductFullViewEdit setNamePartIntentedUseName(String value);

    IProductFullViewEdit setValueToInputField(String label, String value);

    IProductFullViewEdit verifyCumulativeDoseFirstEventPickList(List<String> expectedValues);


    IProductFullViewEdit selectProductAdminFieldsUnit(String label,String value);

    IProductFullViewEdit setCumulativeDoseToFirstEvent(String value);

    IProductFullViewEdit clearCumulativeDoseToFirstEvent();

    IProductFullViewEdit setTimeBetweenFirstDosePrimaryEvent(String value);

    IProductFullViewEdit clearTimeBetweenFirstDosePrimaryEvent();

    IProductFullViewEdit setTimeBetweenLastDosePrimaryEvent(String value);

    IProductFullViewEdit clearTimeBetweenLastDosePrimaryEvent();

    IProductFullViewEdit setGestationPeriodAtExposure(String value);

    IProductFullViewEdit clearGestationPeriodAtExposure();

    IProductFullViewEdit verifyTimeBetweenFirstDosePrimaryEventUnitPickList(List<String> expectedValues);

    IProductFullViewEdit verifyTimeBetweenLastDosePrimaryEventUnitPickList(List<String> expectedValues);

    IProductFullViewEdit verifyGestationPeriodExposureUnitPickList(List<String> expectedValues);

    IProductFullViewEdit verifyProductAdministrationSectionFieldType(String label, String value);

    IProductFullViewEdit verifyProductAdministrationSectionLabel(String label);

    IProductFullViewEdit verifyTypeofReportableEventLabel();

    IProductFullViewEdit verifyTypeofReportableEventValues(List<String> expectedValues);

    IProductFullViewEdit selectTypeofReportableEvent(String expectedValues);

    IProductFullViewEdit setProductType(String productType);

    IProductFullViewEdit actionTaken(String value);

    IProductFullViewEdit drugAuthorizationCountry(String value);

    IProductFullViewEdit setDose(String dose, String doseUnit);

    IProductFullViewEdit clearTimeBwFirstDoseUnit();

    IProductFullViewEdit enterFirstDose(String firstDose);

    IProductFullViewEdit enterLastDose(String lastDose);

    IProductFullViewEdit clearFirstDose();

    IProductFullViewEdit clearLastDose();

    IProductFullViewEdit verifyFirstDoseErrorMessage(String expectedErrorMessage);

    IProductFullViewEdit clearCumulativeUnit();

    IProductFullViewEdit clearTimeBwLastDoseUnit();

    IProductFullViewEdit enterDose(String DoseStartDate);

    //private final SelenideElement dosageDose=$x("//label[text()='Dose']/parent::lightning-input/child::div//input[contains(@name,'Dose__c')]");
    IProductFullViewEdit enterDoseStartDate(String DoseStartDate);

    IProductFullViewEdit enterDoseEndDate(String DoseEndDate);

    IProductFullViewEdit selectFormulationNFValue(String nfValue);

    IProductFullViewEdit selectLastDoseNFValue(String nfValue);

    IProductFullViewEdit selectFirstDoseNFValue(String nfValue);


    IProductFullViewEdit clickOnEditButton();

    IProductFullViewEdit setProductNameAsReported(String productNameAsReported);

    IProductFullViewEdit setConcentration(String concentration);

    IProductFullViewEdit selectConcentrationUnit(String concentration);

    IProductFullViewEdit selectFormulation(String formulation);

    IProductFullViewEdit setCountryWhereDrugWasObtained(String countryWhereDrugWasObtained);

    IProductFullViewEdit setDrugAuthorizationCountry(String drugAuthorizationCountry);

    ICPDBrowserOverlay clickCPDBrowserIcon();

    ICPJDrugBrowserOverlay clickJDrugBrowserIcon();

    IWhoDrugBrowserOverlay clickWhoDrugBrowserIcon();

    ICaseDetails clickSave();

    IProductFullView clickSaveButtonFullViewEdit();

    ICaseDetails clickCancel();
    IProductFullViewEdit enterEmailAddress(String section, String emailAddress);

    IProductFullViewEdit setNonEvaluationJustificationLabel(String productNameAsReported);

    IProductFullViewEdit verifyLabelContactName();

    IProductFullViewEdit verifyContactFieldMaxLength(String value);

    IProductFullViewEdit setContactNameValue(String value);

    IProductFullViewEdit verifyMaxLengthForNonEvaluationJustification(String value);

    IProductFullViewEdit verifyEmailAddressDVC(String section, String warning, String DVCMessage);
    IProductFullViewEdit selectProductIndicator(String productIndicator);

    IProductFullViewEdit selectDeviceAvailableForEvaluation(String value);

    IProductFullViewEdit selectProductType(String productType);

    ICPJDrugBrowserOverlay pressEnterButtonOnProductNameAsReportedField();

    IProductFullViewEdit verifyProductName(String productIndicator);

    IProductFullViewEdit verifyGenericName(String genericNameValue);

    IProductFullViewEdit verifyClinicalName(String clinicalName);

    IProductFullViewEdit verifyDrugAuthorization(String genericName);

    IProductFullViewEdit verifyProductIndication(String productIndication);

    IProductFullViewEdit verifyProductIdentifier(String productIdentifier);

    IProductFullViewEdit verifyProductType(String productType);

    IProductFullViewEdit verifyVaccinationFacilityType(List<String> expectedValues);

    IProductFullViewEdit verifyDeviceReportType(List<String> expectedValues);

    IProductFullViewEdit verifyAvailabilityDeviceForEvaluationValues(List<String> expectedValues);

    IProductFullViewEdit verifyClassificationOfIncident(List<String> expectedValues);


    IProductFullViewEdit verifyAndSelectNFValues(String label, List<String> nfValues, String nfValue);

    IProductFullViewEdit selectVaccinationFacilityType(String value);

    IProductFullViewEdit verifyVaccinationFacility(List<String> expectedValues);

    IProductFullViewEdit selectVaccinationFacility(String value);

    IProductFullViewEdit verifyMilitaryFlag(List<String> expectedValues);

    IProductFullViewEdit selectMilitaryFlag(String value);

    IProductFullViewEdit verifyConcentrationUnit(String concentrationUnit);

    IProductFullViewEdit verifyCountryWhereDrugWasObtained(String countryWhereDrugWasObtained);

    IProductFullViewEdit verifyMarketAuthorizationHolder(String marketAuthorizationHolder);

    IProductFullViewEdit verifyLicenseName(String licenseName);

    IProductFullViewEdit verifyApprovalName(String licenseName);

    IProductFullViewEdit clickAdditionalInfoSection();

    IProductFullViewEdit verifyFormulation(String formulation);

    IProductFullViewEdit expandAdditionalInformationSection();

    IProductFullViewEdit setExpirationDate(String date);

    IProductFullViewEdit setImplantationDate(String date);

    IProductFullViewEdit setExplantationDate(String date);

    IProductFullViewEdit setDateReturnedToManufacturingDate(String date);

    IProductFullViewEdit setDeviceManufacturedDate(String date);

    IProductFullViewEdit setDatereceivedbyManufacturer(String date);

    IProductFullViewEdit selectDeviceReportTypePickList(String value);

    IProductFullViewEdit checkWasTheDeviceLabeledSterileCheckBox(boolean status);

    IProductFullViewEdit selectAvailabilityDeviceForEvaluationPickList(String value);

    IProductFullViewEdit selectClassificationOfIncidentPickList(String value);

    IProductFullViewEdit verifyDrugTakenBeyondExpiryDateLabel(String label);

    IProductFullViewEdit verifyCounterfeitLabel(String label);

    IProductFullViewEdit verifyBestDoctorLabel(String label);

    IProductFullViewEdit verifyProcodeLabel();

    IProductFullViewEdit verifyWasTheDeviceLabeledSterileLabel();

    IProductFullViewEdit verifyAvailabilityDeviceForEvaluationLabel();

    IProductFullViewEdit verifyNonEvaluationJustificationLabelAndFieldIsDisabled();

    IProductFullViewEdit verifyFormulationEDQMLabelAndFieldIsDisabled();

    IProductFullViewEdit verifyNonEvaluationJustificationLabelAndFieldIsEnabled();

    IProductFullViewEdit verifyDeviceReportTypeLabel();

    IProductFullViewEdit verifyClassificationOfIncidentLabel();

    IProductFullViewEdit verifyDATEErrorMessage(String dvcMessage);

    IProductFullViewEdit setDate(SelenideElement element, String date);

    IProductFullViewEdit verifyJDrugCode(String jDrugCode);

    IProductFullViewEdit setValueAndPressEnterProductNameAsReported(String productNameAsReported);

    IProductFullViewEdit verifyEncodedSuccessfullyMessage();

    IProductFullViewEdit verifySectionIsVisible(String section);

    IProductFullViewEdit verifyLabelsUnderSection(String section, List<String> labels);

    IProductFullViewEdit verifyLabelsNotPresentUnderSection(String section, List<String> labels);

    IProductFullViewEdit verifyFieldTextUnderSectionForExpandedSection(String subsection, String fieldLabel, String fieldText);

    IProductFullViewEdit setProductNameAsReportedPressEnterAndVerifyEncodingMessage(String productNameAsReported);

    IProductFullViewEdit setActionTaken(String actionTaken);

    IProductFullViewEdit setNdcOrUniqueId(String value);

    IProductFullViewEdit waitUntilDisplayed();

    IProductFullViewEdit fillProductFields(ProductComponentModel product);

    IProductFullViewEdit verifyVaccinationDetailsFields(List<String> vaccinationDetailsFields);

    IProductFullViewEdit fillBestDoctor(String expectedValue);

    IProductFullViewEdit fillVaccinationFacility(String expectedValue);

    IProductFullViewEdit clickSaveAndNew();

    IProductFullViewEdit selectDeviceReportType(String value);

    IProductFullViewEdit closeErrorMessage();

    IProductFullViewEdit selectNFValues(String label, String nfValue);
}
