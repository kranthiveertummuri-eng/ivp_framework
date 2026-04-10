package domain.web.pageobjects.overlays.IntakeForm;

import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;

public interface ICreateNewCasePopup {

    ICreateNewCasePopup verifyPopupText(String message);

    ICreateNewCasePopup verifyPopupYesButton();

    ICreateNewCasePopup verifyPopupNoButton();

    ICreateNewCasePopup clickNoButton();

    IDuplicateSearchPage verifyPopUpNotDisplayed();

    ICreateNewCasePopup clickOnYesButton();

    IIntakeItemScreen clickOnProceedAnyway();

    ICreateNewCasePopup verifyStudyWarningMessageNotDisplayed();

    ICreateNewCasePopup verifyEventWarningMessageIsDisplayed();

    ICreateNewCasePopup verifyEventWarningMessageIsNotDisplayed();


    IIntakeItemScreen clickOnProceedAnywayForMarkedAsInitial();

    ICreateNewCasePopup verifyStudyWarningMessageIsDisplayed();

    ICreateNewCasePopup verifyTextOfStudyWarningMessageDisplayed();

    ICreateNewCasePopup verifyTextOfProductWarningMessageDisplayed();

    ICreateNewCasePopup verifyTextOfEventWarningMessageDisplayed();

    ICreateNewCasePopup verifyProductWarningMessageIsNotDisplayed();

    ICreateNewCasePopup verifyProductWarningMessageIsDisplayed();

    ICreateNewCasePopup verifyCaseOverviewWarningMessageIsDisplayed();

    void removeExistingCaseCreationMessage();

    void addWarningMessage(String createCaseWarningMessage);
}
