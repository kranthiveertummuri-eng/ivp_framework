package domain.web.page_objects_unified.pages;

import data.enums.AppUser;
import data.enums.ProductEncoding;
import domain.web.page_objects_unified.overlays.ICopyCaseOverlay;
import domain.web.page_objects_unified.overlays.IDeleteAttachmentJustificationOverlay;
import domain.web.page_objects_unified.overlays.IProceedRecordGlobalFormsOverlay;
import domain.web.page_objects_unified.overlays.IQueryLetterFullView;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.overlays.caseintake.ITask;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IDeleteRowOverlay;

import java.time.LocalDateTime;
import java.util.List;

public interface ICaseDetails {

    ICaseDetails closeTab();

    ICaseDetails waitUntilLoaded();


    ICaseDetails createCaseFromIntake();

    IInitialFollowUpFullView clickOnInitialFollowUpLink(String followUpToOpen);

    ICaseComparisonPage verifyFollowUpPresent(String followUpToVerify);

    ICaseDetails createCaseFromIntake(AppUser appUser);

    @Deprecated
    ICaseComparisonPage openFollowUp(String followUpToOpen);

    IInitialFollowUpFullView openInitialFollowUp(String initialFollowUpToOpen);

    String getCaseId();

    // Attachment related list
    IAttachmentFullViewEdit clickNewAttachment();


    IAttachmentFullViewEdit clickAttachmentEditButton(String attachmentName);

    IDeleteAttachmentJustificationOverlay clickAttachmentDeleteButton(String attachmentName);

    IAttachmentFullView verifyAttachmentsGridContainsItem(String attachmentName, boolean shouldBePresent);

    IAttachmentFullView verifyAttachmentEditButtonIsEnabled(String attachmentName, boolean shouldBeEnabled);

    IAttachmentFullView verifyAttachmentDeleteButtonIsEnabled(String cellText, boolean shouldBeEnabled);

    // Initial/Follow up related list
    ICaseDetails expandInitialFollowUpGrid();

    ICaseDetails verifyMrdInInitialFollowUP(String date);

    ICaseDetails verifyLrdInInitialFollowUP(String initialFollowUp, String date);

    ICaseDetails verifyCrdInInitialFollowUP(String initialFollowUp, String date);

    // Product
    ICaseDetails expandProducts();

    IProductFullViewEdit clickNewProduct();

    // Product related list
    IProductFullView clickOnProductInGrid(String productName);

    IProductFullView clickOnProductInGridWithOrder(String sectionName, String productName, int order);

    IReporterFullView clickOnReporterInGrid(String reporter);

    ITask openCreatedTask(String taskSubject);

    IProductFullViewEdit clickProductEditIcon(String gridLink);

    IInitialFollowUpFullViewEdit clickInitialFollowUpEditIcon(String gridLink);

    ICaseDetails verifyProductEncoding(String productNameAsReported, boolean shouldBeEncoded);

    ICaseDetails verifyProductEncoding(String productNameAsReported, ProductEncoding productEncoding);
    ICaseDetails verifyProductEncodingWithDuplicateNames(String productNameAsReported);

    ICaseDetails verifyOrderOfColumnsInProductsGrid(List<String> listOfColumns);

    ICaseDetails verifyProductNameInProductsGrid(String productNameAsReporting);

    ICaseDetails verifyGenericNameInProductsGrid(String productNameAsReporting, String genericName);

    ICaseDetails verifyProductIdentifierInProductsGrid(String productNameAsReporting, String productIdentifier);

    ICaseDetails verifyProductIndicatorInProductsGrid(String productNameAsReporting, String productIndicator);

    ICaseDetails verifyProductTypeInProductsGrid(String productNameAsReporting, String productType);

    ICaseDetails verifyProductGridValues(List<String> productValues);

    ICaseDetails verifyProductsCount(int count);

    // Study related list
    IStudyFullViewEdit clickNewStudy();

    IStudyFullView clickOnStudyInGrid(String protocolId);

    ICaseDetails verifyProductsGridContainsItem(String productName);

    ICaseDetails verifyStudyGridValues(List<String> studyValues);

    // Study Arms related list
    ICaseDetails verifyOrderOfColumnsInStudyArmGrid(List listOfColumns);

    IStudyArmFullView clickOnStudyArmInGrid(String studyArmName);

    ICaseDetails verifyStudyArmsGridContainsItem(String studyArmName);

    ICaseDetails verifyStudyArmsGridValues(List<String> studyArmsValues);


    // Event related list
    IEventFullViewEdit clickNewEvent();

    IEventFullView clickOnEventInGrid(String event);

    IEventFullViewEdit clickEventEditIcon(String event);

    IDeleteRowOverlay clickEventDeleteIcon(String event);

    ICaseDetails verifyEventEncoding(String eventAsReported, boolean shouldBeEncoded);

    // Parent
    IParentFullViewEdit clickNewParent();

    IParentFullView clickOnParentInGrid(String initials);

    // Patient
    IPatientFullViewEdit clickNewPatient();

    ICaseDetails expandPatients();

    IPatientFullViewEdit clickPatientEditIcon(String gridLink);

    IPatientFullView clickOnPatientInGrid(String initials);

    // Event-Product Assessment
    ICaseDetails expandEventProductAssessment();

    IEventProductAssessmentFullView clickOnEventProductAssessmentInGrid(String event);

    IEventProductAssessmentFullViewEdit clickOnEventProductAssessmentEditIcon(String event);


    // Reporter
    ICaseDetails expandReporters();

    IReporterFullViewEdit clickNewReporter();

    IReporterFullViewEdit clickReporterEditIcon(String cellText);

    // Narrative and Case Comments
    INarrativeCaseCommentsFullViewEdit clickNewNarrative();

    INarrativeCaseCommentsFullViewEdit clickNarrativeEditIcon(String cellText);

    INarrativeCaseCommentsFullViewEdit clickNarrativeEditIconAndWaitBefore(String cellText);

    INarrativeCaseCommentsFullView clickOnNarrativeInGrid(String narrativeAndCaseComment);

    ICaseDetails verifyThatNarrativeAndCaseCommentGridContainsItem(String caseNarrative);

    // Study
    IStudyFullViewEdit clickStudyEditIcon(String gridLink);

    ICaseDetails verifyStudyEncoding(String protocolId, boolean shouldBeEncoded);


    ICaseDetails verifyStudyArmsEncoding(String studyArmName, boolean shouldBeEncoded);

    ICaseDetails verifyStudyArmsCount(int expectedCount);

    ICaseDetails expandGridCaseLevel(String field);

    ICaseDetails verifyClosedDate(String expectedClosedDate);

    ICaseDetails clickOnViewAll(String field);

    ICaseDetails verifyEventProductAssessmentGridContainsItem(String productName);

    ICaseDetails verifyQueryLetterWasSentSuccessfullyPopUpIsDisplayed();

    ICaseDetails verifyQueryLetterWasSavedSuccessfullyPopUpIsDisplayed();

    ICaseDetails verifyFirstTimestampUnderQueryLetterWidget(String timestamp);

    ICaseDetails verifyRowsCountInSourceDocumentsTable(int expectedCount);

    ICaseDetails verifyIfSourceDocumentsGridExists(boolean shouldExist);

    ICaseDetails verifyQueryLetterWidgetIsLocatedRightAboveCaseErrorsWarnings();

    ICaseDetails verifyQueryLetterWidgetColumns(List<String> queryLetterWidgetColumns);

    ICaseDetails verifyQueryLetterStatusInQlWidget(int queryLetterId, String queryLetterStatus);

    ICaseDetails verifyQueryLetterTimestampInQlWidget(int queryLetterId, String timestamp);

    ICaseDetails verifyQueryLetterSenderInQlWidget(int queryLetterId, String sender);

    IQueryLetterViewAll clickViewAllOnQueryLetterWidget();

    ICaseDetails assignToSelfIfAddProductButtonIsAbsent();

    ICopyCaseOverlay clickCaseCopyFromMultiFunctionalMenu();

    IQueryLetterFullView clickFirstQueryLetterInSidePanel();

    IGlobalHeader clickDeleteIconOnFirstQueryLetterInSidePanel();

    IQueryLetterFullView verifyRowsCountInQueryLetterWidget(int expectedCount);

    ICaseDetails verifyRowsCountInScheduledCaseComparisonWidget(int expectedCount);

    ICaseComparisonPage clickCompareOnFirstItemInScheduledCaseComparisonWidget();

    ICaseDetails clickRefreshOnScheduledCaseComparisonWidget();

    ICaseDetails verifyColumnsInScheduledCaseComparisonWidget(List<String> expectedColumns);

    ICaseDetails verifyGridValuesAreNotEmptyInScheduledCaseComparisonWidget();

    ICaseDetails verifyStatusOfFirstItemInScheduledCaseComparisonWidget(String expectedStatus);

    ICaseDetails verifyBUChangeHistoryTargetBU(String justification, String targetBU);

    ICaseDetails verifyBUChangeHistoryOriginBU(String justification, String originBU);

    ICaseDetails verifyBUChangeHistoryAssignedBy(String justification, String assignedBy);

    ICaseDetails verifyBUChangeHistoryDateTime(String justification, LocalDateTime dateTime, int timeDiffMinutes);

    ICaseDetails verifyOrderOfColumnsInBusinessUnitChangeHistoryGrid(List<String> listOfColumns);

    ICaseDetails verifyAttachmentPresent(String name);
    List<String> getAttachmentsNames();

    ICaseDetails verifyAttachmentNotPresent(String name);

    ICaseDetails verifyIfAttachmentInGridIsNotPresent(String name);

    IAttachmentFullViewEdit addNewAttachment();

    IAttachmentFullView clickOnAttachmentInGrid(String name);
    ICaseOverviewFullViewEdit clickEditButton();
    ICaseDetails verifyOrderOfColumnsInAttachmentsGrid(List<String> listOfColumns);

    ICaseDetails verifyIntermediaryReportersIsLocatedRightBelowInitialFollowUpSection();

    IIntermediaryReportersFullViewEdit clickNewIntermediaryReporters();

    IIntermediaryReportersFullViewEdit clickIntermediaryReportersEditIcon(String gridLink);

    ICaseDetails verifyOrderOfColumnsInIntermediaryReportersGrid(List<String> listOfColumns);

    ICaseDetails verifyIntermediaryReporterPartyInIntermediaryReportersGrid(String caseVersion, String intermediaryReporterParty);

    ICaseDetails verifyIntermediarySourcePartyInIntermediaryReportersGrid(String caseVersion, String intermediarySourceParty);

    ICaseDetails verifyReportToIntermediaryInIntermediaryReportersGrid(String caseVersion, boolean reportToIntermediary);

    ICaseDetails verifyReportToIntermediarySourceInIntermediaryReportersGrid(String caseVersion, boolean reportToIntermediarySource);

    ICaseDetails verifyIntermediaryReportersCount(int count);

    ICaseDetails verifyReorderButtonIsVisibleUnderIntermediaryReportersGrid();

    IIntermediaryReportersFullView clickOnIntermediaryReporterInGridByIntermediaryReporterParty(String intermediaryReporterParty);

    IDeleteRowOverlay clickIntermediaryReporterDeleteButton(String intermediaryReporter);

    IIntermediaryReportersViewAll clickOnIntermediaryReporterUnderCsrNavigationWidget();

    ILocalManagementPage clickOnLocalManagementUnderCsrNavigationWidget();
    IProceedRecordGlobalFormsOverlay clickOnGlobalFormUnderCsrNavigationWidget();

    ICaseDetails verifyWorkflowStateUnderRoutingHistory(List<String> workflowStates);

    String getCopiedCaseId(String caseNumber, AppUser user);

    IIntermediaryReportersFullViewEdit clickOnIntermediaryReporterInGrid(String event);

    ICaseDetails verifyReferencesCount(int count);

    ICaseDetails verifyBUChangeHistoryJustification(String justification);
}
