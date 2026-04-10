package domain.web.pageobjects.pages.caseintake.intakeitemrecordpage;

import domain.web.pageobjects.components.caseintake.*;
import domain.web.pageobjects.components.caseintake.itemcomponents.*;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidOverlay;
import domain.web.pageobjects.overlays.caseintake.IRoutingCommentOverlay;
import domain.web.pageobjects.overlays.caseintake.literatureconfirmationoverlay.ILiteratureConfirmationOverlay;
import domain.web.pageobjects.overlays.caseintake.studyconfirmationoverlay.IStudyConfirmationOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface IIntakeItemRecordPage {

    IRecordPageHeader<IntakeItemRecordPage> recordPageHeader();

    ISourceDocumentsComponent<IntakeItemRecordPage> getSourceDocumentsComponent();

    IMarkAsInvalidOverlay getMarkAsInvalidOverlay();

    IDuplicateSearchComponent<IIntakeItemRecordPage> getDuplicateSearchComponent();

//    IIntakePageSimilarComponent<IntakeItemRecordPage> getIntakeItemComponent(String title);

    ICSCaseEventComponent getCaseEventComponent();

    ICSStudyComponent getStudyComponent();

    ILiteratureConfirmationOverlay getLiteratureConfirmationOverlay();

    IStudyConfirmationOverlay getStudyConfirmationOverlay();

    IIntakeItemRecordPage verifyIntakePageDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyCaseOverviewComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyStudyComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyLiteratureComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyInitialFollowUpComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyReporterComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyPatientComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyParentComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyProductsComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyEventsComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyEventProductAssessmentsComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyNarrativeCommentsComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyReferencesComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifySummaryComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifySummaryTitlesDisplayed();

    IIntakeItemRecordPage verifyAttachmentsComponentDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage verifyErrorsWarningsComponentDisplayed(boolean isDisplayed);

    ICSCaseReferenceComponent getCaseReferenceComponent();

    ICSCaseCommentComponent getCaseCommentComponent();

    ICSProductComponent getProductComponent();

    ICSLiteratureComponent getLiteratureComponent();

    ICSReporterComponent getReporterComponent();

    ICSPatientComponent getPatientComponent();

    ICSInitialFollowUpComponent getInitialFollowUpComponent();

    ICaseOverviewComponent<IntakeItemRecordPage> getCaseOverviewComponent();

    void verifyToasterMessage(String message);

    void verifyToasterTitle(String message);

    ICSParentComponent getParentComponent();

    IInboxItemRecordPage verifyPopupNotDisplayed();

    ICSEventProductAssessmentComponent getEventProductAssessmentComponent();

    ICSAttachmentComponent getAttachmentComponent();

    ICSCaseErrorWarningComponent getCaseErrorWarningComponent();

    IPotentialDuplicatesComponent<IntakeItemRecordPage> getPotentialDuplicatesComponent();

    IPriorVaccineRelatedAdverseEventsComponent getPriorVaccineRelatedAdverseEventsComponent();

    void closeToaster();

    void closeLastWindow();

    IPatientVaccineHistoryComponent getPatientVaccineHistoryComponent();

    IPatientProductHistoryComponent getPatientProductHistoryComponent();

    IParentProductHistoryComponent getParentProductHistoryComponent();

    IIntakeItemRecordPage verifyAccessToIntakePage(boolean isExist);

    IProductIndicationComponent getProductIndicationComponent();

    IPatientProductMedicalComponent getPatientMedicalHistoryComponent();

    ICauseOfDeathAutopsyComponent getCauseOfDeathAutopsyComponent();

    IParentProductMedicalComponent getParentMedicalHistoryComponent();

    IPatientLabTestComponent getPatientLabTestComponent();

    ICSNarrativeAndCaseCommentsComponent getNarrativeCommentsComponent();

    ICompanyDiagnosisComponent getCompanyDiagnosisComponent();

    IEventHospitalizationComponent getEventHospitalizationComponent();

    IActivityPublisherComponent getActivityPublisherComponent();

    IRoutingCommentOverlay getRoutingCommentOverlay();

    ICSStudyGroupsComponent getStudyGroupsComponent();

    IBoxPreviewerComponent getBoxPreviewerComponent();

    ICSReferenceComponent getReferenceTestComponent();
    ICaseCompareComponent<IIntakeItemRecordPage> getCaseCompareComponent();
    ISubstanceInformationComponent getSubstanceInformationComponent();
    IDosageInformationComponent getDosageInformationComponent();

    IIntakeItemRecordPage rememberIntakeIdFromCurrentUrl();
}
