package domain.web.pageobjects.overlays.caseprocessing;

import domain.web.page_objects_unified.pages.ICaseComparisonPage;

public interface ICaseProcessingItemScreen {

    ICaseProcessingItemScreen clickOnFollowUpReceivedNotification();

    ICaseProcessingItemScreen verifyViewErrorButtonDisplayed();

    ICaseProcessingItemScreen verifyPresenceOfFollowUpReceivedNotification();

    ICaseProcessingItemScreen verifyFollowUpCreatedNotification();

    ICaseComparisonPage openCaseComparison(boolean shouldWaitForCCScreen);

    ICaseComparisonPage clickOnFollowUpLink();

    ICaseProcessingItemScreen waitUntilCaseNumberIsDisplayed();

    ICaseProcessingItemScreen checkNullFlavors();

    ICaseProcessingItemScreen checkDEComplete();

    ICaseProcessingItemScreen checkPerformDataVerification();

    ICaseProcessingItemScreen clickChangeOwnerBtn();

    ICaseProcessingItemScreen clickOnNotification();

    ICaseProcessingItemScreen clickOnFirstDueDate();

    ICaseProcessingItemScreen clickOnProduct();

    ICaseProcessingItemScreen editProductRow(int row);

    ICaseProcessingItemScreen clickOnEditButton();

    ICaseProcessingItemScreen verifySectionsDrugSelected();

    ICaseProcessingItemScreen verifyDosageInformationSection();

    ICaseProcessingItemScreen editDosageInformation();

    ICaseProcessingItemScreen verifyDailyDose(String DailyDose);

    ICaseProcessingItemScreen verifyThatSpinnersAreNotDisplayed();

    ICaseProcessingItemScreen selectPeriodicReportingCaseType(String periodicReportingCaseType);

    ICaseProcessingItemScreen clickOnSaveButton();

    ICaseProcessingItemScreen expandSection(String sectionName);

    ICaseProcessingItemScreen verifyCaseCategory(String caseCategory);

    ICaseProcessingItemScreen verifyThatSectionWithNameShouldHaveRecordsAmount(String sectionName, int recordsAmount);

    ICaseProcessingItemScreen editNarrativeAndCaseComments();

    ICaseProcessingItemScreen fillCaseNarrative(String text);

    ICaseProcessingItemScreen saveButton();

    ICaseProcessingItemScreen clickSettingsDropDown();

    ICaseProcessingItemScreen selectRouteCaseBackwards();

    ICaseProcessingItemScreen selectAssignToSelf();

    ICaseProcessingItemScreen verifyCaseScreenDisplayed();

    ICaseProcessingItemScreen verifyThatNewBellNotificationIsReceivedWithCaseAndIntakeNumbers(String caseNumber, String intakeNumber);

    ICaseProcessingItemScreen waitUntilFollowUpIconDisappears();

    ICaseProcessingItemScreen verifyThatSettingsDropdownDoesntHaveOption(String optionName);

    ICaseProcessingItemScreen openSettingsDropdown();

    ICaseProcessingItemScreen verifyThatOptionIsPresentInSettings(String optionName);

    ICaseProcessingItemScreen verifyThatSettingsDropdownHasOption(String optionName);

    ICaseProcessingItemScreen closeSettingsDropdown();

    ICaseProcessingItemScreen clickOnButtonFromSettingsDropdown(String buttonName);

    ICaseProcessingItemScreen verifyThatErrorMessageWithTextDisplayed(String errorMessage);

    ICaseProcessingItemScreen clickOnViewIntakeErrorButton();

    ICaseProcessingItemScreen verifyIntakeErrorMessage(String errorMessage, String errorCode, String errorId);

    ICaseProcessingItemScreen closeIntakeErrorMessage();

    ICaseProcessingItemScreen verifyCaseDeleteJustificationPopup();

    ICaseProcessingItemScreen verifyCaseVersionDeleteJustificationPopup();

    ICaseProcessingItemScreen provideCaseVersionDeleteJustificationAndClickOnDeleteCaseVersionButton();

    ICaseProcessingItemScreen provideCaseVersionUndeleteJustificationAndClickOnUndeleteCaseVersionButton();

    ICaseProcessingItemScreen verifyCaseHasDeletedStatusAndEditButtonNotDisplayed();

    ICaseProcessingItemScreen verifyCaseDoesntHaveDeletedStatusAndEditButtonDisplayed();

    ICaseProcessingItemScreen provideJustificationAndClickOnDeleteButton();

    ICaseProcessingItemScreen selectCaseDelete();

    ICaseProcessingItemScreen verifyCaseOwner(String caseOwner);

    ICaseProcessingItemScreen verifyCaseBusinessUnit(String caseBusinessUnit);

}


