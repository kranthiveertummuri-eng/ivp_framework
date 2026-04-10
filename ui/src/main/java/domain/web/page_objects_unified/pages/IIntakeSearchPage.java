package domain.web.page_objects_unified.pages;


import data.models.caseintake.InitialFollowUpComponentModel;
import data.picklists.CaseCategorySnowflake;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;

import java.util.List;

public interface IIntakeSearchPage {

    IIntakeSearchPage checkIncludeArchiveRecordsCheckbox();

    IIntakeSearchPage fillLiteratureAuthor(String Author);

    IIntakeSearchPage fillLiteratureTitle(String Title);

    IIntakeSearchPage fillLiteratureJournal(String Journal);

    IIntakeSearchPage fillLiteratureYear(String Year);

    IIntakeSearchPage fillLiteratureVolume(String Volume);

    IIntakeSearchPage fillLiteraturePages(String Pages);

    IIntakeSearchPage fillProductName(String ProductName);

    IIntakeSearchPage fillProductGenericName(String GenericName);

    IIntakeSearchPage fillLiteratureDigitalObjectIdentifier(String DigitalObjectIdentifier);

    IIntakeItemScreen openIntakeItem(String IntakeNumber);

    //CaseOverview fields
    IIntakeSearchPage fillOverviewCaseCategory(String CaseCategory);

    IIntakeSearchPage fillOverviewCaseType(String CaseType);

    IIntakeSearchPage fillOverviewLocalReceiptDate(String LocalReceiptDate);

    IIntakeSearchPage fillOverviewCountryOfIncidence(String CountryOfIncidence);

    IIntakeSearchPage fillOverviewManufacturerReceiptDate(String ManufacturerReceiptDate);

    IIntakeSearchPage fillOverviewCaseSeriousness(String CaseSeriousness);

    //PAtient fields
    IIntakeSearchPage fillPatientFirstName(String FirstName);

    IIntakeSearchPage fillPatientLastName(String LastName);

    IIntakeSearchPage fillPatientInitials(String Initials);

    IIntakeSearchPage fillPatientDateOfBirth(String DateOfBirth);

    IIntakeSearchPage fillPatientAgeAtOnset(String AgeAtOnset);

    IIntakeSearchPage fillPatientUnit(String Unit);

    IIntakeSearchPage fillPatientGender(String Gender);

    IIntakeSearchPage fillPatientSubjectID(String PatientSubjectID);

    //Event
    IIntakeSearchPage fillEventAsReported(String EventAsReported);

    IIntakeSearchPage fillEventPT(String PT);

    IIntakeSearchPage fillEventStartDate(String StartDate);

    //Study
    IIntakeSearchPage fillStudyProtocolID(String ProtocolID);

    //Reporter
    IIntakeSearchPage fillReporterFirstName(String ReporterFirstName);

    IIntakeSearchPage fillReporterLastName(String ReporterLastName);

    IIntakeSearchPage fillReporterInstitutionId(String ReporterLastName);

    IIntakeSearchPage fillReporterCountry(String country);

    IIntakeSearchPage fillReporterOrganisation(String organisation);

    //Reference
    IIntakeSearchPage fillReferencesType(String type);

    IIntakeSearchPage fillReferencesReferenceId(String referenceId);

    IIntakeSearchPage fillReferencesCaseNumber(String caseNumber);

    //checkbox
    IIntakeSearchPage fillIncludeArchiveRecords();

    //Buttons
    IIntakeSearchPage clickOnSearchButton();

    IIntakeSearchPage clickOnSearchButtonUntilIntakeIsPresent(String intakeNumber);

    IIntakeSearchPage clickOnClearButton();

    //Verify methods
    IIntakeSearchPage verifySearchButtonShouldBeDisabled();

    IIntakeSearchPage verifyRecordFound(String IntakeNumber);

    IIntakeSearchPage verifyRecordNotFound(String IntakeNumber);

    IIntakeSearchPage verifyRecords();

    IIntakeSearchPage verifyIncludeArchiveRecordsCheckboxShouldDisplay();

    IIntakeSearchPage verifyIncludeArchiveRecordsCheckboxIsNotChecked();

    IIntakeSearchPage verifyIncludeArchiveRecordsCheckboxIsChecked();

    IIntakeSearchPage caseOverviewCaseTypeShouldDisplay();

    IIntakeSearchPage caseOverviewCaseCategoryShouldDisplay();

    IIntakeSearchPage caseOverviewLocalReceiptDateShouldDisplay();

    IIntakeSearchPage caseOverviewCountryOfIncidenceShouldDisplay();

    IIntakeSearchPage caseOverviewIntakeStatusShouldDisplay();

    IIntakeSearchPage caseOverviewManufacturerReceiptDateShouldDisplay();

    IIntakeSearchPage caseOverviewCaseSeriousnessShouldDisplay();

    IIntakeSearchPage patientInitialShouldDisplay();

    IIntakeSearchPage patientFirstNameShouldDisplay();

    IIntakeSearchPage patientLastNameShouldDisplay();

    IIntakeSearchPage patientDateOfBirthShouldDisplay();

    IIntakeSearchPage patientAgeShouldDisplay();

    IIntakeSearchPage patientUnitShouldDisplay();

    IIntakeSearchPage patientGenderShouldDisplay();

    IIntakeSearchPage patientSubjectIDShouldDisplay();

    IIntakeSearchPage eventAsReportedShouldDisplay();

    IIntakeSearchPage eventMedDRAPTShouldDisplay();

    IIntakeSearchPage eventStartDateShouldDisplay();

    IIntakeSearchPage studyProtocolIDShouldDisplay();

    IIntakeSearchPage productNameShouldDisplay();

    IIntakeSearchPage productGenericNameShouldDisplay();

    IIntakeSearchPage reporterFirstNameShouldDisplay();

    IIntakeSearchPage reporterLastNameShouldDisplay();

    IIntakeSearchPage reporterCountryShouldDisplay();

    IIntakeSearchPage referenceTypeShouldDisplay();

    IIntakeSearchPage referenceIDShouldDisplay();

    IIntakeSearchPage caseNumberShouldDisplay();

    IIntakeSearchPage literatureAuthorShouldDisplay();

    IIntakeSearchPage literatureTitleShouldDisplay();

    IIntakeSearchPage literatureJournalShouldDisplay();

    IIntakeSearchPage literatureYearShouldDisplay();

    IIntakeSearchPage literatureVolumeShouldDisplay();

    IIntakeSearchPage literatureDigitalObjectIdentifierShouldDisplay();

    IIntakeSearchPage literaturePagesShouldDisplay();

    IIntakeSearchPage verifyClearButtonShouldBeDisabled();

    IIntakeSearchPage verifyClearButtonShouldBeEnabled();

    IIntakeSearchPage verifySearchButtonShouldBeEnabled();

    //Added by Chromium Team
    IIntakeSearchPage verifyTextboxEmpty();

    IIntakeSearchPage verifyTextboxLiteratureauthorEmpty();

    IIntakeSearchPage verifyDateEventStartDateEmpty();

    IIntakeSearchPage verifyDropdownOverviewIntakeStatusEmpty();

    IIntakeSearchPage verifyIntegerPatientAgeAtOnsetEmpty();

    IIntakeSearchPage verifyCheckboxIncludeArhciveEmpty();

    IIntakeSearchPage verifyTextboxReferenceEmpty();

    IIntakeSearchPage selectIntakeStatusData(String IntakeStatus);

    IIntakeSearchPage verifyMessageGridMorethan50Result();

    IIntakeSearchPage verifySelectedIntakeStatus(String expectedStatus);

    IIntakeSearchPage selectCaseCategory(String caseCategory);

    IIntakeSearchPage selectCaseType(String caseType);

    IIntakeSearchPage verifyMessageNoRecordFound();

    IIntakeSearchPage verifyListColumnsInIntakeSearch(List<String> expectedColumnValue);

    IIntakeSearchPage clickOnIntakeNumber();

    IIntakeSearchPage verifyIntakeNumberInNewTab();

    IIntakeSearchPage caseCategory(CaseCategorySnowflake caseCategoryValue, InitialFollowUpComponentModel initialFollowUpModel);

    IIntakeSearchPage verifyManufacturerReceiptDateResultGrid(String intakeId, String colName, String date);

    IIntakeSearchPage verifyGridValueForColumnOnIntakeSearch(String intakeNumber, String columnName, String columnValue);

    IIntakeSearchPage verifyPatientDateOfBirth(String DOB);

    IIntakeSearchPage verifyPatientFirstName(String name);

    IIntakeSearchPage verifyPatientLastName(String name);

    IIntakeSearchPage verifyPatientInitials(String initials);

    IIntakeSearchPage validateLocalReceiptDateFormat(String todaysdate);

    IIntakeSearchPage validateManufactureReceiptDateFormat(String todaysdate);

    IIntakeSearchPage verifyEventStartDate(String date);

    IIntakeSearchPage fillPatientDateOfBirth(String date, String month, String year);

    IIntakeSearchPage fillOverviewLocalReceiptDate(String date, String month, String year);

    IIntakeSearchPage fillOverviewManufacturerReceiptDate(String date, String month, String year);

    IIntakeSearchPage fillEventStartDate(String date, String month, String year);

    IIntakeSearchPage fillCaseCategory(String value);

    IIntakeSearchPage clearCaseSeriousness();

    IIntakeSearchPage verifyThatApplicationDropdownContainsOption(String optionNane);

    IIntakeSearchPage clickOnCaseTypeDropdown();

    IIntakeSearchPage clickOnPatientUse();

    IIntakeSearchPage clickOnCompassionateUse();

    IIntakeSearchPage verifyCaseCategory(String intakeNumber);

    IIntakeSearchPage verifyTextFieldShouldbeEmpty(String fieldname);

    IIntakeSearchPage verifyIntakeSearchPageIsLoaded();

    IIntakeSearchPage verifyIntakesInSearchResultsIgnoringOrder(List<String> expectedIntakes);

    IIntakeSearchPage verifyIntakesIncludedInSearchResultsIgnoringOrder(List<String> expectedIntakes);

    IIntakeSearchPage waitUntilIntakeAddedToSnowflakeDB(String intakeNumber);

    IIntakeSearchPage verifyThatDropdownContainsOptionAndSelect(String fieldname, String optionNane);

    IIntakeSearchPage setValueToInputField(String section, String fieldLabel, String text);

    IIntakeSearchPage verifyReporterFirstName(String name);

    IIntakeSearchPage verifyReporterLastName(String name);

    IIntakeSearchPage verifyReporterOrganisation(String organisation);
}
