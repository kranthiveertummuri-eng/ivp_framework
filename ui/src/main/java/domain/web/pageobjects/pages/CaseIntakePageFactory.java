package domain.web.pageobjects.pages;

import com.codeborne.selenide.SelenideElement;
import component.ApiServices;
import component.IApiServices;
import domain.web.page_objects_unified.overlays.*;
import domain.web.page_objects_unified.pages.*;
import domain.web.pageobjects.components.caseintake.*;
import domain.web.pageobjects.components.caseintake.itemcomponents.*;
import domain.web.pageobjects.components.caseprocessing.CaseProcessingComponents;
import domain.web.pageobjects.components.caseprocessing.ICaseProcessingComponents;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.GlobalSearch;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalSearch;
import domain.web.pageobjects.frames.caseintake.IRecognizeFormFrame;
import domain.web.pageobjects.frames.caseintake.RecognizeFormFrame;
import domain.web.pageobjects.japan.overlays.caseintake.formpreview.FormPrintPreviewJPTab;
import domain.web.pageobjects.japan.overlays.caseintake.formpreview.print.BulkPrintJPOverlay;
import domain.web.pageobjects.japan.overlays.caseprocessing.overlays.CasePrintJPOverlay;
import domain.web.pageobjects.japan.overlays.salesforce.BellNotificationJPOverlay;
import domain.web.pageobjects.overlays.IntakeForm.*;
import domain.web.pageobjects.overlays.caseintake.*;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.CPDBrowserOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ICPDBrowserOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IStudyOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.StudyOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.*;
import domain.web.pageobjects.overlays.caseintake.literatureconfirmationoverlay.ILiteratureConfirmationOverlay;
import domain.web.pageobjects.overlays.caseintake.literatureconfirmationoverlay.LiteratureConfirmationOverlay;
import domain.web.pageobjects.overlays.caseintake.recordinformation.EventProductAssessmentFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IEventProductAssessmentFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.ILiteratureFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IMedicalHistoryFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IProductHistoryFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.LiteratureFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.*;
import domain.web.pageobjects.overlays.caseintake.recordinformation.parent.IParentFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.parent.ParentFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.parent.ParentMedicalHistoryFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.parent.ParentProductHistoryFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.patient.IPatientFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.patient.IPatientLabTestFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.patient.PatientFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.patient.PatientLabTestFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.patient.PatientMedicalHistoryFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.patient.PatientProductHistoryFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.product.IProdDosageFullView;
import domain.web.pageobjects.overlays.caseintake.recordinformation.product.ProdDosageFullView;
import domain.web.pageobjects.overlays.caseintake.studyconfirmationoverlay.IStudyConfirmationOverlay;
import domain.web.pageobjects.overlays.caseintake.studyconfirmationoverlay.StudyConfirmationOverlay;
import domain.web.pageobjects.overlays.caseprocessing.*;
import domain.web.pageobjects.overlays.recognizeform.IVerificationRecognizeFormOverlay;
import domain.web.pageobjects.overlays.recognizeform.VerificationRecognizeFormOverlay;
import domain.web.pageobjects.overlays.salesforce.*;
import domain.web.pageobjects.pages.IntakeItem.*;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeDashboard.IIntakeDashboardPage;
import domain.web.pageobjects.pages.caseintake.intakeDashboard.IntakeDashboardPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IIntakeManualCreationPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IntakeManualCreationPage;
import domain.web.pageobjects.pages.caseintake.recognizeformpage.IRecognizeFormPage;
import domain.web.pageobjects.pages.caseintake.recognizeformpage.RecognizeFormPage;
import domain.web.pageobjects.pages.caseintake.redactformpage.recognizeformpage.IRedactFormPage;
import domain.web.pageobjects.pages.caseintake.redactformpage.recognizeformpage.RedactFormPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.CaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.ICaseItemRecordPage;
import domain.web.pageobjects.pages.salesforce.ILoginPage;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import domain.web.pageobjects.pages.salesforce.LoginPage;
import domain.web.pageobjects.pages.salesforce.UserMenu;
import org.openqa.selenium.By;
import utils.pdf.IPDFReportParsing;
import utils.pdf.PDFReportParsing;

public class CaseIntakePageFactory extends PageFactory {

    public static INavigationMenu getWrappedNavigationMenu() {
        return wrap(new NavigationMenu(), INavigationMenu.class);
    }

    public static IInboxItemsPage getWrappedInboxItems() {
        return wrap(new domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage(), IInboxItemsPage.class);
    }

    public static ICaseItemsPage getWrappedCPItems() {
        return wrap(new CaseItemsPage(), ICaseItemsPage.class);
    }

    public static ILoginPage getWrappedLoginPage() {
        return wrap(new LoginPage(), ILoginPage.class);
    }

    public static IUserMenu getWrappedUserMenu() {
        return wrap(new UserMenu(), IUserMenu.class);
    }

    public static IUserMenuOverlay getWrappedUserMenuOverlay() {
        return wrap(new UserMenuOverlay(), IUserMenuOverlay.class);
    }

    public static IBellNotificationOverlay getWrappedBellNotificationOverlay() {
        return wrap(new BellNotificationOverlay(), IBellNotificationOverlay.class);
    }

    public static IBellNotificationOverlay getWrappedBellNotificationJpOverlay() {
        return wrap(new BellNotificationJPOverlay(), IBellNotificationOverlay.class);
    }

    public static IGlobalHeader getWrappedGlobalHeader() {
        return wrap(new GlobalHeader(), IGlobalHeader.class);
    }

    public static IInboxItemRecordPage getWrappedInboxItemRecord() {
        return wrap(new InboxItemRecordPage(), IInboxItemRecordPage.class);
    }

    public static ICaseItemRecordPage getWrappedCaseItemRecord() {
        return wrap(new CaseItemRecordPage(), ICaseItemRecordPage.class);
    }

    public static IIntakeItemRecordPage getWrappedIntakeItemRecord() {
        return wrap(new IntakeItemRecordPage(), IIntakeItemRecordPage.class);
    }

    public static IIntakeManualCreationPage getWrappedIntakeManualCreationPage() {
        return wrap(new IntakeManualCreationPage(), IIntakeManualCreationPage.class);
    }

    public static IArchiveCPWorklistOverlay getWrappedArchiveCPOverlay() {
        return wrap(new ArchiveCPWorklistOverlay(), IArchiveCPWorklistOverlay.class);
    }

    public static IArchiveCPUIOverlay getWrappedArchiveCPUIOverlay() {
        return wrap(new ArchiveCPUIOverlay(), IArchiveCPUIOverlay.class);
    }

    public static ICasePrintOverlay getWrappedCasePrintOverlay() {
        return wrap(new CasePrintOverlay(), ICasePrintOverlay.class);
    }

    public static ICasePrintOverlay getWrappedCasePrintJPOverlay() {
        return wrap(new CasePrintJPOverlay(), ICasePrintOverlay.class);
    }

    public static ITaskOverlay getWrappedTaskOverlay() {
        return wrap(new TaskOverlay(), ITaskOverlay.class);
    }


    public static ICaseEventOverlay getCaseEventOverlay() {
        return wrap(new CaseEventOverlay(), ICaseEventOverlay.class);
    }

    public static ICaseReferenceTestOverlay getCaseReferenceTestOverlay() {
        return wrap(new CaseReferenceTestOverlay(), ICaseReferenceTestOverlay.class);
    }

    public static ICaseStudyFullView getCaseStudyFullView() {
        return wrap(new CaseStudyFullView(), ICaseStudyFullView.class);
    }

    public static IFormPrintPreviewTab getFormPrintPreviewTab() {
        return wrap(new FormPrintPreviewTab(), IFormPrintPreviewTab.class);
    }

    public static IFormPrintPreviewTab getFormPrintPreviewJPTab() {
        return wrap(new FormPrintPreviewJPTab(), IFormPrintPreviewTab.class);
    }

    public static IAckPrintPreviewTab getAckPrintPreviewTab() {
        return wrap(new AckPrintPreviewTab(), IAckPrintPreviewTab.class);
    }

    public static ICaseStudyGroupFullView getCaseStudyGroupFullView() {
        return wrap(new CaseStudyGroupFullView(), ICaseStudyGroupFullView.class);
    }

    public static ICaseReferenceOverlay getCaseReferenceOverlay() {
        return wrap(new CaseReferenceOverlay(), ICaseReferenceOverlay.class);
    }

    public static ICaseCommentOverlay getCaseCommentOverlay() {
        return wrap(new CaseCommentOverlay(), ICaseCommentOverlay.class);
    }

    public static INarrativeOverlay getNarrativeOverlay() {
        return wrap(new NarrativeCaseOverlay(), INarrativeOverlay.class);
    }

    public static IParentOverlay getParentOverlay() {
        return wrap(new ParentOverlay(), IParentOverlay.class);
    }

    public static IProductOverlay getProductOverlay() {
        return wrap(new ProductOverlay(), IProductOverlay.class);
    }

    public static ICPDBrowserOverlay getCPDBrowserOverlay() {
        return wrap(new CPDBrowserOverlay(), ICPDBrowserOverlay.class);
    }

    public static IMedDRABrowserOverlay getMedDRABrowserOverlay() {
        return wrap(new MedDRABrowserOverlay(), IMedDRABrowserOverlay.class);
    }

    public static IStudyBrowserOverlay getStudyBrowserOverlay() {
        return wrap(new StudyBrowserOverlay(), IStudyBrowserOverlay.class);
    }

    public static IWhoDrugBrowserOverlay getWhoDrugBrowserOverlay() {
        return wrap(new WhoDrugBrowserOverlay(), IWhoDrugBrowserOverlay.class);
    }

    public static IReporterOverlay getReportOverlay() {
        return wrap(new ReporterOverlay(), IReporterOverlay.class);
    }

    public static IDeleteRowOverlay getDeleteRowOverlay() {
        return wrap(new DeleteRowOverlay(), IDeleteRowOverlay.class);
    }

    public static IStudyOverlay getStudyOverlay() {
        return wrap(new StudyOverlay(), IStudyOverlay.class);
    }

    public static ILiteratureOverlay getLiteratureOverlay() {
        return wrap(new LiteratureOverlay(), ILiteratureOverlay.class);
    }

    public static IInitialFollowUpOverlay getInitialFollowUpOverlay() {
        return wrap(new InitialFollowUpOverlay(), IInitialFollowUpOverlay.class);
    }

    public static INoticeOverlay getWrappedNoticeOverlay() {
        return wrap(new NoticeOverlay(), INoticeOverlay.class);
    }

    public static ICanvasOverlay getWrappedCanvasOverlay() {
        return wrap(new CanvasOverlay(), ICanvasOverlay.class);
    }

    public static ILogInOverlay getWrappedLogInOverlay() {
        return wrap(new LogInOverlay(), ILogInOverlay.class);
    }

    public static IAffiliateCompleteOverlay getWrappedAffiliateCompletenOverlay() {
        return wrap(new AffiliateCompleteOverlay(), IAffiliateCompleteOverlay.class);
    }

    public static IAddToAllGroupsOverlay getWrappedAddToAllGroupsOverlay() {
        return wrap(new AddToAllGroupsOverlay(), IAddToAllGroupsOverlay.class);
    }

    public static IVerificationRecognizeFormOverlay getWrappedVerificationRecognizeFormOverlay() {
        return wrap(new VerificationRecognizeFormOverlay(), IVerificationRecognizeFormOverlay.class);
    }

    public static ILiteratureConfirmationOverlay getWrappedLiteratureConfirmationOverlay() {
        return wrap(new LiteratureConfirmationOverlay(), ILiteratureConfirmationOverlay.class);
    }

    public static IStudyConfirmationOverlay getWrappedStudyConfirmationOverlay() {
        return wrap(new StudyConfirmationOverlay(), IStudyConfirmationOverlay.class);
    }

    public static IRecognizeFormFrame getWrappedRecognizeFormFrame() {
        return wrap(new RecognizeFormFrame(), IRecognizeFormFrame.class);
    }

    public static IRecognizeFormPage getWrappedRecognizeFormPage() {
        return wrap(new RecognizeFormPage(), IRecognizeFormPage.class);
    }

    public static IRedactFormPage getWrappedRedactFormPage() {
        return wrap(new RedactFormPage(), IRedactFormPage.class);
    }

    public static IChangeOwnerOverlay getWrappedChangeOwnerOverlay() {
        return wrap(new ChangeOwnerOverlay(), IChangeOwnerOverlay.class);
    }

    public static IUpdateNotificatorComponent getWrappedUpdateNotificatorComponent() {
        return wrap(new UpdateNotificatorComponent(), IUpdateNotificatorComponent.class);
    }

    public static IMarkAsInvalidOverlay getWrappedMarkAsInvalidOverlay() {
        return wrap(new MarkAsInvalidOverlay(), IMarkAsInvalidOverlay.class);
    }

    public static IMarkAsInvalidInboxOverlay getWrappedMarkAsInvalidInboxOverlay() {
        return wrap(new MarkAsInvalidInboxOverlay(), IMarkAsInvalidInboxOverlay.class);
    }

    public static IMarkAsValidOverlay getWrappedMarkAsValidOverlay() {
        return wrap(new MarkAsValidOverlay(), IMarkAsValidOverlay.class);
    }

    public static ITranslationOverlay getTranslationOverlay() {
        return wrap(new TranslationOverlay(), ITranslationOverlay.class);
    }

    public static IIntakeCommentsOverlay getWrappedIntakeCommentsOverlay() {
        return wrap(new IntakeCommentsOverlay(), IIntakeCommentsOverlay.class);
    }

    public static ICreateNewCaseOverlay getWrappedIntakeCreateNewCaseOverlay() {
        return wrap(new CreateNewCaseOverlay(), ICreateNewCaseOverlay.class);
    }

    public static IHoldJustificationIntakeOverlay getWrappedHoldJustificationOverlay() {
        return wrap(new HoldJustificationIntakeOverlay(), IHoldJustificationIntakeOverlay.class);
    }

    public static IPrintOverlay getWrappedPrintOverlay() {
        return wrap(new PrintOverlay(), IPrintOverlay.class);
    }

    public static IBulkPrintOverlay getWrappedWarningOverlay() {
        return wrap(new BulkPrintOverlay(), IBulkPrintOverlay.class);
    }

    public static IBulkPrintWarningOverlay getWrappedBulkPrintWarningOverlay() {
        return wrap(new BulkPrintWarningOverlay(), IBulkPrintWarningOverlay.class);
    }
    public static IMarkAsValidWarningOverlay getWrappedMarkAsValidWarningOverlay() {
        return wrap(new MarkAsValidWarningOverlay(), IMarkAsValidWarningOverlay.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> IRecordPageHeader<T> getWrappedRecordPageHeader(SelenideElement parent, T page) {
        return wrap(new RecordPageHeader<>(parent, page), IRecordPageHeader.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> IPageHeader<T> getWrappedPageHeader(IPageHeader<T> pageHeader) {
        return wrap(pageHeader, IPageHeader.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ICaseOverviewComponent<T> getWrappedCaseOverviewComponent(SelenideElement parent, T page) {
        return wrap(new CaseOverviewComponent<>(parent, page), ICaseOverviewComponent.class);
    }

    public static <T> IActivityPublisherComponent getActivityPublisherComponent(SelenideElement parent, By gridParent) {
        return wrap(new ActivityPublisherComponent(parent, gridParent), IActivityPublisherComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> IPageHeader<T> getWrappedPageHeader(SelenideElement parent, T page) {
        return wrap(new PageHeader<>(parent, page), IPageHeader.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ISourceDocumentsComponent<T> getWrappedSourceDocumentsComponent(SelenideElement parent, T page) {
        return wrap(new SourceDocumentsComponent<>(parent, page), ISourceDocumentsComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> IDuplicateSearchComponent<T> getWrappedDuplicateSearchComponent(SelenideElement parent, T page) {
        return wrap(new DuplicateSearchComponent<>(parent, page), IDuplicateSearchComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> IDuplicateSearchComponent<T> getWrappedDuplicateSearchComponent(IDuplicateSearchComponent<T> duplicateSearchComponent) {
        return wrap(duplicateSearchComponent, IDuplicateSearchComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ICSCaseEventComponent getCaseEventComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSCaseEventComponent(parent, gridParent), ICSCaseEventComponent.class);
    }

    public static <T> ICSReferenceComponent getReferenceComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSReferenceComponent(parent, gridParent), ICSReferenceComponent.class);
    }

    public static <T>IBoxPreviewerComponent getBoxPreviewerComponent(SelenideElement parent) {
        return wrap(new BoxPreviewerComponent(parent), IBoxPreviewerComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ICSCaseReferenceComponent getCaseReferenceComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSCaseReferenceComponent(parent, gridParent), ICSCaseReferenceComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ICSStudyComponent getStudyComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSStudyComponent(parent, gridParent), ICSStudyComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ICSStudyGroupsComponent getStudyGroupsComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSStudyGroupsComponent(parent, gridParent), ICSStudyGroupsComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ICSCaseCommentComponent getCaseCommentComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSCaseCommentComponent(parent, gridParent), ICSCaseCommentComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ICSProductComponent getProductComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSProductComponent(parent, gridParent), ICSProductComponent.class);
    }

    public static <T> ICSNarrativeAndCaseCommentsComponent getNarrativeAndCaseComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSNarrativeAndCaseCommentsComponent(parent, gridParent), ICSNarrativeAndCaseCommentsComponent.class);
    }

    public static <T> IEventHospitalizationComponent getEventHospitalizationComponent(SelenideElement parent, By gridParent) {
        return wrap(new EventHospitalizationComponent(parent, gridParent), IEventHospitalizationComponent.class);
    }

    public static <T> IPriorVaccineRelatedAdverseEventsComponent getPriorVaccineRelatedAdverseEventsComponent(SelenideElement parent, By gridParent) {
        return wrap(new PriorVaccineRelatedAdverseEventsComponent(parent, gridParent), IPriorVaccineRelatedAdverseEventsComponent.class);
    }

    public static <T> IPatientVaccineHistoryComponent getPatientVaccineHistoryComponent(SelenideElement parent, By gridParent) {
        return wrap(new PatientVaccineHistoryComponent(parent, gridParent), IPatientVaccineHistoryComponent.class);
    }

    public static <T> IProductIndicationComponent getProductIndicationComponent(SelenideElement parent, By gridParent) {
        return wrap(new ProductIndicationComponent(parent, gridParent), IProductIndicationComponent.class);
    }

    public static <T> IPatientProductHistoryComponent getPatientProductHistoryComponent(SelenideElement parent, By gridParent) {
        return wrap(new PatientProductHistoryComponent(parent, gridParent), IPatientProductHistoryComponent.class);
    }

    public static <T> IPatientProductMedicalComponent getPatientProductMedicalComponent(SelenideElement parent, By gridParent) {
        return wrap(new PatientProductMedicalComponent(parent, gridParent), IPatientProductMedicalComponent.class);
    }

    public static <T> IPatientLabTestComponent getPatientLabTestComponent(SelenideElement parent, By gridParent) {
        return wrap(new PatientLabTestComponent(parent, gridParent), IPatientLabTestComponent.class);
    }

    public static <T> ICompanyDiagnosisComponent getCompanyDiagnosisComponent(SelenideElement parent, By gridParent) {
        return wrap(new CompanyDiagnosisComponent(parent, gridParent), ICompanyDiagnosisComponent.class);
    }

    public static <T> IParentProductMedicalComponent getParentProductMedicalComponent(SelenideElement parent, By gridParent) {
        return wrap(new ParentProductMedicalComponent(parent, gridParent), IParentProductMedicalComponent.class);
    }

    public static <T> ICauseOfDeathAutopsyComponent getCauseOfDeathAutopsyComponent(SelenideElement parent, By gridParent) {
        return wrap(new CauseOfDeathAutopsyComponent(parent, gridParent), ICauseOfDeathAutopsyComponent.class);
    }

    public static <T> IParentProductHistoryComponent getParentProductHistoryComponent(SelenideElement parent, By gridParent) {
        return wrap(new ParentProductHistoryComponent(parent, gridParent), IParentProductHistoryComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ICSLiteratureComponent getLiteratureComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSLiteratureComponent(parent, gridParent), ICSLiteratureComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ICSReporterComponent getReporterComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSReporterComponent(parent, gridParent), ICSReporterComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ICSPatientComponent getPatientComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSPatientComponent(parent, gridParent), ICSPatientComponent.class);
    }

    public static <T> ICSParentComponent getParentComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSParentComponent(parent, gridParent), ICSParentComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ICSInitialFollowUpComponent getInitialFollowUpComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSInitialFollowUpComponent(parent, gridParent), ICSInitialFollowUpComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> IIntakePageSimilarComponent getWrappedIntakePageComponent(SelenideElement parent, String title, By gridParent) {
        return wrap(new IntakePageSimilarComponent(parent, title, gridParent), IIntakePageSimilarComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ISourceGroupsComponent<T> getWrappedSourceGroupsComponent(SelenideElement parent, T page) {
        return wrap(new SourceGroupsComponent<>(parent, page), ISourceGroupsComponent.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> ISourceDocumentsComponent<T> getWrappedSourceDocumentsComponent(ISourceDocumentsComponent<T> sourceDocumentsComponent) {
        return wrap(sourceDocumentsComponent, ISourceDocumentsComponent.class);
    }

    public static IDeleteItemOverlay getWrappedDeleteItemOverlay() {
        return wrap(new DeleteItemOverlay(), IDeleteItemOverlay.class);
    }

    public static ISelectFieldsToDisplayOverlay getSelectFieldsToDisplayOverlay() {
        return wrap(new SelectFieldsToDisplayOverlay(), ISelectFieldsToDisplayOverlay.class);
    }

    public static <T> ICPOverlayTemplate getIntakePageOverlay(SelenideElement parent) {
        return wrap(new CPOverlayTemplate(parent), ICPOverlayTemplate.class);
    }

    public static IMarkAsInvalidSDOverlay getWrappedMarkAsInvalidSDOverlay() {
        return wrap(new MarkAsInvalidSDOverlay(), IMarkAsInvalidSDOverlay.class);
    }

    public static IEditJustificationSDOverlay getWrappedEditJustificationSDOverlay() {
        return wrap(new EditJustificationSDOverlay(), IEditJustificationSDOverlay.class);
    }

    public static IEditJustificationSDOverlay getArchiveCPOverlay() {
        return wrap(new EditJustificationSDOverlay(), IEditJustificationSDOverlay.class);
    }

    public static IPriorVaccineRelatedAdverseEventOverlay getPriorVaccineRelatedAdverseEventOverlay() {
        return wrap(new PriorVaccineRelatedAdverseEventOverlay(), IPriorVaccineRelatedAdverseEventOverlay.class);
    }

    public static IEventHospitalizationsOverlay getEventHospitalizationOverlay() {
        return wrap(new EventHospitalizationsOverlay(), IEventHospitalizationsOverlay.class);
    }

    public static ICIPatientNeonate getPatientNeonate() {
        return wrap(new CIPatientNeonate(), ICIPatientNeonate.class);
    }

    public static IPatientVaccineHistoryOverlay getPatientVaccineHistoryOverlay() {
        return wrap(new PatientVaccineHistoryOverlay(), IPatientVaccineHistoryOverlay.class);
    }

    public static IPatientProductHistoryOverlay getPatientProductHistoryOverlay() {
        return wrap(new PatientProductHistoryOverlay(), IPatientProductHistoryOverlay.class);
    }

    public static ICauseOfDeathAutopsyOverlay getCauseOfDeathAutopsyOverlay() {
        return wrap(new CauseOfDeathAutopsyOverlay(), ICauseOfDeathAutopsyOverlay.class);
    }

    public static IPatientMedicalHistoryOverlay getPatientMedicalHistoryOverlay() {
        return wrap(new PatientMedicalHistoryOverlay(), IPatientMedicalHistoryOverlay.class);
    }

    public static IPatientLabTestOverlay getPatientLabTestOverlay() {
        return wrap(new PatientLabTestOverlay(), IPatientLabTestOverlay.class);
    }

    public static ICompanyDiagnosisOverlay getCompanyDiagnosisOverlay() {
        return wrap(new CompanyDiagnosisOverlay(), ICompanyDiagnosisOverlay.class);
    }

    public static IParentProductHistoryOverlay getParentProductHistoryOverlay() {
        return wrap(new ParentProductHistoryOverlay(), IParentProductHistoryOverlay.class);
    }

    public static IProductIndicatorFullViewEdit getProductIndicatorOverlay() {
        return wrap(new ProductIndicatorFullViewEdit(), IProductIndicatorFullViewEdit.class);
    }


    public static <T> IBoxPreviewerComponent getWrappedBoxPreviewerComponent(SelenideElement parent) {
        return wrap(new BoxPreviewerComponent(parent), IBoxPreviewerComponent.class);
    }

    public static IRedactOverlay getRedactOverlay() {
        return wrap(new RedactOverlay(), IRedactOverlay.class);
    }

    public static IUploadOverlay getUploadOverlay() {
        return wrap(new UploadOverlay(), IUploadOverlay.class);
    }

    public static IDeleteSourceGroupOverlay getDeleteSourceGroupOverlay() {
        return wrap(new DeleteSourceGroupOverlay(), IDeleteSourceGroupOverlay.class);
    }

    public static <T> ICSEventProductAssessmentComponent getEventProductAssessmentComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSEventProductAssessmentComponent(parent, gridParent), ICSEventProductAssessmentComponent.class);
    }

    public static <T> ICSAttachmentComponent getAttachmentComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSAttachmentComponent(parent, gridParent), ICSAttachmentComponent.class);
    }

    public static <T> ICSCaseErrorWarningComponent getCaseErrorWarningComponent(SelenideElement parent, By gridParent) {
        return wrap(new CSCaseErrorWarningComponent(parent, gridParent), ICSCaseErrorWarningComponent.class);
    }

    public static IRoutingCommentOverlay getRoutingCommentOverlay() {
        return wrap(new RoutingCommentOverlay(), IRoutingCommentOverlay.class);
    }

    @SuppressWarnings("unchecked")
    public static <T> IPotentialDuplicatesComponent<T> getWrappedPotentialDuplicatesComponentComponent(SelenideElement parent, T page) {
        return wrap(new PotentialDuplicatesComponent<>(parent, page), IPotentialDuplicatesComponent.class);
    }

    public static ISourceGroupCommentOverlay getWrappedSourceGroupCommentOverlay() {
        return wrap(new SourceGroupCommentOverlay(), ISourceGroupCommentOverlay.class);
    }

    public static IUploadDuplicateFileOverlay getWrappedUploadDuplicateFileOverlay() {
        return wrap(new UploadDuplicateFileOverlay(), IUploadDuplicateFileOverlay.class);
    }

    public static ICreateNewCategoryOverlay getWrappedCreateCategoryItemOverlay() {
        return wrap(new CreateNewCategaroryOverlay(), ICreateNewCategoryOverlay.class);
    }

    public static IGlobalSearch getWrappedGlobalSearchComponent() {
        return wrap(new GlobalSearch(), IGlobalSearch.class);
    }
    public static <T> ICaseCompareComponent<T> getWrappedCaseCompareComponent(SelenideElement parent, T page) {
        return wrap(new CaseCompareComponent<>(parent, page), ICaseCompareComponent.class);
    }
    public static <T> ISubstanceInformationComponent getSubstanceInformationComponent(SelenideElement parent, By gridParent) {
        return wrap(new SubstanceInformationComponent(parent, gridParent), ISubstanceInformationComponent.class);
    }
    public static <T> IDosageInformationComponent getDosageInformationComponent(SelenideElement parent, By gridParent) {
        return wrap(new DosageInformationComponent(parent, gridParent), IDosageInformationComponent.class);
    }
    public static IDosageOverlay getDosageOverlay(){
        return wrap(new DosageOverlay(), IDosageOverlay.class);
    }

    public static IBulkPrintOverlay getWrappedBulkPrintJPOverlay() {
        return wrap(new BulkPrintJPOverlay(), IBulkPrintOverlay.class);
    }

    public static <T> IIntakeItemsComponent<T> getWrappedIntakeItemsComponent(SelenideElement parent, InboxItemRecordPage inboxItemRecordPage) {
        return wrap(new IntakeItemsComponent<>(parent, inboxItemRecordPage), IIntakeItemsComponent.class);
    }

    public static IiTriageOverlay getItriageOverlay() {
        return wrap(new ITriageOverlay(), IiTriageOverlay.class);
    }

    public static ILiteratureFullView getLiteratureFullView() {
        return wrap(new LiteratureFullView(), ILiteratureFullView.class);
    }

    public static IMedicalHistoryFullView getPatientMedicalHistoryFullView() {
        return wrap(new PatientMedicalHistoryFullView(), IMedicalHistoryFullView.class);
    }

    public static IMedicalHistoryFullView getParentMedicalHistoryFullView() {
        return wrap(new ParentMedicalHistoryFullView(), IMedicalHistoryFullView.class);
    }

    public static IProductHistoryFullView getPatientProductHistoryFullView() {
        return wrap(new PatientProductHistoryFullView(), IProductHistoryFullView.class);
    }

    public static IProductHistoryFullView getParentProductHistoryFullView() {
        return wrap(new ParentProductHistoryFullView(), IProductHistoryFullView.class);
    }

    public static IPatientFullView getPatientFullView() {
        return wrap(new PatientFullView(), IPatientFullView.class);
    }

    public static IProdDosageFullView getDosageFullView() {
        return wrap(new ProdDosageFullView(), IProdDosageFullView.class);
    }

    public static IPatientLabTestFullView getPatientLabTestFullView() {
        return wrap(new PatientLabTestFullView(), IPatientLabTestFullView.class);
    }

    public static IParentFullView getParentFullView() {
        return wrap(new ParentFullView(), IParentFullView.class);
    }
    public static IAddJustificationOverlay getAddJustificationOverley() {
        return wrap(new AddJustificationOverlay(), IAddJustificationOverlay.class);
    }

    public static ICaseProcessingItemScreen getCasePreocessingItemScreen() {
        return wrap(new CaseProcessingItemScreen(), ICaseProcessingItemScreen.class);
    }
    public static IIntakeItemCreation getIntakeCreationPage() {
        return wrap(new IntakeItemCreation(), IIntakeItemCreation.class);
    }
    public static IIntakeDashboardPage getIntakeDashboardPage() {
        return wrap(new IntakeDashboardPage(), IIntakeDashboardPage.class);
    }
    public static IIntakeItemScreen getIntakeScreenPage() {
        return wrap(new IntakeItemScreen(), IIntakeItemScreen.class);
    }
    public static IDuplicateSearchPage getDuplicateSearchOverlay() {
        return wrap(new DuplicateSearchPage(), IDuplicateSearchPage.class);
    }

    public static ICaseComparisonPage getCaseComparisonPage() {
        return wrap(new CaseComparisonPage(), ICaseComparisonPage.class);
    }

    public static <T> ICaseProcessingComponents<T> getCaseProcessingComponents(SelenideElement parent, T page) {
        return wrap(new CaseProcessingComponents<>(parent, page), ICaseProcessingComponents.class);
    }
    public static ICaseProcessingComponents getCaseProcessingComponents() {
        return wrap(new CaseProcessingComponents(), ICaseProcessingComponents.class);
    }
    public static <T> ICaseProcessingComponents<T> getCaseProcessingComponents(SelenideElement parent, String comboboxName, T page) {
        return wrap(new CaseProcessingComponents<>(parent, comboboxName, page), ICaseProcessingComponents.class);
    }

    public static ICaseMergePage getCaseMerge() {
        return wrap(new CaseMergePage(), ICaseMergePage.class);
    }

    public static IProductSectionOverlay getProductSectionOverlay() {
        return wrap(new ProductSectionOverlay(), IProductSectionOverlay.class);
    }
    public static IIntakeItemPage getIntakeItemPage() {
        return wrap(new IntakeItemPage(), IIntakeItemPage.class);
    }

    public static ICaseEventSectionOverlay getCaseEventSectionOverlay() {
        return wrap(new CaseEventSectionOverlay(), ICaseEventSectionOverlay.class);
    }
    public static IStudySectionOverlay getStudySectionOverlay() {
        return wrap(new StudySectionOverlay(), IStudySectionOverlay.class);
    }
    public static ICreateNewCasePopup getCreateNewCasePopup() {
        return wrap(new CreateNewCasePopup(), ICreateNewCasePopup.class);
    }

    public static <T> ILightingCombobox<T> getLightingCombobox(SelenideElement parent, String comboboxName, T page) {
        return wrap(new LightingCombobox<>(parent, comboboxName, page), ILightingCombobox.class);
    }

    public static IStudyBrowserSectionOverlay getStudyBrowserSectionOverlay() {
        return wrap(new StudyBrowserSectionOverlay(), IStudyBrowserSectionOverlay.class);
    }

    public static IApiServices getApiServices() {
        return wrap(new ApiServices(), IApiServices.class);
    }
    public static IEventProductAssessmentFullView getEventProductAssessmentFullView() {
        return wrap(new EventProductAssessmentFullView(), IEventProductAssessmentFullView.class);
    }

    public static IPDFReportParsing getPDFReportParsing() {
        return wrap(new PDFReportParsing(), IPDFReportParsing.class);
    }

    public static IReprocessPopup getReprocessPopup() {
        return wrap(new ReprocessPopup(), IReprocessPopup.class);
    }

}
