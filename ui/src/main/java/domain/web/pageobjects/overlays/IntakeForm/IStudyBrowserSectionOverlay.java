package domain.web.pageobjects.overlays.IntakeForm;

public interface IStudyBrowserSectionOverlay {

    IStudyBrowserSectionOverlay fillStudyTherapeuticArea(String studyTherapeuticArea);

    IStudyBrowserSectionOverlay fillStudyProjectID(String studyProjectID);

    IStudyBrowserSectionOverlay fillStudyProtocolID(String studyProtocolID);

    IStudyBrowserSectionOverlay selectStudyType(String studyType);

    IStudyBrowserSectionOverlay fillStudyReferenceNumbers(String studyReferenceNumbers);

    IStudyBrowserSectionOverlay selectProductNameType(String productNameType);

    IStudyBrowserSectionOverlay fillStudyProductName(String studyProductName);

    IStudyBrowserSectionOverlay toggleOnStudyFullSearch();

    IStudyBrowserSectionOverlay toggleOffStudyFullSearch();

    IStudyBrowserSectionOverlay clickOnClearAllButton();

    IStudyBrowserSectionOverlay clickOnSearchButton();

    IStudyBrowserSectionOverlay selectItemOne();

    IStudyBrowserSectionOverlay selectStudyByStudyArmName(String studyArmName);

    IStudyBrowserSectionOverlay selectItemTwo();

    IStudyBrowserSectionOverlay selectProtocolID(String BlindingType);

    IStudySectionOverlay clickSelectBtn();
    IStudyBrowserSectionOverlay toggleOnForInactiveSearch();
}
