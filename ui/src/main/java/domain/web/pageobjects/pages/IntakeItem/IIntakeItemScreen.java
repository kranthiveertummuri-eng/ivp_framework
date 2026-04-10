package domain.web.pageobjects.pages.IntakeItem;

import data.enums.AppUser;
import data.models.caseintake.ProductComponentModel;
import domain.web.page_objects_unified.overlays.IArchiveJustificationOverlay;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.overlays.IntakeForm.ICaseEventSectionOverlay;
import domain.web.pageobjects.overlays.IntakeForm.ICreateNewCasePopup;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;
import domain.web.pageobjects.overlays.IntakeForm.IStudySectionOverlay;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.pages.caseprocessing.ICPProductFullView;

import java.util.List;
import java.util.Map;

public interface IIntakeItemScreen {

    String getIntakeStatus();

    IIntakeItemScreen clickOnPatientLink();

    String getIntakeItemNumber();

    String getCaseIntakeDivpcinNumber();

    String getCase();

    String getLocalReceiptDate();

    String getManufacturingReceiptDate();

    IStudySectionOverlay addNewStudySection();

    IIntakeItemScreen clickOnReporterGrid();

    IIntakeItemScreen clickOnNarrativeGrid();

    IRecordPageHeader<IIntakeItemScreen> recordPageHeader();

    IProductSectionOverlay addNewProductSection();


    //Wait For Condition Methods
    IIntakeItemScreen waitUntilInboxItemNumberIsDisplayed();

    IIntakeItemScreen waitForProductEncodingToBeDone();

    IIntakeItemScreen waitForEventEncodingToBeDone();

    IIntakeItemScreen verifyVaccineEventInformation();

    //Verify Condition Methods
    IIntakeItemScreen verifyUploadButtonSourceGroupSection();

    IIntakeItemScreen verifyUploadButtonNotDisplayed();

    IIntakeItemScreen verifyCaseNumberNotDisplay();

    IIntakeItemScreen verifyUploadButtonIsEnabled();

    IIntakeItemScreen verifyUploadButtonIsDisabled();

    IIntakeItemScreen verifyUpcomingOverviewTab();

    IIntakeItemScreen verifyUnarchivedSuccessMessage();

    IIntakeItemScreen verifyUnarchiveButtonNotDisplayed();

    IIntakeItemScreen verifyUnarchiveButtonDisplayed();

    IIntakeItemScreen verifyTaskWidgetDisplayed();

    IIntakeItemScreen verifyTaskDisplayed();

    IIntakeItemScreen verifySuccessMessage();

    IIntakeItemScreen verifySettingsDropDownShouldDisplay();

    IIntakeItemScreen closeTab();

    IIntakeItemScreen verifySettingsDropDownNotDisplayed();

    IIntakeItemScreen verifySettingOptionAvailableForIntakeSettings(List<String> expectedList);

    IIntakeItemScreen verifySeriousnessInEventProductAssessments(int row, String Seriousness);

    IIntakeItemScreen verifySameNameFileUploadMessage();

    IIntakeItemScreen verifyResultsInDeathShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyRequiringInterventionShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyReportSourceValueUnderSummarySection(String Value);

    IIntakeItemScreen verifyReportSourceUnderSummarySection();

    IIntakeItemScreen verifyReporterViewAllIsEnabled();

    IIntakeItemScreen verifyReporterValueTypeUnderSummarySection(String Value);

    IIntakeItemScreen verifyReporterTypeUnderSummarySection();

    IIntakeItemScreen verifyReporterTitleEditPage(String Title);

    IIntakeItemScreen verifyReporterTabHeader(String TabHeader);

    IIntakeItemScreen verifyReporterStateEditPage(String State);

    IIntakeItemScreen verifyReporterReorderShouldDisplay();

    IIntakeItemScreen verifyReporterReorderNotDisplayed();

    IIntakeItemScreen verifyReporterQualificationEditPage(String Qualification);

    IIntakeItemScreen verifyReporterQualification(int row, String Qualification);

    IIntakeItemScreen verifyReporterPostalCodeEditPage(String PostalCode);

    IIntakeItemScreen verifyReporterPhoneNumberEditPage(String PhoneNumber);

    IIntakeItemScreen verifyReporterOrganizationEditPage(String Organization);

    IIntakeItemScreen verifyReporterName(int row, String ReporterName);

    IIntakeItemScreen verifyReporterMiddleNameEditPage(String MiddleName);

    IIntakeItemScreen verifyReporterLastNameEditPage(String LastName);

    IIntakeItemScreen verifyReporterFirstNameEditPage(String FirstName);

    IIntakeItemScreen verifyReporterFaxNumberEditPage(String FaxNumber);

    IIntakeItemScreen verifyReporterEmailAddressEditPage(String EmailAddress);

    IIntakeItemScreen verifyReporterDepartmentEditPage(String Department);

    IIntakeItemScreen verifyReporterCountyEditPage(String County);

    IIntakeItemScreen verifyReporterCountry(int row, String ReporterCountry);

    IIntakeItemScreen verifyReporterContactForCorrespondenceEditPage(String ContactForCorrespondence);

    IIntakeItemScreen verifyReporterCityEditPage(String City);

    IIntakeItemScreen verifyReporterAddressEditPage(String Address);

    IIntakeItemScreen verifyReorderSuccessMessage();

    IIntakeItemScreen verifyReleaseHoldButtonIsEnabled();

    IIntakeItemScreen verifyRefresh();

    IIntakeItemScreen verifyReceiptDateValueUnderSummarySection(String Value);

    IIntakeItemScreen verifyReceiptDateUnderSummarySection();

    IIntakeItemScreen verifyProductViewAllIsEnabled();

    IIntakeItemScreen verifyProductReorderShouldDisplay();

    IIntakeItemScreen verifyProductReorderNotDisplayed();

    IIntakeItemScreen verifyProductNameInProduct(String ProductName);

    IIntakeItemScreen verifyProductNameInEventProductAssessments(int row, String EventName);

    IIntakeItemScreen verifyProductNameAsReported(int row, String ProductName);

    IIntakeItemScreen verifyProductIndicatorInProduct(String ProductIndicator);

    IIntakeItemScreen verifyProductIdentifierInProduct(String ProductIdentifier);

    IIntakeItemScreen verifyPrimarySuspectProductValueUnderSummarySection(String Value);

    IIntakeItemScreen verifyPrimarySuspectProductUnderSummarySection();

    IIntakeItemScreen verifyPrimaryReporter(int row);

    IIntakeItemScreen verifyPrimaryEventValueUnderSummarySection(String Value);

    IIntakeItemScreen verifyPrimaryEventUnderSummarySection();

    IIntakeItemScreen verifyPreviewIsEnabled(int row);

    IIntakeItemScreen verifyOwner(String OwnerName);

    IIntakeItemScreen verifyOverrideCaseSeriousnessShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyOnHoldButtonNotDisplayed();

    IIntakeItemScreen verifyOnHoldButtonIsEnabled();

    IIntakeItemScreen verifyNoRecordFoundInStudySection();

    IIntakeItemScreen verifyNoRecordFoundInProductSection();

    IIntakeItemScreen verifyNoRecordFoundInEventProductAssessments();

    IIntakeItemScreen verifyNonSeriousShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyNewTaskButtonDisplayed();

    IIntakeItemScreen verifyNewCaseCreated();

    IIntakeItemScreen verifyMultirowSections();

    IIntakeItemScreen verifyMedicallySignificantShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyMedicallyConfirmedShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyMarkAsInvalidButtonNotDisplayed();

    IIntakeItemScreen verifyMarkAsInvalidButtonIsEnabled();

    IIntakeItemScreen verifyLifeThreateningShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyIsTranslationRequiredNotDisplayed(int row);

    IIntakeItemScreen verifyIsTranslationRequiredIsEnabled(int row);

    IIntakeItemScreen verifyIsTranslationRequiredIsDisabled(int row);

    IIntakeItemScreen verifyIsRedactedNotDisplayed(int row);

    IIntakeItemScreen verifyIsRedactedIsEnabled(int row);

    IIntakeItemScreen verifyIsRedactedIsDisabled(int row);

    IIntakeItemScreen verifyInvalidJustificationShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyInvalidCaseDescriptionShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyIntakeStatus(String status);

    IIntakeItemScreen verifyIntakeOwner(String owner);

    IIntakeItemScreen verifyIntakeStatusEqualsTo(String status);

    IIntakeItemScreen getCaseNumber(AppUser appUser);

    IIntakeItemScreen verifyIntakeNumber(String intakeNumber);

    IIntakeItemScreen verifyIntakeComment(String comment);

    IIntakeItemScreen verifyIntakeColumnSourceDocumentSection(List<String> expectedSourceGroupColumn);

    IIntakeItemScreen verifyFieldsInUpcomingOverviewTab();

    IIntakeItemScreen verifyFieldsInMonthYearTab();

    IIntakeItemScreen verifyEventViewAllIsEnabled();

    IIntakeItemScreen verifyEventStartDate(String status);

    IIntakeItemScreen verifyEventReorderShouldDisplay();

    IIntakeItemScreen verifyEventReorderNotDisplayed();

    IIntakeItemScreen verifyEventPTInEventProductAssessments(int row, String EventName);

    IIntakeItemScreen verifyEventAsReported(int row, String EventName);

    IIntakeItemScreen verifyEditInitialFollowUpSectionNotDisplayed();

    IIntakeItemScreen verifyDuplicateSearchButtonIsEnabled();

    IIntakeItemScreen verifyDuplicateSearchButtonIsDisabled();

    IIntakeItemScreen verifyDocumentDisplayedInSourceDocuments(String documentName);

    IIntakeItemScreen verifyDisablingIncapacitatingShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyDateOfBirth(String status);

    IIntakeItemScreen verifyCSRValues(List<String> Values);

    IIntakeItemScreen verifyCreateNewCaseButtonNotDisplayed();

    IIntakeItemScreen verifyCreateNewCaseButtonIsEnabled();

    IIntakeItemScreen verifyCountryValueUnderSummarySection(String Value);

    IIntakeItemScreen verifyCountryUnderSummarySection();

    IIntakeItemScreen verifyCountryOfIncidenceShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyCongenitalAnomalyBirthDefectShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyCommentButtonDisplayed();

    IIntakeItemScreen verifyCausedProlongedHospitalizationShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyCausalityValueUnderSummarySection(String Value);

    IIntakeItemScreen verifyCausalityUnderSummarySection();

    IIntakeItemScreen verifyCaseValidityShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyCaseTypeShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyCaseSeriousShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyCaseNumberDisplay();

    IIntakeItemScreen verifyCaselevelSeriousnessCriteriaValueUnderSummarySection(String Value);

    IIntakeItemScreen verifyCaseLevelSeriousnessCriteriaUnderSummarySection();

    IIntakeItemScreen verifyCaseCategoryShouldDisplayedInCaseOverview();

    IIntakeItemScreen verifyArchivedFlagShouldNotDisplay();

    IIntakeItemScreen verifyArchivedFlagShouldDisplay();

    IIntakeItemScreen verifyArchiveButtonDisplayed();

    IIntakeItemScreen verifyArchiveButtonNotDisplayed();

    IIntakeItemScreen selectThirdReorderItemOnViewAll();

    IIntakeItemScreen selectThirdReorderItem();

    IIntakeItemScreen selectSecondReorderItem();

    IIntakeItemScreen reorderToTopOnViewAll();

    IIntakeItemScreen reorderToTop();

    IIntakeItemScreen reorderToBottom();

    IIntakeItemScreen refreshPage();

    IIntakeItemScreen refresh();

    IIntakeItemScreen getCaseNumber();

    IIntakeItemScreen fillJustificationForOverridingCaseSeriousness(String Justification);

    IIntakeItemScreen expandUpcomingOverdueTab();

    IIntakeItemScreen editReporter();

    IIntakeItemScreen clickOnProductLink();

    IIntakeItemScreen clickOnEditButtonForProductFromSection(String sectionName, String recordName);

    IIntakeItemScreen editProductRow(int row);

    IIntakeItemScreen openPatientRecord();

    IIntakeItemScreen editParent();

    IIntakeItemScreen editEvent();

    IIntakeItemScreen editNarrativeAndCaseComments();

    IIntakeItemScreen deleteProuctDetails();

    IIntakeItemScreen deletePatientDetails();

    IIntakeItemScreen deleteNarrativeAndCaseComments();

    IIntakeItemScreen closeTask();

    IIntakeItemScreen closeSplitScreen();

    //Click Methods
    IIntakeItemScreen clickSettingsDropDown();

    IIntakeItemScreen clickRecalculateWarningsButton();

    IIntakeItemScreen clickOnSaveButton();

    IIntakeItemScreen clickOnDCDEViewAll();

    IIntakeItemScreen verifyDCDEViewAllNotDisplayed();

    IIntakeItemScreen verifyDCDEViewAllDisplayed();

    IIntakeItemScreen clickOnReporterViewAll();

    IIntakeItemScreen clickOnReporterSaveButton();

    IIntakeItemScreen clickOnReporterReorderButton();

    IIntakeItemScreen clickOnReporterCancelButton();

    IIntakeItemScreen clickOnReleaseHoldButton();

    IIntakeItemScreen clickOnProductViewAll();

    IIntakeItemScreen clickOnProductSaveButtonOnViewAll();

    IIntakeItemScreen clickOnProductSaveButton();

    IIntakeItemScreen clickOnProductReorderButtonOnViewAll();

    IIntakeItemScreen clickOnProductReorderButton();

    IIntakeItemScreen clickOnProductCancelButton();

    IIntakeItemScreen clickOnEventViewAll();

    IIntakeItemScreen clickOnEventSaveButton();

    IIntakeItemScreen clickOnEventReorderButton();

    IIntakeItemScreen clickOnEventCancelButton();

    IDuplicateSearchPage clickOnDuplicateSearchButton();

    IIntakeItemScreen clickOnEditButton();

    IIntakeItemScreen clickCreateNewCaseButton();

    IIntakeItemScreen clickReprocessButton();

    IIntakeItemScreen clickCreateCasePopup();

    IIntakeItemScreen checkOverrideCaseSeriousness();

    IIntakeItemScreen checkNonSerious();

    IIntakeItemScreen checkMedicallySignificant();

    IIntakeItemPage verifyFieldISPresentInScreen(String field);


    IIntakeItemScreen manualEncodeAndSaveFirstProductFromSearchResults(String productNameAsReported);

    IIntakeItemScreen manualEncodeAndSaveFirstProductFromSearchResults(ProductComponentModel productModel);

    IIntakeItemScreen editProductClearFieldAndSave(String productNameAsReported, String fieldToClear);

    IIntakeItemScreen editProductAndSave(ProductComponentModel productModel);

    IIntakeItemScreen encodeStudyAndSave(String studyProtocolId, String studyArmName, String studyProductName);

    IIntakeItemScreen addEventAndSave(String eventNameAsReported);


    IIntakeItemScreen encodeEventAndSave(String eventNameAsReported);

    IChangeOwnerOverlay getChangeOwnerOverlay();

    ICaseEventSectionOverlay openEventDetails();

    ICaseEventSectionOverlay editEventSection();

    ICaseEventSectionOverlay addNewEventSection();

    ICaseEventSectionOverlay addNewEventSectionUPD();

    ICaseDetails caseDetailPage();

    IIntakeItemScreen selectCountryWhereDrugWasObtained(String Country);

    IIntakeItemScreen selectDrugAuthorizationCountry(String Country);

    IProductSectionOverlay setConcentration(String concentration);

    IProductSectionOverlay selectConcentrationUnit(String concentrationUnit);

    IProductSectionOverlay selectFormulation(String formulation);

    IIntakeItemScreen selectEditProductOne();

    IIntakeItemScreen selectEditProductTwo();

    IIntakeItemScreen addNewCompanyDiagnoses();

    ICPProductFullView openRecordUnderSectionByRecordNameAndSectionName(String sectionName, String recordName, String openedPageText);

    ICPProductFullView openRecordUnderSectionByRecordNameAndSectionNameAndOrder(String sectionName, String recordName, String openedPageText, int order);

    ICPProductFullView openRecordUnderSectionByRecordNameAndSectionNameInOpenedSection(String sectionName, String recordName, String openedPageText);

    ICPProductFullView openRecordUnderSectionByRowNumbedAndSectionName(String sectionName, int rowNumber, String openedPageText);

    String getMRDDate();

    IIntakeItemScreen verifyThatCaseTypeAndCaseCategoryDisplayed(String caseType, String caseCategory);

    IIntakeItemScreen verifyThatPatientWithNamePresent(String patientName);

    IIntakeItemScreen expandOrCollapseAllSections();

    ICPProductFullView openRecordForEPASection(int row);

    IIntakeItemScreen editProductNameReported(int row);

    IIntakeItemScreen clickOnHoldDropdown();

    IIntakeItemScreen verifyOptionsInOnHoldDropdown(String justificationEditedText);

    IIntakeItemScreen uploadAndVerifySampleFileAsAttachment();

    IIntakeItemScreen openAttachedFileAndChangeTypeTo(String attachmentName);

    IIntakeItemScreen verifyAttachmentType(String attachmentType);

    IIntakeItemScreen createCaseFromIntakeWithProceedAnyway();


    IIntakeItemScreen clickPopulateNullFlavor();

    IIntakeItemScreen createCaseFromIntakeWithoutProceedAnyway();


    IIntakeItemScreen createCaseFromIntakeWithoutProceedAnywayForCIOnly();

    IIntakeItemScreen createCaseFromIntakeWithProceedAnywayForCIOnly();

    ICreateNewCasePopup selectCreateCaseOptionInAction();

    ICreateNewCasePopup selectPopulateNF();

    IIntakeItemScreen createBasicProduct();

    IIntakeItemScreen createProductWithIndicatorAndName(String productIndicator, String productName);


    IIntakeItemScreen verifyIntakeItemsListViewPageIsDisplayed();

    IIntakeItemScreen clickOnViewIntakeErrorButton();

    IIntakeItemScreen verifyIntakeErrorMessage(String errorMessage);

    IIntakeItemScreen verifyThatSpinnerDisplayedForOnlyOneSection(String sectionName);

    IIntakeItemScreen editProduct();

    IIntakeItemScreen createBasicEvent(String event);

    IIntakeItemScreen createBasicStudy();

    IIntakeItemScreen closeIntakeErrorMessage();

    IIntakeItemScreen scrollIntoIntakeSection(String section);

    IIntakeItemScreen verifyCaseClassificationTitleIsPresent(String caseClassification);

    IIntakeItemScreen verifyFieldsContainWarnings(Map<String, String> fieldLabelsAndExpectedWarnings);

    IIntakeItemScreen verifyFieldsContainErrors(Map<String, String> fieldLabelsAndExpectedErrors);

    IIntakeItemScreen clickSettingsDropDownAndCreateNewCaseButton();

    IArchiveJustificationOverlay clickOnArchiveButton();

    IIntakeItemScreen verifyDCDEPanelDisplayedWithAllColumns();

    boolean verifyDCDEPanelHasFiveCasesWithPercentageInDescendingOrder();

    IIntakeItemScreen verifyDCDEPanelNotDisplayed();

    IIntakeItemScreen verifyScheduledCaseComparisonPanelNotDisplayed();

    IIntakeItemScreen clickOnRefreshButtonForScheduledCaseComparisonAndVerifyCaseOrIntakeDisplayedWithStatus(String caseNumber, String status);

    IIntakeItemScreen clickOnRefreshButtonForScheduledCaseComparisonAndVerifyRecordsNotGenerated();

    IIntakeItemScreen clickOnInProgressStatusAndVerifyDisplayedMessage(String caseNumber, String message);

    IIntakeItemScreen closePopup();

    IIntakeItemScreen clickOnCompareStatusOnScheduledCaseComparisonCard(String caseNumber);

    IIntakeItemScreen verifyDisplayedMessageOnComplexCaseComparisonScreenFeature(String message);

    IIntakeItemScreen verifyTaskOwner(String taskName, String text);
}
