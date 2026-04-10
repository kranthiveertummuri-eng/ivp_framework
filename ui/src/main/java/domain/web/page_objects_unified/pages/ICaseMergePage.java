package domain.web.page_objects_unified.pages;

import data.picklists.Section;

import java.util.List;

public interface ICaseMergePage {

    ICaseMergePage verifyCaseMergeTitle();

    ICaseMergePage verifyMergeWithCaseLabel(String section);

    ICaseMergePage verifyPatientMergeToggleButtonShouldDisplay(int row);

    ICaseMergePage verifyEventMergeToggleButtonShouldDisplay(int row);

    ICaseMergePage clickOnCancelButtonMerge();

    ICaseMergePage clickOkButtonInCancelComparison();

    ICaseMergePage clickCancelButtonInCancelComparison();

    ICaseMergePage verifyCancelComparisonMessage();

    ICaseMergePage verifyDuplicateSearchScreen();

    ICaseMergePage clickOnCreateFollowUp();

    ICaseMergePage clickOnCreateFollowUpAndAcceptPopUp();

    ICaseMergePage clickOnFollowUpPopUpCancel();

    ICaseMergePage verifyFollowUpWarningMessage();

    ICaseMergePage clickOnFollowUpPopUpOk();

    ICaseMergePage verifySectionToggleWarningMessage();

    ICaseMergePage verifyNotVisitedAllTheSectionsWarning();

    ICaseMergePage verifyCaseWillBeMergedWarning();

    ICaseMergePage clickOnReporterSectionToggle();

    ICaseMergePage clickCancelButtonInSectionToggleWarningMessage();

    ICaseMergePage verifyNotVisitedAllTheSectionsWarningAndClickOk();

    ICaseMergePage clickOkButtonInSectionToggleWarningMessage();

    ICaseMergePage verifyReporterSectionToggleIsInActive();

    ICaseMergePage verifyReporterSectionToggleIsActive();

    ICaseMergePage verifyEventSectionToggleIsActive();

    ICaseMergePage verifyCaseStatusInMergeScreen(String caseStatus);

    // event product assessment
    ICaseMergePage expandRelatednessDrugEvent(String rowNum);

    ICaseMergePage verifyProductEventAssessementHeading(String rowNum);

    ICaseMergePage verifyPDAssessmentEventAssessedShouldDisplayed();

    ICaseMergePage verifyPDAssessmentTimeIntervalBetweenSuspectDrugAdministrationStartDateAndEventStartDateShouldDisplayed();

    ICaseMergePage verifyPDAssessmentTimeIntervalBetweenSuspectDrugAdministrationStartDateAndEventStartDateUnitShouldDisplayed();

    ICaseMergePage verifyPDAssessmentTimeIntervalBetweenLastDoseAndEventStartDateShouldDisplayed();

    ICaseMergePage verifyPDAssessmentTimeIntervalBetweenLastDoseAndEventStartDateUnitShouldDisplayed();

    ICaseMergePage verifyPDAssessmentDidEventRecurOnReAdministrationShouldDisplayed();

    ICaseMergePage verifyPDAssessmentProductAssessedShouldDisplayed();

    ICaseMergePage verifyPDAssessmentReporterSourceOfCausalityShouldDisplayed();

    ICaseMergePage verifyPDAssessmentCausalityAssessmentMethodShouldDisplayed();

    ICaseMergePage verifyPDAssessmentReporterResultOfAssessmentShouldDisplayed();

    ICaseMergePage verifyPDAssessmentCompanySourceOfCausalityShouldDisplayed();

    ICaseMergePage verifyPDAssessmentCompanyResultOfAssessmentShouldDisplayed();

    ICaseMergePage verifyPDAssessmentEventOfReportedLocalLangaugeShouldDisplayed();

    // Patient & Patient sub-section :: Medical History SubSection
    ICaseMergePage expandPatientInformation(int row);

    ICaseMergePage clickPatientInformationSectionInactiveverifyPatientMergeToggleButtonAtFieldLevelForActiveToggle();

    ICaseMergePage verifyPatientMedicalHistorySubsection(String rowNum);

    ICaseMergePage expandPatientMedicalHistoryInformation(int row);

    ICaseMergePage verifyPatientMedicalConditionTypeShouldDisplay();

    ICaseMergePage verifyPatientMedicalStartDateShouldDisplay();

    ICaseMergePage verifyPatientMedicalEndDateShouldDisplay();

    ICaseMergePage verifyPatientMedicalConditionAsReportedShouldDisplay();

    ICaseMergePage verifyPatientMedicalCommentsShouldDisplay();

    ICaseMergePage verifyPatientMedicalFamilyHistoryShouldDisplay();

    ICaseMergePage verifyPatientMedicalContinuingShouldDisplay();

    ICaseMergePage verifyPatientMedicalHistoryMedDRAVersionShouldDisplay();

    // Narrative Section and Sub-section
    ICaseMergePage expandNarrativeSection(int row);

    ICaseMergePage verifyNarrativeSenderDiagnosisInformation(String rowNum);

    ICaseMergePage verifyToggleForNarrativeSubSectionIsDisabled(int row);

    ICaseMergePage verifyParentToggleForNarrativeSubSection(int row);

    ICaseMergePage verifyToggleForNarrativeSubSectionIsActive(int row);

    ICaseMergePage clickNarrativeSectionInactiveToggle(int row);


    // toggle for sub-section
    ICaseMergePage verifyToggleForPatientSubSectionIsDisabled(int row);

    ICaseMergePage verifyPatientSubSectionToggleIsInActive();

    ICaseMergePage clickPatientSubSectionToggle();

    ICaseMergePage clickPatientParentSubSectionToggle();

    // toggle for fields
    ICaseMergePage verifyToggleForReporterFirstNameIsEnabled();

    ICaseMergePage verifyToggleForReporterMiddleNameIsEnabled();

    ICaseMergePage verifyToggleForReporterLastNameIsEnabled();

    ICaseMergePage clickToggleInReporterFirstName();

    ICaseMergePage clickToggleInReporterMiddleName();

    ICaseMergePage verifyToggleForLabTestDateIsEnabled();

    ICaseMergePage verifyToggleForLabTestEvaluationIsEnabled();

    ICaseMergePage verifyToggleForLabTestResultNotesIsEnabled();

    ICaseMergePage clickToggleInLabTestDateToActive();

    ICaseMergePage clickToggleInLabTestDateToInActive();

    ICaseMergePage verifyToggleForLabTestDateIsDisabled();

    // section
    ICaseMergePage expandReporterSection(int row);

    ICaseMergePage expandLiteratureSection(int row);

    //gray scetion
    ICaseMergePage verifyReporterSectionMergeToggleButtonShouldNotPresent(int row);

    ICaseMergePage verifyLiteratureSectionMergeToggleButtonShouldNotPresent(int row);

    ICaseMergePage verifyReporterSectionMergeToggleButtonAtFieldLevelIsActiveAndDisabled(int row);

    ICaseMergePage verifyLiteratureSectionMergeToggleButtonAtFieldLevelIsActiveAndDisabled(int row);

    //
    ICaseMergePage verifyEventSectionMergeToggleButtonShouldBeInActive(int row);

    ICaseMergePage verifyProductSectionMergeToggleButtonShouldBeInActive(int row);

    ICaseMergePage verifyProductEventAssessmentSectionMergeToggleButtonShouldBeInActive(int row);

    ICaseMergePage expandEventSection(int row);

    ICaseMergePage expandProductSection(int row);

    ICaseMergePage expandProductEventAssessmentSection(int row);

    ICaseMergePage verifyMoveEventMergeToggleButtonToActiveAndCheckToggleAtFieldLevel(int row);

    ICaseMergePage verifyMoveEventMergeToggleButtonToInActiveAndCheckToggleAtFieldLevel(int row);

    ICaseMergePage verifyEventMergeToggleButtonAtFieldLevelForInActive(int row);

    ICaseMergePage verifyProductMergeToggleButtonAtFieldLevelForInActive(int row);

    ICaseMergePage verifyProductEventAssessmentMergeToggleButtonAtFieldLevelForInActive(int row);

    ICaseMergePage clickPatientInformationSectionInactiveToggle();

    ICaseMergePage expandStudySection(int row);

    ICaseMergePage expandPatientSection(int row);

    ICaseMergePage verifyPatientMergeToggleButtonAtFieldLevelForActive(int row);

    ICaseMergePage verifyStudyMergeToggleButtonAtFieldLevelForActive(int row);

    ICaseMergePage verifyNarrativeMergeToggleButtonAtFieldLevelForActive(int row);

    ICaseMergePage verifyMovePatientMergeToggleButtonToInActiveAndCheckToggleAtFieldLevel(int row);

    ICaseMergePage verifyMovePatientMergeToggleButtonToActiveAndCheckToggleAtFieldLevel(int row);

    ICaseMergePage verifyMovePatientMergeToggleButtonToInActiveOfAnyField(int row);

    ICaseMergePage verifyPatientSectionMergeToggleButtonShouldBeActive(int row);

    ICaseMergePage verifyStudySectionMergeToggleButtonShouldBeActive(int row);

    ICaseMergePage verifyNarrativeSectionMergeToggleButtonShouldBeActive(int row);

    ICaseMergePage clickPatientSubsectionHeaderMergeToggleButtonOnOff(int row);

    ICaseMergePage verifyPatientSubsectionMergeToggleButtonAtFieldLevelForActive(int row, String toggle);

    ICaseMergePage verifyPatientSectionFieldForGreen(int row, String FieldLabel);

    ICaseMergePage verifyPatientSectionFieldForGrey(int row, String FieldLabel);

    ICaseMergePage verifyPatientSubSectionFieldForGreen(int row, int subsectionRow, String FieldLabel);

    ICaseMergePage verifyPatientSubSectionFieldForGrey(int row, int subsectionRow, String FieldLabel);

    ICaseMergePage verifyPatientSubsectionHeaderMergeToggleButtonForActive(int row);

    ICaseMergePage verifyPatientSubsectionHeaderMergeToggleButtonForInActive(int row);

    //Added by Banupriya
    ICaseMergePage verifyCaseMergePrimaryReporterToggle();

    ICaseMergePage verifyCaseMergeProtectConfidentialityToggle();

    ICaseMergePage verifyCaseMergeLackOfEfficacyToggle();

    ICaseMergePage verifyCaseInfectionToggle();

    ICaseMergePage verifyReporterCheckbox();

    ICaseMergePage verifyEPACheckbox();

    ICaseMergePage verifyReporterSubsection();

    ICaseMergePage verifyEPASubsection();

    ICaseMergePage verifyClickOnSection(String sectionName);

    ICaseMergePage verifyCaseMergeDeviceEvaluatedByManufacturerToggle();

    ICaseMergePage verifyCaseMergeLabeledForSingleUseToggle();

    ICaseMergePage verifyCaseMergeCorrectedDataToggle();

    ICaseMergePage verifyCaseMergeAdditionalManufacturerNarrativeToggle();

    ICaseMergePage verifyExpandProductOne();

    ICaseMergePage verifyExpandProductTwo();

    ICaseMergePage verifyGestationPeriod();

    ICaseMergePage verifyProductCheckBox();

    ICaseMergePage verifyProductCheckBoxTwo();

    ICaseMergePage verifySaveButtonEditProduct();

    ICaseMergePage verifyCancelButton();

    ICaseMergePage verifyEventDiagnosisShouldMatch();

    ICaseMergePage verifyEventStartDateShouldMatch();

    ICaseMergePage verifyEventEndDateShouldMatch();

    ICaseMergePage verifyEventDurationShouldMatch();

    ICaseMergePage verifyMedtaLLTCodeShouldMatch();

    ICaseMergePage verifyPatientSection(int row);

    ICaseMergePage clickOnBellNotification();

    ICaseMergePage validateCaseMergeBellNotificationIsRecieved(String CaseNumber, String intakeItmeNumber);

    ICaseMergePage validateCaseUpdateBellNotificationIsNotRecieved(String CaseNumber);

    ICaseMergePage clickOnProductSectionToggle();

    ICaseMergePage verifySectionToggleIsDisabled(String sectionName);

    ICaseMergePage verifySectionToggleIsEnabled(String sectionName);

    ICaseMergePage verifyToggleIsEnabledForFields(Section section, String recordName, List<String> fields);

    ICaseMergePage verifyToggleIsDisabledAndCheckedForFields(Section section, String recordName, List<String> fields);

    ICaseMergePage verifyToggleIsDisabledForFields(Section section, String recordName, List<String> fields);

    ICaseMergePage verifyTwoLinedToggleIsDisabledForField(Section section, String recordName, String labelPartOne, String labelPartTwo);

    ICaseMergePage verifyTwoLinedToggleIsEnabledForField(Section section, String recordName, String labelPartOne, String labelPartTwo);
}
