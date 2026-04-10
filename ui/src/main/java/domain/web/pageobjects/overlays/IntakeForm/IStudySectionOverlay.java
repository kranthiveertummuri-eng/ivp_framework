package domain.web.pageobjects.overlays.IntakeForm;

public interface IStudySectionOverlay {

    IStudySectionOverlay fillProtocolID(String protocolID);

    IStudyBrowserSectionOverlay launchStudyBrowser();

    IStudySectionOverlay fillStudySite(String studySite);

    IStudySectionOverlay selectBlindingStatus(String blindingStatus);

    IStudySectionOverlay verifyStudyType(String expectedStudyType);

    IStudySectionOverlay verifyStudyDescription(String expected);

    IStudySectionOverlay verifyProjectID(String expectedStudyDescription);

    IStudySectionOverlay verifyStudySite(String expectedStudySite);

    IStudySectionOverlay verifyStudyPhase(String expectedStudyPhase);

    IStudySectionOverlay verifyStudyTitle(String expectedStudyTitle);

    IStudySectionOverlay verifySelectButtonShouldDisplay();

    IStudySectionOverlay verifyProtocolPhaseShouldDisplay();

    IStudySectionOverlay verifyBlindingTypeShouldDisplay();

    IStudySectionOverlay verifyBlindingStatusShouldDisplay();

    IStudySectionOverlay verifyStartDateShouldDisplay();

    IStudySectionOverlay verifyEndDateShouldDisplay();

    IStudySectionOverlay verifyProtocolPhaseCount(int Count);

    IStudySectionOverlay verifyProtocolPhaseMultipleRecords();

    IStudySectionOverlay selectStudyProductName(String StudyProductName);

    IStudySectionOverlay clickOnAddButtonStudyGroups();

    IStudySectionOverlay clickOnAddButtonStudyProduct();

    IStudySectionOverlay clickOnAddAllStudyProductBtn();

    IStudySectionOverlay selectBlindingType(String BlindingType);

    IStudySectionOverlay verifyProductNameUnderStudyProducts(String ProductName);

    IStudySectionOverlay clickOnSaveButton();

    IStudySectionOverlay clickOnCancelButton();

    IStudySectionOverlay fillStudyDescription(String studyDescription);

    IStudySectionOverlay selectStudyType(String StudyType);
}
