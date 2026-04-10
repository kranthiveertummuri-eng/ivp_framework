package domain.web.pageobjects.components.caseintake;


import domain.web.page_objects_unified.overlays.ICreateNewCaseOverlay;

public interface IDuplicateSearchComponent<T> {

    ICreateNewCaseOverlay createNewCase();

    IDuplicateSearchComponent<T> isDuplicateSearchComponentDisplayed();

    IDuplicateSearchComponent verifyReporterFirstNameFilled(String firstName);

    IDuplicateSearchComponent verifyReporterLastNameFilled(String lastName);

    IDuplicateSearchComponent verifyReporterCountryFilled(String country);

    IDuplicateSearchComponent verifyCaseCategoryFilled(String category);

    IDuplicateSearchComponent verifyCaseTypeFilled(String type);

    IDuplicateSearchComponent verifyCountryOfIncidenceFilled(String country);

    IDuplicateSearchComponent verifyLocalReceiptDateFilled(String date);

    IDuplicateSearchComponent verifyWorkflowStatusFilled(String status);

    IDuplicateSearchComponent verifyPatientFirstNameFilled(String firstName);

    IDuplicateSearchComponent verifyPatientLastNameFilled(String lastName);

    IDuplicateSearchComponent verifyPatientInitialsFilled(String initials);

    IDuplicateSearchComponent verifyPatientDateOfBirthFilled(String date);

    IDuplicateSearchComponent verifyPatientAgeAtOnsetFilled(String age);

    IDuplicateSearchComponent verifyPatientAgeAtOnsetUnitFilled(String age);

    IDuplicateSearchComponent verifyPatientGenderFilled(String gender);

    IDuplicateSearchComponent verifyPatientSubjectIDFilled(String id);

    IDuplicateSearchComponent verifyEventStartDateFilled(String date);

    IDuplicateSearchComponent verifyStudyProtocolIDFilled(String id);

    IDuplicateSearchComponent verifyReferenceTypeFilled(String type);

    IDuplicateSearchComponent verifyReferenceIDFilled(String id);

    IDuplicateSearchComponent verifyFieldLabelNotPresent(String fieldLabel);

    IDuplicateSearchComponent verifyFieldLabelPresent(String fieldLabel);

    IDuplicateSearchComponent verifyEventAsReportedFilled(String event);

    IDuplicateSearchComponent verifyPTFilled(String pt);

    IDuplicateSearchComponent verifyProductNameFilled(String product);

    IDuplicateSearchComponent verifyGenericNameFilled(String genericName);

    IDuplicateSearchComponent checkSimpleSearch();

    IDuplicateSearchComponent fillReporterFirstName(String firstName);

    IDuplicateSearchComponent clickSearchBtn();

    IDuplicateSearchComponent clickOnClearAllButton();

    IDuplicateSearchComponent fillCaseID(String IVPCaseID);

    IDuplicateSearchComponent clickOnSearchButton();

    IDuplicateSearchComponent clickOnCompareButton();
}
