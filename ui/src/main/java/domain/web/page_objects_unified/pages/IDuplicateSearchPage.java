package domain.web.page_objects_unified.pages;

import domain.web.pageobjects.overlays.IntakeForm.ICreateNewCasePopup;

import java.util.HashMap;
import java.util.List;

public interface IDuplicateSearchPage {

    ICaseComparisonPage proceedPotentialDuplicateComparison();

    ICaseComparisonPage clickPotentialDuplicateCompareButton();

    ICreateNewCasePopup clickOnCreateNewCaseButon();

    IDuplicateSearchPage cancelPotentialDuplicateComparison();

    IDuplicateSearchPage verifyDuplicateSearchTitle();

    IDuplicateSearchPage verifyCreateNewCaseButtonEnabled();

    IDuplicateSearchPage checkSimpleSearchCheckbox();

    IDuplicateSearchPage checkIncludeInvalidCasesCheckbox();

    IDuplicateSearchPage verifyIncludeInvalidCasesCheckbox();

    IDuplicateSearchPage uncheckSimpleSearchCheckbox();

    IDuplicateSearchPage clickOnSearchButton();

    IDuplicateSearchPage clickOnSearchButtonUntilCaseIsPresent(String caseNumber);

    IDuplicateSearchPage clickOnSearchButtonAndVerifyToastMessage(String message);

    IDuplicateSearchPage clickOnClearAllButton();

    ICaseComparisonPage clickOnCompareButton();

    ICaseComparisonPage clickOnCompareButtonForInvalidCase();

    String getPotentialDuplicatesCaseNumber();

    IDuplicateSearchPage verifyNoCasesMatchedMessageDisplay();

    IDuplicateSearchPage workflowStatusSimpleSearch(String statusToSearch);

    IDuplicateSearchPage verifyPotentialDuplicatesFound();

    IDuplicateSearchPage verifyPotentialDuplicatesNotFound();

    IDuplicateSearchPage verifySearchResultsNotDisplayed();

    IDuplicateSearchPage removeCaseCategory();

    IDuplicateSearchPage removeCaseType();

    IDuplicateSearchPage removeLocalReceiptDate();

    IDuplicateSearchPage removeCountryOfIncidence();

    IDuplicateSearchPage removePatientAge();

    IDuplicateSearchPage removePatientAgeUnit();

    IDuplicateSearchPage fillReporterFirstName(String FirstName);

    IDuplicateSearchPage removeReporterFirstName();

    IDuplicateSearchPage fillReporterLastName(String LastName);

    IDuplicateSearchPage removeReporterLastName();

    IDuplicateSearchPage fillEventAsReported(String LastName);

    IDuplicateSearchPage fillEventPT(String eventPT);

    IDuplicateSearchPage fillIVPCaseID(String IVPCaseID);

    IDuplicateSearchPage fillCaseNumber(String caseNumber);

    IDuplicateSearchPage selectProductName(String productName);

    IDuplicateSearchPage verifyGenericName(String expectedGenericName);

    IDuplicateSearchPage verifyPercentageResult(String percentageResult);

    IDuplicateSearchPage selectEventAsReported(String eventAsReported);

    IDuplicateSearchPage verifyPT(String expectedPT);

    IDuplicateSearchPage verifySearchButtonIsEnabled();

    IDuplicateSearchPage verifyCompareButtonIsEnabled();

    IDuplicateSearchPage verifyProductNameFirstRecord(String ProductName);

    IDuplicateSearchPage verifyEventAsReportedFirstRecord(String EventAsReported);

    IDuplicateSearchPage verifyReporterFirstNameFirstRecord(String ReporterFirstName);

    IDuplicateSearchPage verifyCreateNewCaseError(String messageToVerify);

    IDuplicateSearchPage verifyLiteratureSectionFieldsDisplayed();

    IDuplicateSearchPage removeStudyProtocolID();

    IDuplicateSearchPage removeEventAsReported();

    IDuplicateSearchPage removeEventPT();

    IDuplicateSearchPage removeEventStartDate();

    IDuplicateSearchPage removeLiteratureAuthor();

    IDuplicateSearchPage removeProductName();

    IDuplicateSearchPage removeProductGenericName();

    IDuplicateSearchPage verifyCaseNumberInSearchResults(String CaseNumber);

    IDuplicateSearchPage verifyCaseNotDisplayedInSearchResults(String caseNumber);

    IDuplicateSearchPage verifyTimeoutErrorNotDisplayed();

    IDuplicateSearchPage verifySearchParametersGridPresence(Boolean isDisplayed);

    IDuplicateSearchPage verifyAlertMessagePresence(String alertMessage, Boolean isDisplayed);

    String getPotentialDuplicatesCaseNumberList();

    IDuplicateSearchPage verifyPercentageOfMatchedCase(double MatchedCasePercentage);

    IDuplicateSearchPage verifyInclusionCriteriaOfMatchedCase(String InclusionCriteria);

    IDuplicateSearchPage verifyPatientIdInMatchedCase(String PatientID);

    IDuplicateSearchPage verifyCaseCategory(String CaseCategory);

    IDuplicateSearchPage verifyPrimaryReporter(String PrimaryReporter);

    IDuplicateSearchPage verifyPrimaryEvent(String PrimaryReporter);

    IDuplicateSearchPage verifyPrimaryProduct(String PrimaryProduct);

    IDuplicateSearchPage verifyIncludeMappedCategories_Chkbx();

    IDuplicateSearchPage checkIncludeMappedCategoriesCheckbox();

    IDuplicateSearchPage verifyResultGridColumnHeadersDisplay();

    IDuplicateSearchPage verifyPrimaryReporterPM(String PrimaryReporter);

    IDuplicateSearchPage verifyPrimaryEventPM(String PrimaryReporter);

    IDuplicateSearchPage verifyPrimaryProductPM(String PrimaryProduct);

    boolean verifyPercentageResultInDescendingOrder();

    IDuplicateSearchPage verifyIncludeMappedCategories_ChkbxNotPresent();

    IDuplicateSearchPage verifyThatIncludeMappedCategoriesIsNotChecked();

    IDuplicateSearchPage verifyDropdownProceedToMergeStatus();

    IDuplicateSearchPage verifyCaseType(String CaseType);

    IDuplicateSearchPage verifyCaseTypeAfterSimpleSearch(String CaseType);

    IDuplicateSearchPage selectCaseType(String CaseType);

    IDuplicateSearchPage selectCaseCategory(String CaseCategory);

    IDuplicateSearchPage verifyCaseCategoryColumns(List<String> expectedColumnValue);

    IDuplicateSearchPage verifyBlankSearchMessage();

    IDuplicateSearchPage verifyBlankSearchMessageIsNotDisplayed();

    IDuplicateSearchPage verifyBlankAgeOrAgeUnitMessage();

    IDuplicateSearchPage selectPatientAgeUnit(String Unit);

    IDuplicateSearchPage fillPatientAge(String Age);

    IDuplicateSearchPage fillLocalReceiptDate(String s);

    IDuplicateSearchPage verifyLocalReceiptDateFormat(String ReceiptDate);

    IDuplicateSearchPage fillLocalReceiptDateTextBox(String receiptDate);

    IDuplicateSearchPage fillPatientDOB(String DOB);

    IDuplicateSearchPage verifyPatientDOBFormat(String DOB);

    IDuplicateSearchPage fillEventStartDate(String StartDate);

    IDuplicateSearchPage verifyEventStartDate(String StartDate);

    IDuplicateSearchPage verifyInitialReceiptDateHeader(String header);

    IDuplicateSearchPage verifyPotentialDuplicateColumnHeaderNotPresent(String header);

    IDuplicateSearchPage closeDuplicateSearch();

    IDuplicateSearchPage fillLocalReceiptDate(String date, String month, String year);

    IDuplicateSearchPage checkIncludeDeletedCasesCheckbox();

    IDuplicateSearchPage verifyInvalidCasePopup();

    IDuplicateSearchPage verifyCancelButtonForInvalidCasePopup();

    IDuplicateSearchPage clickOkButtonForInvalidCasePopup();

    IDuplicateSearchPage clickOnCompareButtonInvalidCasesScenario();

    IDuplicateSearchPage checkIncludeAllReferencesCheckboxAndVerifyMessageDisplayed();

    IDuplicateSearchPage unCheckIncludeAllReferencesCheckboxAndVerifyMessageNotDisplayed();

    //IDuplicateSearchPage clickOnSearchButtonTesting();
    IDuplicateSearchPage launchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButton(String caseNumber, boolean shouldWaitForCCScreen);

    IDuplicateSearchPage selectCaseAndClickOnCompareButton(String caseNumber);

    IDuplicateSearchPage launchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerification(String caseNumber);

    IDuplicateSearchPage verifyDeleteCasePopup();

    IDuplicateSearchPage verifyCancelButtonForDeleteCasePopup();

    IDuplicateSearchPage clickOkButtonForDeleteCasePopup();

    IDuplicateSearchPage clickOnCompareButtonDeleteCaseScenario();

    IDuplicateSearchPage verifyPotentialDuplicatesAreNotFound(String caseID);

    IDuplicateSearchPage verifyPotentialDuplicatesAreFound(String caseID, String caseStatus);

    IDuplicateSearchPage verifyDeletedCaseStatusInTheGrid();

    IDuplicateSearchPage verifyCaseWithNumberHasDeletedStatus(String caseNumber);

    IDuplicateSearchPage verifyCaseWithNumberHasInvalidStatus(String caseNumber);

    IDuplicateSearchPage verifyPotentialDuplicateColumnValue(String column, String columnValue);

    IDuplicateSearchPage scrollAndVerifySection(String sectionName);

    IDuplicateSearchPage fillLiteratureAuthor(String author);

    IDuplicateSearchPage fillLiteratureTitle(String title);

    IDuplicateSearchPage fillLiteratureJournal(String journal);

    IDuplicateSearchPage fillLiteratureYear(String year);

    IDuplicateSearchPage fillLiteratureVolume(String volume);

    IDuplicateSearchPage fillLiteratureDigitalObjectIdentifier(String digitalObjectIdentifier);

    IDuplicateSearchPage fillLiteraturePages(String pages);

    IDuplicateSearchPage verifyPotentialDuplicateTextFields(String field, String value);

    IDuplicateSearchPage selectCaseByCaseNumber(String caseNumber);

    IDuplicateSearchPage waitUntilCaseAddedToSnowflakeDB(String caseNumber);

    IDuplicateSearchPage setValueToInputField(String fieldLabel, String text);

    IDuplicateSearchPage verifyResultTableContainsPartialTextByCaseNumber(String caseNumber, String partialText);

    IDuplicateSearchPage verifyInputFieldValueIsPresent(String section, String fieldLabel, String text);

    IDuplicateSearchPage removeReferenceType();

    IDuplicateSearchPage verifyThatDuplicateSearchScreenFieldsAreBlank();

    IDuplicateSearchPage fillProductName(String productName);

    IDuplicateSearchPage fillProductGenericName(String genericNamw);

    IDuplicateSearchPage fillStudyProtocolID(String protocolID);

    IDuplicateSearchPage fillOverviewLocalReceiptDate(String manufacturerReceiptDate);

    IDuplicateSearchPage fillCaseType(String country);

    IDuplicateSearchPage fillPatientSubjectID(String patientSubjectID);

    IDuplicateSearchPage fillPatientFirstName(String firstName);

    IDuplicateSearchPage fillPatientLastName(String lastName);

    IDuplicateSearchPage fillPatientInitials(String initials);

    IDuplicateSearchPage fillReporterCountry(String country);

    IDuplicateSearchPage expandViewAll();

    IDuplicateSearchPage verifyPotentialDuplicateColumnValue(String caseNumber, String column, String columnValue);

    IDuplicateSearchPage clickHotkeyToExpandCollapseSearchResults();

    IDuplicateSearchPage verifyIfSearchResultsIsExpanded(boolean isExpanded);

    IDuplicateSearchPage verifyIfSimpleSearchCheckboxIsVisible(boolean isVisible);

    IDuplicateSearchPage verifyIfIncludeInvalidCasesCheckboxIsVisible(boolean isVisible);

    IDuplicateSearchPage verifyIfIncludeDeletedCasesCheckboxIsVisible(boolean isVisible);

    IDuplicateSearchPage verifyIfIncludeAllReferencesCheckboxIsVisible(boolean isVisible);

    IDuplicateSearchPage verifyThatCaseNumberFieldIsVisible();

    IDuplicateSearchPage verifyThatAllReferencesCheckboxIsDisplayedBelowIncludeDeletedCasesCheckbox();

    IDuplicateSearchPage clickOnSearchResultsButton();

    IDuplicateSearchPage verifyDuplicateSearchResultGridDHaveColumn(String columns);

    IDuplicateSearchPage verifyDuplicateSearchResultGridDoesntHaveColumn(String columns);

    IDuplicateSearchPage verifyConfidenceScoresAreHigherThanOnDCDEScreen(double confidenceScore);

    IDuplicateSearchPage fillReporterOrganizationInstitution(String organization);

    IDuplicateSearchPage verifyWarningMessage(String message);

    IDuplicateSearchPage verifyFieldProtected(String section, String fieldName);

    IDuplicateSearchPage verifyReferenceTypeDropdownValuesAndCount(String fieldName, HashMap<String, Integer> options);

    IDuplicateSearchPage selectCodeListDropdownValueInSearchPage(String fieldName, String referenceTypeValue);

    IDuplicateSearchPage verifyTableColumns(List<String> columnList);

    IDuplicateSearchPage verifyDuplicateSearchDisplayed();

    IDuplicateSearchPage verifyColumnDisplayedAfterColumnOnDuplicateSearchGrid(String firstColumn, String secondColumn);

    IDuplicateSearchPage expandSearchFilters();
}
