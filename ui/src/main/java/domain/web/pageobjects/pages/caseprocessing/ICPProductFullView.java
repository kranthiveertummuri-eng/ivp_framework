package domain.web.pageobjects.pages.caseprocessing;


public interface ICPProductFullView {

    ICPProductFullView clickOnEditButtonFullView();

    ICPProductFullView clickOnSaveButtonFullView();

    ICPProductFullView clickAdditionalInfoSection();

    ICPProductFullView clickSubstanceName();

    ICPProductFullView verifyProductIndication(String indicateValue);

    ICPProductFullView verifyFirstDoseDate(String firstDose);

    ICPProductFullView verifyLastDoseDate(String lastDose);

    ICPProductFullView verifyStrength(String strength);

    ICPProductFullView verifySubstanceInformationUnit(String substanceInfoUnit);

    ICPProductFullView verifySubstanceInformation(String substanceInfo);

    ICPProductFullView verifyProductIdentifier(String identifierValue);

    ICPProductFullView verifyProductType(String typeValue);

    ICPProductFullView verifyProductNameAsReported(String prodNameRepoValue);

    ICPProductFullView verifyProductName(String prodNameValue);

    ICPProductFullView verifyGenericName(String genericNameValue);

    ICPProductFullView verifyCountryWhereDrugobtained(String countryDrug);

    ICPProductFullView verifyDrugAuthorization(String drugAuthorization);

    ICPProductFullView verifyConcentration(String concentration);

    ICPProductFullView verifyConcentrationUnit(String concentrationUnit);

    ICPProductFullView verifyFormulationNF(String nfValue);

    ICPProductFullView verifyFormulation(String formulation);

    ICPProductFullView verifyActionTaken(String actionTaken);

    // Additional Information
    ICPProductFullView verifyManufacturer(String manufacturer);

    ICPProductFullView verifyLicenseCountryRegion(String licenseCountry);

    ICPProductFullView verifyMarketAuthorizationHolder(String holder);

    ICPProductFullView verifyLicenseType(String licenseType);

    ICPProductFullView verifyLicenseNumber(String licenseNumber);

    // Product Administration
    ICPProductFullView verifyFirstDoseNF(String nfValue);

    ICPProductFullView verifyFirstDose(String date);

    ICPProductFullView verifyLastDoseNF(String nfValue);

    ICPProductFullView verifyLastDose(String date);

    ICPProductFullView verifyCumulativeDosage(String dosage);

    ICPProductFullView verifyCumulativeDosageUnit(String dosageUnit);

    ICPProductFullView verifyCumulativeDosageToFirstEvent(String Dosage, String Unit);

    ICPProductFullView verifyCumulativeDosageToFirstEvent(String dosage);

    ICPProductFullView verifyGestationPeriodAtExposure(String value);

    ICPProductFullView verifyTimeBetweenFirstDose(String Time, String Unit);

    ICPProductFullView verifyTimeBetweenLastDose(String Time, String Unit);

    ICPProductFullView verifyCompoundedProduct_CB(String flag);

    ICPProductFullView verifyOTCProduct_CB(String flag);

    ICPProductFullView verifyGenericProduct_CB(String flag);

    ICPProductFullView verifyBiosimilarProduct_CB(String flag);

    ICPProductFullView expandAdditionalInformationSection();

    //Device layout:
    ICPProductFullView verifyBrandName(String brandName);

    ICPProductFullView verifyTypeOfDevice(String typeOfDevice);

    ICPProductFullView verifyModelNumber(String modalNum);

    ICPProductFullView verifyCatalogNumber(String catalogNum);

    ICPProductFullView verifyUniqueIdentifier(String uniqueIdentifier);

    //Vaccine Layout
    ICPProductFullView verifyVaccineType(String vaccineType);

    ICPProductFullView verifyFieldTextBySectionNameAndFieldName(String sectionName, String fieldName, String expectedText);

    ICPProductFullView clearProductFieldValue(String fieldName);

    ICPProductFullView clickOnCheckboxWithName(String checkboxName);

    ICPProductFullView clickOnSaveButtonAfterEditing();

    ICPProductFullView clickOnEditButton();

    ICPProductFullView setTypeOfDevice(String typeOfDevice);
    ICPProductFullView setModelNumber(String modelNumber);
    ICPProductFullView setManufacturerName(String manufacturerName);
    ICPProductFullView setConcentration(String concentration);
    ICPProductFullView setFormulation(String formulation);

    ICPProductFullView verifyThatSectionContainsRecordWithValueInField(String sectionName, String fieldName, String expectedText);
}
