package domain.web.page_objects_unified.pages;


import data.models.caseprocessing.LocalPackageModel;
import domain.web.pageobjects.components.caseintake.itemcomponents.IActivityPublisherComponent;
import domain.web.pageobjects.overlays.caseprocessing.IImputabilityAssessmentOverlay;

public interface ILocalPacketView {

    ILocalPacketView clickOnEditButtonFullView();

    ILocalPacketView verifyCSRLocalId(String value);

    ILocalPacketView verifyCaseNumber(String value);

    ILocalPacketView verifyWorkflowStatus(String value);

    ILocalPacketView verifyCurrentCaseStage(String stage);

    ILocalPacketView verifyCountry(String value);

    ILocalPacketView verifyLocalLanguageForReporting(String value);

    ILocalPacketView verifyCaseVersion(String value);

    ILocalPacketView verifyManufacturerReceiptDate(String value);

    ILocalPacketView verifyPrimaryReporterCountry(String value);

    ILocalPacketView verifyCountryOfIncidence(String value);

    ILocalPacketView verifyCaseSerious(boolean value);

    ILocalPacketView verifyCaseCausality(String value);

    ILocalPacketView verifyCaseListedness(String value);

    ILocalPacketView verifyMedicallyConfirmed(String value);

    ILocalPacketView verifyAllFields(LocalPackageModel localPackageModel);

    ILocalPacketProdView clickLocalProductGridLink(String gridLink);

    ILocalPacketProdFullViewEdit clickEditOnLocalProductGridLink(String gridLink);

    ILocalPacketProdView verifyIfLocalProductsGridIsDisplayed(boolean shouldBeDisplayed);

    ILocalPacketView clickEventsGridLink(String gridLink);

    ILocalPacketEventProdAssessmentView clickEventProductAssessmentsGridLink(String gridLink);

    ILocalPacketEventProdAssessmentFullViewEdit clickEditOnLocalEventProductAssessmentsGridLink(String gridLink);

    ILocalPacketNarrativeCommentsView clickNarrativeCaseCommentsGridLink(String gridLink);

    ILocalPacketNarrativeCommentsFullViewEdit clickOnEditNarrativeCaseCommentsGridLink(String gridLink);

    IAttachmentFullViewEdit addNewAttachment();

    ILocalPacketView clickDevicesGridLink(String gridLink);

    ILocalPacketView clickVaccinesGridLink(String gridLink);

    ILocalPacketView verifyEditButtonAvailability();

    ILocalPacketView verifyEditButtonNotAvailable();

    ILocalPacketFullViewEdit clickEditButton();

    ILocalPacketView clickSaveButton();

    ILocalPacketView verifyDiscardedPacketEditMsg();

    ILocalPacketView selectLanguage(String language);

    ILocalPacketView clickLPGridLink(String labelName, String linkValue);

    ILocalPacketView verifyLPRecordCount(String labelName, int count);

    ILocalPacketView closeDiscardedPacketEditMsg();

    ILocalPacketView clickGlobalCaseLink();

    ILocalPacketView verifyGlobalLinkOpenPageWithHeader(String linkText, String header);

    ILocalPacketView verifyPageHeader(String expectedHeader);

    ILocalPacketView verifyUpcomingAndOverdueTasksListIsNotEmpty();

    ILocalPacketView verifyUpcomingTaskName(String expectedValue);

    ILocalPacketView verifyUpcomingTaskNameIsNonEditable(String expectedValue);

    ILocalPacketView verifyIfDeletedIconIsPresent(boolean shouldBePresent);

    ILocalPacketView verifyToastMessage(String message);

    ILocalPacketView clickDeletedIcon();

    ILocalPacketView verifyDeletedIconTooltipFieldsAreNotEmpty();

    IImputabilityAssessmentOverlay clickAddNewImputabilityAssessment();

    IImputabilityAssessmentOverlay clickOnEditImputabilityAssessmentGridLink(String gridLink);

    ILocalPacketView verifyUndeleteDate(String value);

    ILocalPacketView verifyUndeleteJustification(String value);

    ILocalPacketView verifyUndeleteJustificationOther(String value);

    ILocalPacketView verifyDeleteJustification(String value);

    ILocalPacketView verifyDeleteJustificationOther(String value);

    ILocalPacketView verifyDeleteDate(String value);
}
