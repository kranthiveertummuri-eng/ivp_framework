package domain.web.pageobjects.components.caseprocessing;

import com.codeborne.selenide.SelenideElement;
import io.restassured.response.Response;

import java.io.File;
import java.util.List;

public interface ICaseProcessingComponents<T> {

    T csrNavigationDropDownItem(String item);

    T selectItem(String item);

    T selectCheckbox(String checkboxName);

    T verifyCheckboxSelected(String checkboxName);

    T verifyCheckboxDeselected(String checkboxName);

    String getCaseJSONForCaseInSubmissionState(String caseNumber);

    Object closeAllCaseTabs();

    T selectItem(SelenideElement parent, String comboBoxLabelXpath, String item);

    T selectItem(SelenideElement parent, String comboUnitLabel, String comboValue, String comboUnit);

    T selectItem(SelenideElement parent, String comboBoxLabelXpath, String item, int index);

    T selectDeselectCheckbox(SelenideElement parent, String checkBoxLabelName, String item);

    T verifySelectDeselectCheckbox(SelenideElement parent, String checkBoxLabelName, String item);

    T nullFlavorToggleOnOff(String nfLabelName, String NFValue);

    T verifyTextInFullView(SelenideElement parent, String labelName, String value);
    T verifyTextFromInputTagInFullView(String labelName, String value);
    Object verifyPhoneNumberInFullView(SelenideElement parent, String labelName, String expValue);
    Object verifyEmailInFullView(SelenideElement parent, String labelName, String expValue);

    T verifyNumberInFullView(SelenideElement parent, String labelName, String value);
    T verifyTextInFullView(SelenideElement parent, String labelName, String value, int index);

    Object verifyDVCRuleInFullView(String labelName, String ruleTxt);


    Object verifyDVC(String labelName, String status, String text);

    Object verifyDVCErrorWarningCount(String errorOrWarningType, String count);

    T verifyComboUnitInFullView(SelenideElement parent, String labelName, String comboValue, String comboUnit);

    T verifyFieldDisabled(SelenideElement parent, String labelName);

    T clickGridNewButton(String labelName);

    Object clickEditButton();

    T clickGridLink(String labelName, String linkValue);

    Object verifyGridText(String labelName, String linkValue, String sectionName);

    Object verifyBlankGridTextValue(String labelName, String sectionName);

    Object verifyGridTextNotPresent(String labelName, String linkValue, String sectionName);

    Object verifyGridText(String labelName, String linkValue, String sectionName, int index);

    Object verifyGridSection(String section);

    T clickGridDeleteIcon(String labelName, String linkValue);

    Object verifyGridSortOrder(String section, List expected);

    Object selectPickList(String item);

    Object verifyNewButtonShouldNotBeAvailableOnGrid(String labelName);

    Object verifyDeleteButtonShouldNotAvailableOnGrid(String labelName);

    Object verifyEditButtonShouldNotAvailableOnGrid(String labelName);

    Object clickContinueButton();

    T clickGridEditIcon(String sectionName, String linkValue);

    Object clickOnEditButtonForRecordUnderSectionWithOrder(String sectionName, String recordName, int order);

    Object clickOnEditButtonForRecordUnderSectionWithValuesInTwoColumns(String section, String column1, String column1Value, String column2, String column2Value);

    Object clickOnRecordButtonUnderSectionWithValuesInTwoColumns(String section, String column1, String column1Value, String column2, String column2Value);

    Object clickOnRecordButtonForRecordUnderSectionWithOrder(String sectionName, String recordName, int order);

    Object expandSection(String sectionName);

    T clickOnSaveButtonFullView();

    T clickOnCancelButtonFullView();

    T clickOnSaveButtonOverlay();


    T clickOnCancelButtonOverlay();

    T clickOnEditButtonFullView();

    Object verifyCaseLandingModalHeaderNotPresent(String modalHeader);

    T verifyModalHeader(String modalHeader);

    Object verifyCaseLandingModalHeader(String modalHeader);

    Object autoEncoding(String label, String value);

    List<String> getNullFlavorOptions(String labelName);

    Object selectNullFlavorOptions(String nfLabelAPIName, String nfValue);

    Object clickGridReorderButton(String labelName);

    Object clickGridReorderSaveButton(String labelName);

    Object clickGridReorderCancelButton(String labelName);

    Object clickGridReorderCheckbox(String labelName, String linkValue, String selectDeselect);

    List<String> performReorderingRecords(String labelName, String[] linkValues, String reorderOption);

    List<String> getReorderLists(String labelName);

    Object verifyColumnTextFullView(SelenideElement parent, String expValue);

    ICaseProcessingComponents clickOnDocumentName();

    ICaseProcessingComponents clickOnDocumentNameAndSwitchToSecondTab();

    T clickOnButtonByFieldName(String fieldLabel, String fieldValue);

    Object clickProductSubsection();

    ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportHasTextEqualTo(String sectionName, String fieldName, int indexNumber, String textValue);

    ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportDoesntHaveTextEqualTo(String sectionName, String fieldName, int indexNumber, String textValue);

    ICaseProcessingComponents verifyThatFieldUnderSubSectionOfSummaryReportHasTextEqualTo(String sectionName, String subSectionName, String fieldName, int indexNumber, String textValue);

    ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportHasTextEqualTo(String sectionName, String fieldNameLine1, String fieldNameLine2, int indexNumber, String textValue);

    ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportIsPresent(String sectionName, String fieldNameLine1, String fieldNameLine2, int indexNumber);

    ICaseProcessingComponents verifyThatCaseJSONForCaseInSubmissionStateContains(String caseNumber, String fieldIndex, String expectedValue);

    ICaseProcessingComponents verifyThatCaseJSONContains(String caseJSON, String fieldIndex, String expectedValue);

    ICaseProcessingComponents verifyThatCaseJSONForCaseInDataEntryStateContains(String caseNumber, String fieldIndex, String expectedValue);

    ICaseProcessingComponents verifyThatCaseJSONForActiveCaseContains(String caseNumber, String fieldIndex, String expectedValue);

    ICaseProcessingComponents verifyThatCaseJSONForCaseInSubmissionStateDoesNotContainField(String intakeNumber, String fieldIndex);

    ICaseProcessingComponents verifyThatSectionWithNameDisplayedInSummaryReport(String sectionName);

    ICaseProcessingComponents verifyThatSubsectionWithNameDisplayedAfterSectionWithNameInSummaryReport(String sectionName, String subsectionName);

    ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportIsPresent(String sectionName, String fieldName, int indexNumber);

    ICaseProcessingComponents verifyThatFieldsUnderSectionOfSummaryReportArePresent(String sectionName, String[] fieldsNames);

    ICaseProcessingComponents verifyThatFieldUnderSectionOfSummaryReportIsNotPresent(String sectionName, String fieldName, int indexNumber);

    Object scrollToSection(String sectionName);

    ICaseProcessingComponents switchToFrameAndScrollViaSections(String[] sections);

    ICaseProcessingComponents switchToFrameAndScrollToSection(String sectionName);

    ICaseProcessingComponents expandAdditionalInformationSection();

    ICaseProcessingComponents verifyFieldLabelDisplayed(String... fieldLabels);

    ICaseProcessingComponents verifyFieldLabelDisplayedWithText(String... fieldLabels);

    ICaseProcessingComponents verifyFieldLabelSpanDisplayed(String... fieldLabels);

    ICaseProcessingComponents verifyFieldLabelSpanDisplayedWithText(String... fieldLabels);

    ICaseProcessingComponents verifyFieldLabelSpanDisplayedWithTextInDiv(String... fieldLabels);

    ICaseProcessingComponents verifyFieldLabelForEPADisplayed(String... fieldLabels);

    ICaseProcessingComponents closeTask();

    ICaseProcessingComponents verifyReporterText();

    ICaseProcessingComponents verifyProductTypeOfReportableEvent(String... reportableEventNames);

    ICaseProcessingComponents verifyCaseClassificationDetailsOnCaseUI(String option1, String option2, String option3, String option4, String option5);

    Object colorValidationForSummaryReport(String sectionName, String fieldName, int indexNumber);
    // ICaseProcessingComponents verifyDeltaJSONContains(String intakeNumber, String expectedValue, String user, String fieldValueFromCaseJSON);

    ICaseProcessingComponents verifyDeltaJSONContains(Response response, String expectedValue, String fieldValueFromCaseJSON);

    ICaseProcessingComponents verifyDeltaJsonForIntegerFields(Response response, String expectedValue, String fieldValueFromCaseJSON);

    ICaseProcessingComponents verifyDeltaJSONContainsBooleanValue(Response response, Boolean expectedValue, String fieldValueFromCaseJSON);

    ICaseProcessingComponents verifyDeltaJSONContainsKey(Response response, String fieldValue);

    ICaseProcessingComponents verifyDeltaJSONDoesNotContainsKey(Response response, String fieldValue);

    Response getDeltaJson(String intakeNumber, String user);

    Object verifyFieldsForSummaryReport(String section, String value);

    ICaseProcessingComponents clickOnProductInformation();

    ICaseProcessingComponents verifyTypeOfReportableEvent(String event1, String event2, String event3);

    ICaseProcessingComponents editProductNameReported(int row);

    ICaseProcessingComponents verifyOtherRemedialAction(String fieldName, String value);

    ICaseProcessingComponents verifyCaseClassificationPresentWithOrder(String caseClassification, int order);

    File downloadSummaryReport();

    ICaseProcessingComponents verifyCaseClassificationIsPresent(String caseClassification);

    ICaseProcessingComponents reorderSection(String section, String firstGridValue);

    ICaseProcessingComponents editSectionOnCaseProcessing(int row, String section);

    ICaseProcessingComponents verifyAgeAtVaccinationMergeData();

    ICaseProcessingComponents scrollIntoCaseSection(String section);

    ICaseProcessingComponents verifyDeltaJSONContainsNumericValue(Response response, int expectedValue, String fieldValueFromCaseJSON);

    ICaseProcessingComponents editEPARecords(int row);

    ICaseProcessingComponents verifyProductsDisplayedOnCaseUI(String fieldLabel, String fieldValue);

    ICaseProcessingComponents verifyConstituentInformationForProduct(String productName, String fieldName, String value);

    ICaseProcessingComponents editStudyRecords(String section, int row);

    ICaseProcessingComponents verifyStudyDisplayedOnCaseUI(String fieldLabel, String fieldValue);

    ICaseProcessingComponents verifyStudyArmAndStudyProduct(String fieldName, String value);

    ICaseProcessingComponents verifyClickOnCPMultiSettingCaseDropdown(String dropdownValue);

    ICaseProcessingComponents verifyActionCaseDelete();

    ICaseProcessingComponents verifyCaseDelete();

    ICaseProcessingComponents editPatientRecords(String section, int row);

    ICaseProcessingComponents verifyPatientDisplayedOnCaseUI(String fieldLabel, String fieldValue);

    ICaseProcessingComponents validateDeltaJSONContains(Response response, String expectedValue, String fieldValueFromCaseJSON);

    ICaseProcessingComponents verifyThatFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(String sectionName, String subsectionName, String fieldName, int columnIndex, String textValue);

    ICaseProcessingComponents verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(String sectionName, String subSectionName, String fieldName, String textValue);

    ICaseProcessingComponents verifyThatFieldLabelNotDisplayedUnderSubSectionOfSummaryReport(String subSectionName, String fieldLabel, int columnIndex);

    ICaseProcessingComponents verifySectionNotDisplayedOnReport(String sectionName);

    ICaseProcessingComponents verifyThatTwoLinedFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(String sectionName, String subSectionName, String fieldLabel1, String fieldLabel2, int indexNumber, String textValue);

    ICaseProcessingComponents verifyCountForItemsForSection(String labelName, int expectedItemsSize);

    Object verifyOrderOfComponentsInGridForModalWindow(String FirstGridLabelName, List list);

    ICaseProcessingComponents verifyDeltaJSONContainsRecordsAmount(Response response, int expectedValue, String fieldValueFromCaseJSON);
}
