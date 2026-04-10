package domain.web.page_objects_unified.pages;


import java.util.List;

public interface IProductFullView {

    IProductFullViewEdit clickOnEditButtonFullView();

    IProductFullView verifyTypeofReportableEventValue(String value);

    IProductFullView clickOnSaveButtonFullView();

    IProductFullView clickCPDBrowser();

    IProductFullView clickAdditionalInfoSection();

    IProductFullView clickSubstanceName();

    ISubstanceInformationFullViewPage clickOnSubstanceInGrid(String substanceName);

    IProductFullView verifyHierarchyFields(boolean isCoded);

    IProductFullView verifyProductIndication(String indicateValue);

    IProductFullView verifyFirstDoseDate(String firstDose);

    IProductFullView verifyLastDoseDate(String lastDose);

    IProductFullView verifyStrength(String strength);

    IProductFullView verifySubstanceInformationUnit(String substanceInfoUnit);

    IProductFullView verifyCorrectedDataDetails(String correctedDataDetails);

    IProductFullView verifyAdditionalManufacturerNarrative(String additionalManufacturerNarrative);

    IProductFullView verifyProductIdentifier(String identifierValue);

    IProductFullView verifyProductIdentifierinEdit(String identifierValue);

    IProductFullView verifyProductType(String typeValue);

    IProductFullView verifyProductNameAsReported(String prodNameRepoValue);

    IProductFullView verifyProductName(String prodNameValue);

    IProductFullView verifyGenericName(String genericNameValue);

    IProductFullView verifyApprovalNameIsNot(String approvalName);

    IProductFullView verifyClinicalName(String clinicalName);

    IProductFullView verifyLicenseCountry(String licenseCountryRegion);

    IProductFullView verifyApprovalName(String approvalName);

    IProductFullView verifyCountryWhereDrugobtained(String countryDrug);

    IProductFullView verifyDrugAuthorization(String drugAuthorization);

    IProductFullView verifyFormulationEDQM(String formulationEDQM);

    IProductFullView verifyConcentration(String concentration);

    IProductFullView verifyConcentrationUnit(String concentrationUnit);

    IProductFullView verifyFormulationNF(String nfValue);

    IProductFullView verifyComments(String comments);

    IProductFullView verifyTimeBetweenFirstDose(Double time, String unit);

    IProductFullView verifyTimeBetweenLastDose(Double time, String unit);

    IProductFullView verifyGestationPeriod(String period, String unit);

    IProductFullView verifyCompoundProduct(boolean isCompoundProduct);

    IProductFullView verifyOTCProduct(boolean isOTCProduct);

    IProductFullView verifyGenericProduct(boolean isGenericProduct);
    IProductFullView verifyInfusionDrug(boolean isInfusionDrug);

    IProductFullView verifyBiosimilarProduct(boolean isBiosimilarProduct);

    IProductFullView verifyInteraction(String interaction);

    IProductFullView verifyContraindicated(String contraindicated);

    IProductFullView verifyDrugNotAdministered(boolean drugNotAdministered);

    IProductFullView verifyMedicationError(boolean isMedicationError);

    IProductFullView verifyOffLabelUse(boolean isOffLabelUse);

    IProductFullView verifyMisuse(boolean isMisuse);

    IProductFullView verifyAbuse(boolean isAbuse);

    IProductFullView verifyOccupationalExposure(boolean occupationalExposure);

    IProductFullView verifyCounterfeit(boolean counterfeit);

    IProductFullView verifyExposureViaSemen(boolean exposureViaSemen);

    IProductFullView verifyOverdose(boolean isOverdose);

    IProductFullView verifyDrugTakenBeyondExpiryDate(boolean isDrugTakenBeyondExpiryDate);

    IProductFullView verifyFormulation(String formulation);

    IProductFullView verifyDrugAuthorizationCountry(String drugAuthorization);

    IProductFullView verifyActionTaken(String actionTaken);

    // Additional Information
    IProductFullView verifyManufacturer(String manufacturer);

    IProductFullView verifyLicenseCountryRegion(String licenseCountry);

    IProductFullView verifyMarketAuthorizationHolder(String holder);

    IProductFullView verifyLicenseCodeType(String licenseCodeType);

    IProductFullView verifyLicenseCodeTypeValueBelongsToLicenseCodeTypesList(List<String> licenseCodeTypes);

    IProductFullView verifyLicenseName(String licenseName);

    IProductFullView verifyLicenseNameValueBelongsToLicenseNamesList(List<String> licenseNames);

    IProductFullView verifyLicenseNumber(String licenseNumber);

    IProductFullView verifyLicenseNumberValueBelongsToLicenseNumbersList(List<String> licenseNumbers);

    IProductFullView verifyLicenseProductType(String licenseProductType);

    IProductFullView verifyMpId(String mpid);

    IProductFullView verifyMpIdVersionDateNumber(String mpidVersionDateNumber);

    // Product Administration
    IProductFullView verifyFirstDoseNF(String nfValue);

    IProductFullView verifyFirstDose(String date);

    IProductFullView verifyLastDoseNF(String nfValue);

    IProductFullView verifyLastDose(String date);

    IProductFullView verifyCumulativeDosage(String Dosage, String Unit);

    IProductFullView verifyCumulativeDosageToFirstEvent(String Dosage, String Unit);

    IProductFullView verifyTimeBetweenFirstDose(String Time, String Unit);

    IProductFullView verifyValueOfNumberField(String label, String value);

    IProductFullView verifyValueOfTextField(String label, String value);

    IProductFullView verifyVaccinationFacilityLabel();

    IProductFullView verifyVaccinationFacilityNFValue(String value);

    IProductFullView verifyProcodeValue(String value);

    IProductFullView verifyVaccinationFacilityValue(String value);

    IProductFullView verifyVaccinationFacilityTypeLabel();

    IProductFullView verifyWasTheDeviceLabeledSterile(boolean status);

    IProductFullView verifyDeviceReportTypeValue(String value);

    IProductFullView verifyWarningMessageForNonEvaluationJustification(String value);

    IProductFullView verifyWarningMessageForProductAdministrationField(String label, String errorMessage,boolean status);

    IProductFullView verifyNonEvaluationJustification(String value);

    IProductFullView verifyClassificationOfIncidentValue(String value);

    IProductFullView verifyAvailabilityDeviceForEvaluationValue(String value);

    IProductFullView verifyFormulationEDQMValue(String value);

    IProductFullView verifyContactNameValue(String value);

    IProductFullView verifyVaccinationFacilityTypeValue(String value);

    IProductFullView verifyMilitaryFlagLabel();

    IProductFullView verifyVaccinationFacilityTypeNFValue(String value);

    IProductFullView verifyMilitaryFlagValue(String value);

    IProductFullView verifyMilitaryFlagNFValue(String value);

    IProductFullView verifyTimeBetweenLastDose(String Time, String Unit);


    IProductFullView verifyCompoundedProduct_CB(String flag);

    IProductFullView verifyOTCProduct_CB(String flag);

    IProductFullView verifyGenericProduct_CB(String flag);

    IProductFullView verifyBiosimilarProduct_CB(String flag);

    IProductFullView expandAdditionalInformationSection();

    //Device layout:
    IProductFullView verifyBrandName(String brandName);


    IProductFullView verifyTypeOfDevice(String typeOfDevice);

    IProductFullView verifyModelNumber(String modalNum);

    IProductFullView verifyCatalogNumber(String catalogNum);

    IProductFullView verifyUniqueIdentifier(String uniqueIdentifier);

    IProductFullView verifyFieldUniqueIdentifierPresent();

    //Vaccine Layout
    IProductFullView verifyVaccineType(String vaccineType);


    IProductFullView verifyExpirationDate(String explantationDate);

    IProductFullView verifyDrugTakenBeyondExpiryDateLabel(String label);

    IProductFullView verifyCounterfeitLabel(String label);

    IProductFullView verifyTypeofReportableEventLabel();

    IProductFullView verifyBestDoctorLabel(String label);

    IProductFullView verifyImplantationDate(String implantationDate);

    IProductFullView verifyExplantationDate(String explantationDate);

    IProductFullView verifyWHODrugCodeValue(String value);

    IProductFullView verifyDateReturnedToManufacturing(String dateReturnedToManufacturing);

    IProductFullView verifyDeviceManufacturingDate(String deviceManufacturingDate);

    IProductFullView verifyDateReceivedByManufacture(String dateReceivedByManufacture);

    // Related lists
    IProductFullView verifyThatSubstanceInformationGridContainsItem(String substanceInformation);

    IProductFullView verifyThatProductIndicationGridContainsItem(String productIndication);

    IProductFullView verifyProductIndicationGridValues(List<String> indicationList);

    IProductFullView verifyThatDosageInformationGridContainsItem(String dosageInformation);

    IProductFullView verifyThatConstituentInformationGridContainsItem(String constituentInformation);

    IProductFullView verifyConstituentInformationGridValues(List<String> constituents);

    IProductFullView verifySubstanceInformationGridValues(List<String> substanceList);

    IProductFullView verifyThatConstituentInformationGridIsNotPresent();

    IProductFullView expandSubstanceInformation();

    IProductFullView verifyToolTip(String label, String toolTip);

    IProductFullView verifyDVCMessageForProductNameAsReported(String message, boolean status);

    IProductFullView verifyDVCMessageForProductType(String message, boolean status);

    IProductFullView clickOnViewAllSubstanceInformation();

    IProductFullView expand(String field);

    IProductFullView verifyJDrugCode(String jDrugCode);

    IProductFullView verifyGridContainsItem(String gridName, String columnName, String expectedValue);

    IQAInvestigationFullView clickOnQAInvestigationInGrid(String qaInvestigation);

    IQAInvestigationFullViewEdit clickNewQAInvestigations();

    IQAInvestigationFullViewEdit clickQAInvestigationEditIcon(String cellText);

    IProductDeviceCodesFullViewEdit clickNewProductDeviceCodes();

    IProductIndicationFullViewEdit clickNewProductIndication();

    IProductIndicationFullView clickOnIndicationInGrid(String indicationAsReported);

    IProductFullView clickOnConstituentInGrid(String constituentPart);

    IProdDosageFullViewEdit clickNewDosageInformation();

    IProdDosageFullViewEdit clickDosageInformationEditIcon(String cellText);

    IProdDosageFullView clickOnDosageInformationInGrid(String cellText);

    IProductFullView verifyAdditionalProductCategoriesGridSize(int recordsCount);

    IProductFullView verifyAdditionalProductCategoriesGridContainsItem(String productName);

    IProductFullView verifyLicenseProductTypeInAdditionalProductCategoriesGrid(String productName, String licenseProductType);

    IProductFullView verifyLabelsUnderSection(String section, List<String> labels);

    IProductFullView verifySectionIsVisible(String section);

    IProductFullView verifyLabelsNotPresentUnderSection(String section, List<String> labels);

    IProductFullView verifyActiveInAdditionalProductCategoriesGrid(String productName, String active);

    IProductFullView verifyAdditionalProductCategoriesGridColumns(List<String> gridColumns);

    IProductFullView verifyGridValueForSectionAndColumn(String section, String row, String column, String expectedValue);

    IProductFullView verifyGridRowDisplayedForSectionWithValuesInTwoColumns(String section, String column1, String column1Value, String column2, String column2Value);

    IProductFullView verifyGridEditButtonDisabledForSectionWithValuesInTwoColumns(String section, String column1, String column1Value, String column2, String column2Value);

    IProductFullView verifyGridValueForSectionAndColumnWithRowNumber(String section, String row, String column, int rowNumber, String expectedValue);

    IProductFullView verifyOtherUsageOfDevice(String otherUsageOfDevice);

    IProductFullView expandDosageInformation();

    void closeRecordTab();

    IProductFullView verifyTranslationButtonIsVisible(boolean isOn);

    IProductFullView clickOnTranslationButton();

    IProductFullView verifyTranslatedFields(List<String> fields);

    IProductFullView verifyNdcOrUniqueID(String value);
    IProductFullView closeSubstanceGridTab();

    IProductFullViewEdit verifyVaccinationDetailsFields(List<String> vaccinationDetailsFields);

    IProductFullView clickOnVaccineEventInformationNewButton();

    IProductFullView verifyNamePartInventedName(String inventedName);

    IProductFullView verifyNamePartScientificName(String scientificName);
    IProductFullView verifyNamePartTrademarkName(String trademarkName);
    IProductFullView verifyNamePartStrengthName(String strengthName);
    IProductFullView verifyNamePartFormName(String formName);
    IProductFullView verifyNamePartContainerName(String containerName);
    IProductFullView verifyNamePartDeviceName(String deviceName);
    IProductFullView verifyNamePartIntendedUseName(String intendedUseName);
    IProductFullView verifySubstanceStrength(String substanceName, String value);
    IProductFullView verifySubstanceStrengthUnit(String substanceName,String value);
    IProductFullView verifySubstanceTermIDVersion(String substanceName,String value);
    IProductFullView verifySubstanceTermID(String substanceName,String value);
}
