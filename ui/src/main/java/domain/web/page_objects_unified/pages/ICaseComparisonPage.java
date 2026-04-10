package domain.web.page_objects_unified.pages;

import data.enums.Color;
import data.picklists.Section;
import domain.web.page_objects_unified.overlays.IAddJustificationOverlay;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public interface ICaseComparisonPage {

    IDuplicateSearchPage closeCaseComparison();

    String getSafetyCaseNumber();

    //Case Compare Overview
    ICaseComparisonPage clickOnCancelButtonMerge();

    ICaseComparisonPage verifyLegendPresent();

    ICaseComparisonPage verifyTimestamp();

    String getTimestamp();

    ICaseComparisonPage verifyLabelsOfReporter(List<String> listOfLabel);

    ICaseComparisonPage verifyLabelsOfPatient(List<String> listOfLabel);

    ICaseComparisonPage verifyLabelsOfEvent(List<String> listOfLabel);

    ICaseComparisonPage verifyLabelsOfLiterature(List<String> listOfLabel);

    ICaseComparisonPage verifyLabelsOfStudy(List<String> listOfLabel);

    ICaseComparisonPage verifyLabelsOfNarrative(List<String> listOfLabel);

    ICaseComparisonPage verifyLabelsOfProduct(HashMap<String, String> mapOfLabel, String sectionName);

    ICaseComparisonPage verifyElementStatus(String Element, String Status);

    ICaseComparisonPage selectRelationship(String relationship);

    ICaseComparisonPage selectRelationshipWithoutExpandingSections(String relationship);

    ICaseComparisonPage clickOnRelationshipDropdown();

    ICaseComparisonPage selectInactiveRelationship(String relationship);

    IDuplicateSearchPage clickOnCancelButtom();

    IAddJustificationOverlay clickOnSaveButton();

    ICaseComparisonPage expandEventSectionAndClickOnRow();

    ICaseComparisonPage clickOnSectionRow(String sectionName);

    ICaseComparisonPage clickOnPreviewDifferencesButton();

    ICaseComparisonPage verifyDifferenceReport();

    ICaseComparisonPage verifyViewDifferencesToggleButtonIsPresent();

    ICaseComparisonPage verifyViewDifferencesToggleButtonIsInactive();

    ICaseComparisonPage clickOnViewDifferencesToggleButton();

    ICaseComparisonPage clickOnOffViewDifferencesToggleButton();

    ICaseComparisonPage verifyRelationshipDrownDownIsPresent();

    ICaseComparisonPage verifyPreviewDifferencesButtonIsPresent();

    ICaseComparisonPage verifySaveButtonIsPresent();

    ICaseComparisonPage verifyCaseCompareTitleIsPresent();

    ICaseComparisonPage verifyCancelButtonIsPresent();

    ICaseComparisonPage verifyProductLabelIsPresent();

    ICaseComparisonPage verifyRecordShouldNotHaveHash(String section);

    ICaseComparisonPage verifyNoRecordAvailableIsPresentForSection(String section);

    ICaseComparisonPage verifyProductExistingCaseDataIsPresent(int row);

    ICaseComparisonPage verifyProductIntakeRecordDataIsPresent(int row);

    ICaseComparisonPage verifyFooterNewLegendIsPresent();

    ICaseComparisonPage verifyFooterChangedLegendIsPresent();

    ICaseComparisonPage verifyFooterMatchedLegendIsPresent();

    ICaseComparisonPage verifyFooterNoRecordAvailableLegendIsPresent();

    ICaseComparisonPage verifyNoDataAvailableColorCC();

    ICaseComparisonPage verifyProductIndicationInformation(String rowNum);

    //Reporter Section
    ICaseComparisonPage expandReporterSection(int row);

    ICaseComparisonPage closeReporterSection();

    ICaseComparisonPage verifyReporterTitleShouldNotMatch();

    ICaseComparisonPage verifyReporterTitleShouldMatch();

    ICaseComparisonPage verifyReporterFirstNameShouldMatch();

    ICaseComparisonPage verifyReporterFirstNameNFShouldPresentInNewCase();

    ICaseComparisonPage verifyReporterLastNameShouldPresentShouldMatch();

    ICaseComparisonPage verifyReporterLastNameShouldNotMatch();

    ICaseComparisonPage verifyReporterQualificationPresentShouldMatch();

    ICaseComparisonPage verifyReporterCountryInGreen();

    ICaseComparisonPage verifyReporterCountryShouldMatch();

    ICaseComparisonPage verifyReporterCountryInRed();

    ICaseComparisonPage verifyReporterCityInRed();

    ICaseComparisonPage verifyReporterCityInNewCase();

    ICaseComparisonPage verifyReporterMiddleNameInGreen();

    ICaseComparisonPage verifyCountOfReporterRecord(int count);

    ICaseComparisonPage verifyReporterRecordShouldNotMatch(int row);

    ICaseComparisonPage verifyReporterRecordInNewCase(int row);

    ICaseComparisonPage verifyReporterRecordMatchColor(int row);

    ICaseComparisonPage verifyLabelShouldDisplay(String Label);

    ICaseComparisonPage verifyReporterTitleShouldDisplay();

    ICaseComparisonPage verifyReporterFirstNameShouldDisplay();

    ICaseComparisonPage verifyReporterMiddleNameShouldDisplay();

    ICaseComparisonPage verifyReporterLastNameShouldDisplay();

    ICaseComparisonPage verifyReporterOrganizationShouldDisplay();

    ICaseComparisonPage verifyReporterDepartmentShouldDisplay();

    ICaseComparisonPage verifyReporterStreetAddressShouldDisplay();

    ICaseComparisonPage verifyReporterCityShouldDisplay();

    ICaseComparisonPage verifyReporterPostalCodeShouldDisplay();

    ICaseComparisonPage verifyReporterPhoneNumberShouldDisplay();

    ICaseComparisonPage verifyReporterCountryShouldDisplay();

    ICaseComparisonPage verifyReporterQualificationShouldDisplay();

    ICaseComparisonPage verifyReporterSectionIsDisplay();

    ICaseComparisonPage verifyReporterFirstNameNFValueInGreen(String NFValue);

    ICaseComparisonPage verifyReporterLastNameNFValueInGreen(String NFValue);

    ICaseComparisonPage verifyReporterQualificationNFValueInGreen(String NFValue);
    //Case assessment section matchingcriteria

    ICaseComparisonPage verifyLabelOfMedraLLTEvent1(String code);

    ICaseComparisonPage verifyLabelOfMedraLLTEvent2(String code);

    ICaseComparisonPage verifyCaseNarrativeShouldMatch();

    ICaseComparisonPage verifyNarrativeSupplementShouldMatch();

    ICaseComparisonPage verifyReporterCommentsMatch();

    ICaseComparisonPage verifyCompanyCommentsMatch();

    ICaseComparisonPage verifyanalysisofSimilareventsMatch();

    ICaseComparisonPage verifyCompanyDiagnosysShouldMatch(int row);

    ICaseComparisonPage verifyCompanyDiagnosysShouldNotMatch(int row);

    ICaseComparisonPage verifyReporterCommentsShouldMatch(int row);

    ICaseComparisonPage verifyReporterCommentsShouldNotMatch(int row);

    //Literature section MatchingCriteria

    ICaseComparisonPage verifyAutorNameShouldMatch();

    ICaseComparisonPage verifyTitleShouldMatch();

    ICaseComparisonPage verifyJournalNameShouldMatch();

    ICaseComparisonPage verifyYearShouldMatch();

    ICaseComparisonPage verifyVolumeShouldMatch();

    ICaseComparisonPage verifyPagesShouldMatch();

    ICaseComparisonPage verifyDigitalObjectIdentifier();

    //Case OVerview Matching criteria
    ICaseComparisonPage verifyCaseValidityShouldMatch();

    ICaseComparisonPage verifyCaseTypeMatch();

    ICaseComparisonPage verifycaseCategoryMatch();

    ICaseComparisonPage verifycaseSeriousnessMatch();

    ICaseComparisonPage verifyoverrideCaseSeriousnessMatch();

    ICaseComparisonPage verifymedicallySignificantMatch();

    ICaseComparisonPage verifyrequiringInvestigationMatch();

    ICaseComparisonPage verifycausedProlongedHospitalizationMatch();

    //Product section matching criteria
    ICaseComparisonPage verifyproductNameGrey();

    ICaseComparisonPage verifyproductNameAsReportedGrey();

    ICaseComparisonPage verifyproductIndicatorGrey();

    ICaseComparisonPage verifyproductTypeGrey();

    //Event section-Matching criteria
    ICaseComparisonPage verifyEventAsreportedShouldMatch();

    ICaseComparisonPage verifyMedtaLLTCodeShouldMatch();

    ICaseComparisonPage verifyOutcomeShouldMatch();

    //Event -Product assessment section matching criteria

    ICaseComparisonPage verifyEPA_ProductnameAsReported();

    ICaseComparisonPage verifyEPA_ProductName();

    ICaseComparisonPage verifyEPA_MedraLLTCode();

    ICaseComparisonPage verifyEPA_EventAsReported();

    //Patient Section
    ICaseComparisonPage expandPatientSectionAndClickOnRow(int row);

    ICaseComparisonPage expandCaseAssessmentSectionAndClickOnRow();

    ICaseComparisonPage verifyPatientAgeShouldMatch();

    ICaseComparisonPage verifyPatientAgeShouldNotMatch();

    ICaseComparisonPage verifyPatientAgeUnitShouldMatch();

    ICaseComparisonPage verifyPatientNameShouldNotPresentInNewCase();

    ICaseComparisonPage verifyPatientAgeInNewCase();

    ICaseComparisonPage verifyPatientGenderMatch();

    ICaseComparisonPage verifyPatientWeightInNewCase();

    ICaseComparisonPage verifyPatientBirthDateNFShouldNotPresentInNewCase();

    ICaseComparisonPage verifyPatientBirthDateShouldDisplay();

    ICaseComparisonPage verifyPatientBirthDateNFShouldDisplay();

    ICaseComparisonPage verifyPatientAgeShouldDisplay();

    ICaseComparisonPage verifyPatientAgeUnitShouldDisplay();

    ICaseComparisonPage verifyPatientAgeGroupShouldDisplay();

    ICaseComparisonPage verifyPatientWeightShouldDisplay();

    ICaseComparisonPage verifyPatientHeightShouldDisplay();

    ICaseComparisonPage verifyPatientGenderShouldDisplay();

    ICaseComparisonPage verifyPatientMergeToggleButtonShouldDisplay(int row);

    ICaseComparisonPage verifyEventMergeToggleButtonShouldDisplay(int row);

    ICaseComparisonPage verifyCaseOverviewMergeToggleButtonShouldDisplay(int row);

    ICaseComparisonPage verifyPatientSectionIsDisplay();

    ICaseComparisonPage verifyPatientWeightUnitShouldDisplay();

    ICaseComparisonPage verifyPatientHeightUnitShouldDisplay();

    ICaseComparisonPage verifyPatientRecordNotMatchColor(int row);

    ICaseComparisonPage verifyPatientRecordInNewCaseColor(int row);

    ICaseComparisonPage verifyPatientRecordHasRedBackground(int row);

    ICaseComparisonPage verifyPatientRecordShouldMatch(int row);

    ICaseComparisonPage verifyPatientGestationPeriodShouldDisplay();

    ICaseComparisonPage verifyPatientGestationPeriodUnitShouldDisplay();

    ICaseComparisonPage verifyPatientLMPDateShouldDisplay();

    //Patient Medical History SubSection
    ICaseComparisonPage verifyPatientMedicalHistorySubsection(String rowNum);

    ICaseComparisonPage expandPatientMedicalHistoryInformation(int row);

    ICaseComparisonPage verifyPatientMedicalConditionTypeShouldDisplay();

    ICaseComparisonPage verifyPatientRaceShouldDisplay();

    ICaseComparisonPage verifyPatientMedicalStartDateShouldDisplay();

    ICaseComparisonPage verifyPatientMedicalEndDateShouldDisplay();

    ICaseComparisonPage verifyPatientMedicalConditionAsReportedShouldDisplay();

    ICaseComparisonPage verifyPatientMedicalCommentsShouldDisplay();

    ICaseComparisonPage verifyPatientMedicalFamilyHistoryShouldDisplay();

    ICaseComparisonPage verifyPatientMedicalContinuingShouldDisplay();

    ICaseComparisonPage verifyPatientMedicalHistoryMedDRAVersionShouldDisplay();

    ICaseComparisonPage ClickOnCloseButton();

    ICaseComparisonPage verifyFooterRowsColors(Section section, Map<Integer, Color> footerRowsColors);

    ICaseComparisonPage verifyFooterColorWithoutRowNumber(String section, String footer);

    //Patient Lab Test SubSection
    ICaseComparisonPage expandPatientLabTest(int row);

    ICaseComparisonPage verifyPatientLabTestDateShouldDisplay();

    ICaseComparisonPage verifyPatientLabTestToBeCodedShouldDisplay();

    ICaseComparisonPage verifyPatientLabTestLLTShouldDisplay();

    ICaseComparisonPage verifyPatientLabTestEvaluationShouldDisplay();

    ICaseComparisonPage verifyPatientLabTestResultShouldDisplay();

    ICaseComparisonPage verifyPatientLabTestResultUnitShouldDisplay();

    ICaseComparisonPage verifyPatientLabTestResultNotesShouldDisplay();

    ICaseComparisonPage verifyPatientLabTestNormalRangeLowShouldDisplay();

    ICaseComparisonPage verifyPatientLabTestNormalRangeHighShouldDisplay();

    ICaseComparisonPage verifyPatientLabTestMoreInformationAvailableShouldDisplay();

    ICaseComparisonPage verifyPatientLabTestRelCmntForLabTestRsltShouldDisplay();

    //Product Section
    //ICaseComparisonPage verifyProductConcentrationShouldDisplay();
    //ICaseComparisonPage verifyProductConcentrationUnitShouldDisplay();
    ICaseComparisonPage verifyProductCumulativeDosageShouldDisplay();

    ICaseComparisonPage verifyProductCumulativeDosageUnitShouldDisplay();

    ICaseComparisonPage verifyProductActionTakenShouldDisplay();


    // Product sub-section

    ICaseComparisonPage expandProductSectionAndSelectRecord(int row);

    ICaseComparisonPage expandReporterSectionAndSelectRecord(int row);

    ICaseComparisonPage closeProductSection();

    ICaseComparisonPage verifyExistingAndIntakeRecord(int row);

    ICaseComparisonPage verifyMergeWithCaseRecordForProduct(int row);

    ICaseComparisonPage verifyProductSectionNotDisplayed();

    ICaseComparisonPage verifySectionNotDisplayed(String sectionName);

    ICaseComparisonPage verifyProductNameNotDisplayed();

    ICaseComparisonPage verifyProductRecordNotMatchColor(int row);

    ICaseComparisonPage verifyProductRecordInNewCaseColor(int row);

    ICaseComparisonPage verifyProductNameShouldMatch();

    ICaseComparisonPage verifyMatchProductNameShouldNotDisplay();

    ICaseComparisonPage verifyProductNameMatchColor();

    ICaseComparisonPage verifyProductDrugTypeShouldNotMatch();

    ICaseComparisonPage verifyProductDrugNotMatchColor();

    ICaseComparisonPage verifyProductCountryShouldPresentInNewCase();

    ICaseComparisonPage verifyProductCountryPresentInNewCaseColor(int row);

    ICaseComparisonPage verifyProductDrugShouldNotMatch(int row);

    ICaseComparisonPage verifyProductDrugInNewCase(int row);

    ICaseComparisonPage verifyProductDrugShouldMatch(int row);

    ICaseComparisonPage verifyProductDrugTypeShouldDisplay();

    ICaseComparisonPage verifyProductCountryObtainedShouldDisplay();

    ICaseComparisonPage verifyProductDrugLicenseCountryShouldDisplay();

    ICaseComparisonPage verifyProductFormulationShouldDisplay();

    ICaseComparisonPage verifyProductSectionIsDisplay();

    ICaseComparisonPage verifyEPASectionIsDisplay();

    ICaseComparisonPage verifySubstanceSection();

    ICaseComparisonPage verifyDosageSection();

    ICaseComparisonPage verifyDosageLotSection();

    ICaseComparisonPage verifyBatchInformationSection();

    ICaseComparisonPage verifyIndicationSection();


    ICaseComparisonPage verifyProductIndicationAsReportedShouldDisplay();

    ICaseComparisonPage verifyProductIndicationMeddraLLTShouldDisplay();

    ICaseComparisonPage verifyProductSubstanceRecordInNewCaseColor(int row);

    ICaseComparisonPage verifyProductSubstanceNameShouldDisplay();

    ICaseComparisonPage verifyProductSubstanceStrengthShouldDisplay();

    ICaseComparisonPage verifyProductSubstanceStrengthUnitShouldDisplay();

    ICaseComparisonPage verifyProductDoseShouldDisplay();

    ICaseComparisonPage verifyProductDoseUnitShouldDisplay();

    ICaseComparisonPage verifyProductDrugFrequencyShouldDisplay();

    ICaseComparisonPage verifyProductDrugFrequencyUnitShouldDisplay();

    ICaseComparisonPage verifyProductFrequencyShouldDisplay();

    ICaseComparisonPage verifyProductDosageTextShouldDisplay();

    ICaseComparisonPage verifyProductRouteOfAdministrationShouldDisplay();

    ICaseComparisonPage verifyProductParentRouteOfAdministrationShouldDisplay();

    ICaseComparisonPage verifyProductFirstDoseDateShouldDisplay();

    ICaseComparisonPage verifyProductLastDoseDateShouldDisplay();

    ICaseComparisonPage verifyProductBatchLotNumberShouldDisplay();

    ICaseComparisonPage verifyProductRecordShouldMatch(int row);

    ICaseComparisonPage verifyProductTypeShouldNotMatch(int row);

    ICaseComparisonPage verifyPatientSectionNotDisplayed();

    ICaseComparisonPage verifyReporterSectionNotDisplayed();

    //Vaccine Field Sequence and Labels
    ICaseComparisonPage verifyProductIndicatorShouldDisplay();

    ICaseComparisonPage verifyProductTypeShouldDisplay();

    ICaseComparisonPage verifyProductNameAsReportedShouldDisplay();

    ICaseComparisonPage verifyProductNameShouldDisplay();

    ICaseComparisonPage verifyGenericNameShouldDisplay();

    ICaseComparisonPage verifyVaccineTypeShouldDisplay();

    ICaseComparisonPage verifyRouteOfAdministration();

    ICaseComparisonPage verifyVaccinationSiteShouldDisplay();

    ICaseComparisonPage verifyConcentrationShouldDisplay();

    ICaseComparisonPage verifyConcentrationUnitShouldDisplay();

    ICaseComparisonPage verifyFormulationShouldDisplay();

    ICaseComparisonPage verifyNumberOfDosesShouldDisplay();

    ICaseComparisonPage verifyVaccinePurchasedByShouldDisplay();

    ICaseComparisonPage verifyManufacturerNumberShouldDisplay();

    ICaseComparisonPage verifyManufacturerShouldDisplay();

    ICaseComparisonPage verifyMarketAuthorizationHolderShouldDisplay();

    ICaseComparisonPage verifyLicenseTypeShouldDisplay();

    ICaseComparisonPage verifyLicenseNumberShouldDisplay();

    ICaseComparisonPage verifyFirstDoseShouldDisplay();

    ICaseComparisonPage verifyGestationPeriodAtExposureShouldDisplay();

    ICaseComparisonPage verifyGestationPeriodAtExposureUnitShouldDisplay();

    ICaseComparisonPage verifyBatchLotNumberShouldNotMatch();

    ICaseComparisonPage verifyDosageInformationShouldNotMatch();

    ICaseComparisonPage verifyDosageInformationShouldMatch();

    ICaseComparisonPage verifyBatchLotNumberShouldMatch();

    ICaseComparisonPage verifyCaseOverviewShouldMatch();

    ICaseComparisonPage verifyCaseOverviewShouldNotMatch();

    ICaseComparisonPage verifyDrugSubstanceShouldMatch();

    ICaseComparisonPage verifyDrugSubstanceShouldNotMatchGreen();

    ICaseComparisonPage verifyDrugSubstanceShouldNotMatchRed();

    ICaseComparisonPage verifyRemedialActionShouldNotMatchGreen();

    ICaseComparisonPage verifyRemedialActionShouldMatch();

    ICaseComparisonPage verifyRemedialActionShouldNotMatchRed();

    //Event Section
    ICaseComparisonPage expandEventSectionAndClickOnRow(int row);

    ICaseComparisonPage closeEventSection();

    ICaseComparisonPage verifySaveButtonIsDisabled();

    ICaseComparisonPage verifyRelationshipDrownDownIsNotPresent();

    ICaseComparisonPage verifyEventLLTShouldMatch();

    ICaseComparisonPage verifyEventLLTShouldNotMatch();

    ICaseComparisonPage verifyEventResultInDeathShouldNotPresentInNewCase();

    ICaseComparisonPage verifyEventCountryInNewCase();

    ICaseComparisonPage verifyEventShouldNotMatch(int row);

    ICaseComparisonPage verifyEventShouldMatch(int row);

    ICaseComparisonPage verifyStartDateOfEventNotMatch();

    ICaseComparisonPage verifyEventAsReportedShouldMatch();

    ICaseComparisonPage verifyStartDateOfEventNFShouldPresentInNewCase();

    ICaseComparisonPage verifyEventSectionIsDisplay();


    ICaseComparisonPage verifyEventSectionNotDisplayed();

    ICaseComparisonPage verifyEventReportedShouldDisplay();

    ICaseComparisonPage verifyEventLLTShouldDisplay();

    ICaseComparisonPage verifyTermHighlightedByTheReporter();

    ICaseComparisonPage verifyEventResultsInDeathShouldDisplay();

    ICaseComparisonPage verifyEventLifeThreateningShouldDisplay();

    ICaseComparisonPage verifyEventCausedHospitalizationShouldDisplay();

    ICaseComparisonPage verifyEventDisablingIncapacitatingShouldDisplay();

    ICaseComparisonPage verifyEventCongenitalAnomalyBirthDefectShouldDisplay();

    ICaseComparisonPage verifyEventStartDateShouldDisplay();

    ICaseComparisonPage verifyEventEndDateShouldDisplay();

    ICaseComparisonPage verifyEventDurationShouldDisplay();

    ICaseComparisonPage verifyEventDurationUnitShouldDisplay();

    ICaseComparisonPage verifyEventOutcomeShouldDisplay();

    ICaseComparisonPage verifyEventMedicallyConfirmedShouldDisplay();

    ICaseComparisonPage verifyEventCountryWhereEventOccurredShouldDisplay();

    ICaseComparisonPage verifyEventSectionDisplayed();

    ICaseComparisonPage verifyEventRecordInNewCaseColor(int row);


    //Literature Section
    ICaseComparisonPage expandLiteratureSection(int row);

    ICaseComparisonPage verifyLiteratureSectionNotDisplayed();

    ICaseComparisonPage verifyLiteratureTitleShouldDisplay();

    ICaseComparisonPage verifyLiteratureAuthorNameShouldDisplay();

    ICaseComparisonPage verifyLiteratureVolumeShouldDisplay();

    ICaseComparisonPage verifyLiteraturePagesShouldDisplay();

    ICaseComparisonPage verifyLiteraturePublishedYearShouldDisplay();

    ICaseComparisonPage verifyLiteratureJournalNameShouldDisplay();

    ICaseComparisonPage verifyLiteratureDigitalObjectIdentifierShouldDisplay();

    ICaseComparisonPage verifyLiteratureRecordHasRedBackground(int row);

    ICaseComparisonPage verifyLiteratureRecordShouldMatch(int row);

    ICaseComparisonPage verifyLiteratureAuthorNameShouldNotMatch();

    ICaseComparisonPage verifyLiteratureRecordHasGreenBackground(int row);


    //Narrative Section
    ICaseComparisonPage expandNarrativeSection(int row);

    ICaseComparisonPage verifyNarrativeSectionNotDisplayed();

    ICaseComparisonPage verifyCaseNarrativeShouldDisplay();

    ICaseComparisonPage verifyNarrativeSectionIsDisplayed();

    ICaseComparisonPage verifyNarrativeReporterCommentsShouldDisplay();

    ICaseComparisonPage verifyNarrativeSupplementShouldDisplay();

    ICaseComparisonPage verifyCaseNarrativeCCTextLength();

    ICaseComparisonPage verifyExpansionOfCaseNarrative();

    ICaseComparisonPage verifyExpansionOfNarrativeSupplement();

    ICaseComparisonPage verifyExpansionOfReporterComments();

    ICaseComparisonPage verifyNarrativeSupplementCCTextLength();

    ICaseComparisonPage verifyReporterCommentsCCTextLength();

    ICaseComparisonPage verifyNarrativeSenderCommentsShouldDisplay();

    ICaseComparisonPage verifyNarrativeReporterLanguageShouldDisplay();

    ICaseComparisonPage verifyNarrativeSenderDiagnosisShouldDisplay();

    ICaseComparisonPage verifyNarrativeReporterCommentsLocalLanguageShouldDisplay();

    ICaseComparisonPage verifyNarrativeRecordHasRedBackground();

    ICaseComparisonPage verifyNarrativeRecordShouldMatch(int row);

    ICaseComparisonPage verifyNarrativeRecordInNewCaseColor(int row);

    ICaseComparisonPage verifyNarrativeCaseNarrtiveFieldShouldNotMatch(int row);

    ICaseComparisonPage verifyNarrativeSenderDiagnosisInformation(String rowNum);

    ICaseComparisonPage verifyNarrativeRecordSubSectionInNewCaseColor(int row);

    ICaseComparisonPage verifyNarrativeLongText(String iNarrative, String compareNarrative);

    //to check default expansion of case overview in case compare screen
    ICaseComparisonPage verifyCaseOverviewSectionDefaultExpansion();

    String getNarrativeTextFromCaseCompare();

    //Study Section
    ICaseComparisonPage expandStudySection(int row);

    ICaseComparisonPage verifyStudyRecordShouldMatch(int row);

    ICaseComparisonPage verifyStudySectionNotDisplayed();

    ICaseComparisonPage verifyStudyRecordInNewCaseColor(int row);

    ICaseComparisonPage verifyStudyRecordNotMatchColor(int row);

    ICaseComparisonPage verifyStudyIdentificationShouldDisplay();

    ICaseComparisonPage createFollowUpAndOk();

    ICaseComparisonPage verifyLabelStudyIdentificationNotDisplayed();

    ICaseComparisonPage verifyLabelStudyIdentificationDisplayed();

    ICaseComparisonPage verifyStudyDescriptionShouldDisplay();

    ICaseComparisonPage verifySponsorStudyNumberShouldDisplay();

    ICaseComparisonPage verifyStudyTypeShouldDisplay();

    ICaseComparisonPage verifyStudySectionIsDisplay();

    // validation
    ICaseComparisonPage verifyIntakeStatusInCompareScreen(String intakeStatus);

    ICaseComparisonPage verifyCaseStatusInMergeScreen(String caseStatus);

    ICaseComparisonPage clickOnCloseIcon();

    ICaseComparisonPage clickOnOkButton();

    ICaseComparisonPage verifyIntakeStatusInCompareAndMerge(String IntakeStatusCompare, String IntakeStatusMerge);

    ICaseComparisonPage verifyIntakeIdInCompareAndMerge(String IntakeIdCompare, String IntakeIdMerge);

    ICaseComparisonPage verifyCaseIdInDupSearchAndCompareScreen(String caseIdDupSearch);

    String getCaseIdFromCompareScreen();

    String getIntakeIdFromCompareScreen();

    String getIntakeIdFromMergeScreen();

    String getIntakeStatusFromCompareScreen();

    String getIntakeStatusFromMergeScreen();

    ICaseComparisonPage verifyEndDateOfEventNFShouldPresentInNewCase();

    //ProducteventAssessement
    ICaseComparisonPage verifyProductEventAssessementHeading(String rowNum);

    ICaseComparisonPage verifyPDAssessmentEventAssessedShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentTimeIntervalBetweenSuspectDrugAdministrationStartDateAndEventStartDateShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentTimeIntervalBetweenSuspectDrugAdministrationStartDateAndEventStartDateUnitShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentTimeIntervalBetweenLastDoseAndEventStartDateShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentTimeIntervalBetweenLastDoseAndEventStartDateUnitShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentDidEventRecurOnReAdministrationShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentProductAssessedShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentReporterSourceOfCausalityShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentCausalityAssessmentMethodShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentReporterResultOfAssessmentShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentCompanySourceOfCausalityShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentCompanyResultOfAssessmentShouldDisplayed();

    ICaseComparisonPage verifyPDAssessmentEventOfReportedLocalLangaugeShouldDisplayed();

    ICaseComparisonPage expandProductEventAssessmentSection(int row);

    ICaseComparisonPage closeEventProductAssessmentSection();

    ICaseComparisonPage expandProductEventAssessmentGreenSection();

    ICaseComparisonPage expandRelatednessDrugEvent(String rowNum);

    ICaseComparisonPage verifyEPAInRed();

    ICaseComparisonPage verifyEPAInGreen();


    ICaseComparisonPage expandAllSections();

    ICaseComparisonPage verifyAllSectionAccordianAreDisplayed();

    ICaseComparisonPage verifyAllSectionsOrder();

    ICaseComparisonPage verifyParentHeading();

    ICaseComparisonPage verifyParentInitials(int row);

    ICaseComparisonPage verifyParentAge(int row);

    ICaseComparisonPage verifyParentAgeUnit(int row);

    ICaseComparisonPage verifyParentProtectConfidentiality(int row);

    ICaseComparisonPage verifyParentGender(int row);

    ICaseComparisonPage verifyParentWeight(int row);

    ICaseComparisonPage verifyParentWeightUnit(int row);

    ICaseComparisonPage verifyParentHeight(int row);

    ICaseComparisonPage verifyParentHeightUnit(int row);

    ICaseComparisonPage verifyParentComments(int row);

    ICaseComparisonPage verifyParentEthnicity(int row);

    /* Matching Criteria for patient***/
    ICaseComparisonPage verifyPatientDeathMedraShouldMatch(int row);

    ICaseComparisonPage verifyPatientRaceShouldMatch(int row);

    ICaseComparisonPage verifyPatientNeonateShouldMatch(int row);

    ICaseComparisonPage verifyPatientNeonateShouldNotMatchRed();

    ICaseComparisonPage verifyPatientNeonateShouldNotMatchGreen();

    ICaseComparisonPage verifyParentRaceShouldMatch(int row);

    ICaseComparisonPage verifyPatientRaceShouldNotMatchRed();

    ICaseComparisonPage verifyPatientRaceShouldNotMatchGreen();

    ICaseComparisonPage verifyParentRaceShouldNotMatchRed();

    ICaseComparisonPage verifyParentRaceShouldNotMatchGreen();

    ICaseComparisonPage verifyPatientMedHistoryStartdateShouldMatch(int row);

    ICaseComparisonPage verifyPatientMedHistoryConditionAsReportedShouldMatch(int rwo);

    ICaseComparisonPage verifyPatientMedicalHistoryMedraLLT(int row);

    ICaseComparisonPage verifyPatientProductHistoryStartDate(int row);

    ICaseComparisonPage verifyPatientProductHistoryProductName(int row);

    ICaseComparisonPage verifyPatientProductHistoryProductNameAsReported(int row);

    ICaseComparisonPage verifyPatientLabtestdateshouldMatch(int row);

    ICaseComparisonPage verifyPatientLabtestreportedshouldMatch(int row);

    ICaseComparisonPage verifyPatientLabtestLLTshouldMatch(int row);

    ICaseComparisonPage verifyPatientPriorVaccineRelatedEventsPatientRelationshouldMatch(int row);

    ICaseComparisonPage verifyPatientPriorVaccineRelatedEventsProductNameshouldMatch(int row);

    ICaseComparisonPage verifyPatientPriorVaccineRelatedEventsProductNameAsReportedshouldMatch(int row);

    ICaseComparisonPage verifyPatientPriorVaccineRelatedEventsAEAsReportedshouldMatch(int row);

    ICaseComparisonPage verifyPatientPriorVaccineRelatedEventsAELLTshouldMatch(int row);

    ICaseComparisonPage verifyParentNeonateDeliveryDateShouldMatch(int row);

    ICaseComparisonPage verifyParentNeonateDeliveryDateShouldNotMatch(int row);

    ICaseComparisonPage tickPrimaryReporter();

    ICaseComparisonPage verifyEventDiagnosisShouldMatch();

    ICaseComparisonPage verifyEventStartDateShouldMatch();

    ICaseComparisonPage verifyEventEndDateShouldMatch();

    ICaseComparisonPage verifyEventDurationShouldMatch();

    ICaseComparisonPage clickProductSection();

    ICaseComparisonPage verifyProductExistingCaseData();

    ICaseComparisonPage verifyProductIntakeRecordData();

    ICaseComparisonPage clickOnProductSubSection();

    ICaseComparisonPage verifyIfFieldLabelIsDisplayed(String fieldLabel);

    ICaseComparisonPage verifyIfFieldLabelUnmatchedIsDisplayed(String section, String fieldLabel);

    ICaseComparisonPage verifyIfFieldLabelNewIsDisplayed(String section, String fieldLabel);

    ICaseComparisonPage verifyIfFieldLabelMatchedIsDisplayed(String section, String fieldLabel);

    ICaseComparisonPage verifyIfFieldsLabelsAreDisplayed(Section section, String recordName, List<String> fields);

    ICaseComparisonPage verifyIfFieldsLabelsAreNotDisplayed(Section section, String recordName, List<String> fields);

    ICaseComparisonPage verifyUnmatchedFieldsLabelsAreDisplayed(Section section, String recordName, String subsection, List<String> fields);

    ICaseComparisonPage verifyFieldLabelNotDisplayed(Section section, String recordName, String subsection, String field);

    ICaseComparisonPage verifyUnmatchedFieldLabelTwoLinedAreDisplayed(Section section, String recordName, String subsection, String labelPartOne, String labelPartTwo);

    ICaseComparisonPage verifyMatchedFieldsLabelsAreDisplayed(Section section, String recordName, String subsection, List<String> fields);

    ICaseComparisonPage verifyNewFieldsLabelsAreDisplayed(Section section, String recordName, String subsection, List<String> fields);

    ICaseComparisonPage verifyNewFieldLabelTwoLinedAreDisplayed(Section section, String recordName, String subsection, String labelPartOne, String labelPartTwo);

    ICaseComparisonPage verifyIfFieldLabelOrIsDisplayed(String fieldLabel1, String fieldLabel2);

    ICaseComparisonPage verifySubSectionAndSequence(int row, String fieldLabel);

    ICaseComparisonPage verifyMultipleSubSectionRecordSequence(int row, String fieldLabel);

    ICaseComparisonPage verifyThatFieldInSectionContainsLabel(String sectionName, String fieldLabel);

    ICaseComparisonPage verifyThatFieldInSectionIsRedColoredAndContainsText(String sectionName, String fieldLabel, String fieldText);

    ICaseComparisonPage verifyThatFieldInSectionIsRedColoredAndContainsText(String sectionName, String recordName, String fieldLabel, String fieldText, int columnIndex);

    ICaseComparisonPage verifyThatFieldInSectionIsGreyColoredAndContainsText(String sectionName, String recordName, String fieldLabel, String fieldText, int columnIndex);

    ICaseComparisonPage verifyThatFieldInSectionIsGreenColoredAndContainsText(String section, String recordName, String fieldLabel, String fieldValue, int columnIndex);

    ICaseComparisonPage verifyThatFieldInSectionIsGreenColoredAndContainsText(String sectionName, String fieldLabel, int columnIndex, String fieldText);

    ICaseComparisonPage verifyThatFieldInSectionIsGreyColoredAndContainsText(String sectionName, String fieldLabel, String fieldText);

    ICaseComparisonPage verifyThatFieldInSectionIsGreyColoredAndContainsText(String sectionName, String fieldLabel, int columnIndex, String fieldText);

    ICaseComparisonPage clickOnSection(String sectionName);

    ICaseComparisonPage expandSection(String sectionName);

    ICaseComparisonPage relationshipDropdownValues();

    ICaseComparisonPage clickOnCaseComparisonTab();

    ICaseComparisonPage verifyThatToggleNotDisplayedForFieldInSection(String sectionName, String fieldName);

    ICaseComparisonPage verifyThatFieldInSectionContainsText(String sectionName, String fieldLabel, int columnIndex, String fieldText);

    ICaseComparisonPage clickOnRecordWithName(String recordName);

    ICaseComparisonPage selectTogglesForProducts(Map<String, List<String>> togglesForProducts);

    ICaseComparisonPage verifyThatFieldWithLabelNotDisplayedUnderSection(String sectionName, String fieldLabel);

    ICaseComparisonPage clickOnCaseOverview();

    ICaseComparisonPage closeDuplicateSearchScreen();

    ICaseComparisonPage verifyProductShouldBeUnMatched(int row);

    ICaseComparisonPage verifyProductShouldBeNew(int row);

    ICaseComparisonPage verifyEPAShouldBeUnMatched(int row);

    ICaseComparisonPage verifyEPAShouldBeNew(int row);

    ICaseComparisonPage verifyEventShouldBeMatched(int row);

    ICaseComparisonPage verifyThatSelectRelationshipDropdownIsNotDisplayed();

    ICaseComparisonPage verifyToggleEnabled(int row);

    ICaseComparisonPage verifyRecordCompareAndMatch(String sectionName, String fieldLabel, int columnIndex, String fieldText, int row);

    ICaseComparisonPage verifyFooterColor(String section, int row, String footer);

    ICaseComparisonPage verifyThatSubsectionIsGreyColoredAndContainsText(String sectionName, String subsectionName, int index);

    ICaseComparisonPage verifyThatSubsectionIsRedColoredAndContainsText(String sectionName, String subsectionName, int index);

    ICaseComparisonPage verifyThatSubsectionIsGreenColoredAndContainsText(String sectionName, String subsectionName, int index);

    ICaseComparisonPage verifySectionSortOrder(String sectionName, int order);

    ICaseComparisonPage verifyThatCaseComparisonScreenNotDisplayed();

    ICaseComparisonPage verifyCaseClassificationDetails(int sectionNumber, String fieldLabel, int columnIndex, String fieldText);

    //    ICaseComparisonPage enableOrDisableToggleForCaseClassification(int row);
    //ICaseComparisonPage enableOrDisableToggleForCaseClassification(int row);
    ICaseComparisonPage verifyCaseCompareScreenIsLaunched();

    ICaseComparisonPage verifyDeletedCaseStatusAndFontColorAndWeight();

    ICaseComparisonPage verifyDropdownAndSaveButtonAreDisabled();

    ICaseComparisonPage enableOrDisableToggleForCaseCompare(int row, String sectionName);

    ICaseComparisonPage verifyCancelCaseComparisonMessage();

    //ICaseComparisonPage enableOrDisableMainToggleForCaseCompare(int row, String sectionName);

    //ICaseComparisonPage enableOrDisableSubToggleForCaseCompare(int row, String sectionName);

    ICaseComparisonPage collapseSection(String sectionName);

    ICaseComparisonPage selectToggleOnForPatient(int sectionID, String sectionName, int row);

    ICaseComparisonPage verifyCaseStateOnCaseCompareScreen(String caseState);

    //below 3 abstract methods are added for taking SS purpose
    ICaseComparisonPage verifyEnableOrDisableToggleForCaseCompare(int row, String sectionName);

    ICaseComparisonPage verifyEnableOrDisableMainToggleForCaseCompare(int row, String sectionName);

    ICaseComparisonPage verifyEnableOrDisableSubToggleForCaseCompare(int row, String sectionName);

    ICaseComparisonPage verifySelectRelationship(String relationship);

    ICaseComparisonPage switchParentToggleForSubsectionOnCCScreen();

    ICaseComparisonPage toggleOnOFFCCScreen(String section, int row);

    ICaseComparisonPage verifyClickOnToggle(int row);

    ICaseComparisonPage verifySectionsOrder();

    ICaseComparisonPage clickOnToggleButtons(String fieldValue);

    ICaseComparisonPage verifyToggleNotPresent(String fieldLabel);

    ICaseComparisonPage verifyToggleSelected(String fieldLabel);

    ICaseComparisonPage verifyToggleNotSelected(String fieldLabel);

    ICaseComparisonPage verifyHeaderFieldPresent(String fieldLabel);

    ICaseComparisonPage verifyFieldLabelsDisplayedOnDifferenceOrSummaryReport(String section, String recordName, List<String> fields);

    ICaseComparisonPage verifyFieldLabelsNotDisplayedOnDifferenceOrSummaryReport(String section, String recordName, List<String> fields);

    ICaseComparisonPage verifyTwoLinedFieldLabelDisplayedOnDifferenceOrSummaryReport(String section, String recordName, String firstPartOfLabel, String secondPartOfLabel);

    ICaseComparisonPage verifyComplexCaseComparisonStartedAlert(String intakeNumber, String caseNumber);

    ICaseComparisonPage verifyComplexCaseComparisonAlreadyExistsAlert();

    ICaseComparisonPage clickOnAlertOKButtonAndVerifyDuplicateSearchDisplayed();

    ICaseComparisonPage clickOnAlertOKButton();

    ICaseComparisonPage verifyComplexCaseComparisonScreenDisplayedWithDifferenceReport();
    ICaseComparisonPage verifyThatPdfDifferenceReportIsDisplayed();

    ICaseComparisonPage verifyThatRelationshipLabelIsPresent();
    ICaseComparisonPage verifyThatSectionRecordIsGreyColored(String sectionName, String subsectionName);
    ICaseComparisonPage verifyThatSectionRecordIsGreenColored(String sectionName, String subsectionName);
    ICaseComparisonPage verifyThatSectionRecordIsRedColored(String sectionName, String subsectionName);
}

