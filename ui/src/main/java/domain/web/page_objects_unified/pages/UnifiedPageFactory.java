package domain.web.page_objects_unified.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import domain.web.page_objects_unified.overlays.*;
import domain.web.pageobjects.components.caseintake.*;
import domain.web.pageobjects.components.caseintake.itemcomponents.*;
import domain.web.pageobjects.components.caseprocessing.CaseProcessingComponents;
import domain.web.pageobjects.components.caseprocessing.ICaseProcessingComponents;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;
import domain.web.pageobjects.overlays.IntakeForm.ProductSectionOverlay;
import domain.web.pageobjects.overlays.caseintake.*;

import domain.web.page_objects_unified.overlays.INoticeOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ITriageOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IiTriageOverlay;
import domain.web.page_objects_unified.overlays.NoticeOverlay;
import domain.web.pageobjects.overlays.caseprocessing.*;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.CaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import data.dto.ModifyXmlModelDto;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CPRecordPageHeader;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.ICPRecordPageHeader;
import domain.web.pageobjects.pages.caseprocessing.localcaseitems.ILocalCaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.localcaseitems.LocalCaseItemsPage;
import org.openqa.selenium.support.PageFactory;
import xml.modifyXml.IModifyXml;
import xml.modifyXml.ModifyXml;

import static domain.web.pageobjects.pages.PageFactory.wrap;


public class UnifiedPageFactory extends PageFactory {

    public static <T> ICaseDetails getCaseDetailsPage() {
        return wrap(new CaseDetails(), ICaseDetails.class);
    }

    public static <T> ICaseProcessingComponents<T> getCaseProcessingComponents(SelenideElement parent, String comboboxName, T page) {
        return wrap(new CaseProcessingComponents<>(parent, comboboxName, page), ICaseProcessingComponents.class);
    }

    public static <T> ICaseProcessingComponents<T> getCaseProcessingComponents(SelenideElement parent, T page) {
        return wrap(new CaseProcessingComponents<>(parent, page), ICaseProcessingComponents.class);
    }

    public static <T> IPageHeader<T> getWrappedPageHeader(SelenideElement parent, T page) {
        return wrap(new PageHeader<>(parent, page), IPageHeader.class);
    }

    public static <T> IPageHeader<T> getWrappedPageHeader(IPageHeader<T> pageHeader) {
        return wrap(pageHeader, IPageHeader.class);
    }
    public static IPageHeader getWrappedPageHeader() {
        return wrap(new PageHeader(Selenide.$x("/*"), null), IPageHeader.class);
    }

    public static IReporterGridView getReporterGridView() {
        return wrap(new ReporterGridView(), IReporterGridView.class);
    }

    public static IReporterFullView getReporterFullView() {
        return wrap(new ReporterFullView(), IReporterFullView.class);
    }

    public static IReporterFullViewEdit getReporterFullViewEdit() {
        return wrap(new ReporterFullViewEdit(), IReporterFullViewEdit.class);
    }

    public static ICPReporterBrowserOverlay getReporterBrowserOverlay() {
        return wrap(new CPReporterBrowserOverlay(), ICPReporterBrowserOverlay.class);
    }

    public static IEPALicensesOverlay getEPALicensesOverlay() {
        return wrap(new EPALicensesOverlay(), IEPALicensesOverlay.class);
    }

    public static ICompanyDiagnosisFullView getCompanyDiagnosisFullView() {

        return wrap(new CompanyDiagnosisFullView(), ICompanyDiagnosisFullView.class);
    }

    public static ICompanyDiagnosisFullViewEdit getCompanyDiagnosisFullViewEdit() {
        return wrap(new CompanyDiagnosisFullViewEdit(), ICompanyDiagnosisFullViewEdit.class);
    }

    public static IPatientLabTestFullView getPatientLabTestFullView() {
        return wrap(new PatientLabTestFullView(), IPatientLabTestFullView.class);
    }

    public static IPatientLabTestFullViewEdit getPatientLabTestFullViewEdit() {
        return wrap(new PatientLabTestFullViewEdit(), IPatientLabTestFullViewEdit.class);
    }

    public static IPatientMedicalHistoryFullViewEdit getPatientMedicalHistoryFullViewEdit() {
        return wrap(new PatientMedicalHistoryFullViewEdit(), IPatientMedicalHistoryFullViewEdit.class);
    }

    public static IPatientMedicalHistoryOverlay getPatientMedicalHistoryOverlay() {
        return wrap(new PatientMedicalHistoryOverlay(), IPatientMedicalHistoryOverlay.class);
    }

    public static IPatientProductHistoryOverlay getPatientProductHistoryOverlay() {
        return wrap(new PatientProductHistoryOverlay(), IPatientProductHistoryOverlay.class);
    }

    public static IPatientFullViewEdit getPatientFullViewEditPage() {
        return wrap(new PatientFullViewEdit(), IPatientFullViewEdit.class);
    }

    public static IPatientFullView getPatientFullViewPage() {
        return wrap(new PatientFullView(), IPatientFullView.class);
    }

    public static IParentFullViewEdit getParentFullViewEditPage() {
        return wrap(new ParentFullViewEdit(), IParentFullViewEdit.class);
    }

    public static IParentFullView getParentFullViewPage() {
        return wrap(new ParentFullView(), IParentFullView.class);
    }

    public static IRaceFullViewEdit getRaceFullViewEditPage() {
        return wrap(new RaceFullViewEdit(), IRaceFullViewEdit.class);
    }

    public static IRaceFullView getRaceFullViewPage() {
        return wrap(new RaceFullView(), IRaceFullView.class);
    }


    public static IProductIndicationFullViewEdit getProductIndicationFullViewEditPage() {
        return wrap(new ProductIndicationFullViewEdit(), IProductIndicationFullViewEdit.class);
    }

    public static IProductHistoryFullViewEdit getProductHistoryFullViewEditPage() {
        return wrap(new ProductHistoryFullViewEdit(), IProductHistoryFullViewEdit.class);
    }

    public static IProductHistoryFullView getProductHistoryFullViewPage() {
        return wrap(new ProductHistoryFullView(), IProductHistoryFullView.class);
    }

    public static IMedicalHistoryFullViewEdit getMedicalHistoryFullViewEditPage() {
        return wrap(new MedicalHistoryFullViewEdit(), IMedicalHistoryFullViewEdit.class);
    }

    public static IMedicalHistoryFullView getMedicalHistoryFullViewPage() {
        return wrap(new MedicalHistoryFullView(), IMedicalHistoryFullView.class);
    }

    public static IPatientOtherRelevantExamsFullViewEdit getPatientOtherRelevantExamsFullViewEditPage() {
        return wrap(new PatientOtherRelevantExamsFullViewEdit(), IPatientOtherRelevantExamsFullViewEdit.class);
    }

    public static IPatientOtherRelevantExamsFullView getPatientOtherRelevantExamsFullViewPage() {
        return wrap(new PatientOtherRelevantExamsFullView(), IPatientOtherRelevantExamsFullView.class);
    }

    public static INeonateFullViewEdit getNeonateFullViewEditPage() {
        return wrap(new NeonateFullViewEdit(), INeonateFullViewEdit.class);
    }

    public static INeonateFullView getNeonateFullViewPage() {
        return wrap(new NeonateFullView(), INeonateFullView.class);
    }

    public static ICauseOfDeathAutopsyFullViewEdit getCauseOfDeathAutopsyFullViewEditPage() {
        return wrap(new CauseOfDeathAutopsyFullViewEdit(), ICauseOfDeathAutopsyFullViewEdit.class);
    }

    public static ICauseOfDeathAutopsyFullView getCauseOfDeathAutopsyFullViewPage() {
        return wrap(new CauseOfDeathAutopsyFullView(), ICauseOfDeathAutopsyFullView.class);
    }

    public static IPriorVaccineRelatedAdverseEventFullViewEdit getPriorVaccineRelatedAdverseEventFullViewEditPage() {
        return wrap(new PriorVaccineRelatedAdverseEventFullViewEdit(), IPriorVaccineRelatedAdverseEventFullViewEdit.class);
    }

    public static IPriorVaccineRelatedAdverseEventFullView getPriorVaccineRelatedAdverseEventFullViewPage() {
        return wrap(new PriorVaccineRelatedAdverseEventFullView(), IPriorVaccineRelatedAdverseEventFullView.class);
    }

    public static IVaccineHistoryFullViewEdit getVaccineHistoryFullViewEditPage() {
        return wrap(new VaccineHistoryFullViewEdit(), IVaccineHistoryFullViewEdit.class);
    }

    public static IVaccineHistoryFullView getVaccineHistoryFullViewPage() {
        return wrap(new VaccineHistoryFullView(), IVaccineHistoryFullView.class);
    }

    public static IEventFullViewEdit getEventFullViewEdit() {
        return wrap(new EventFullViewEdit(), IEventFullViewEdit.class);
    }

    public static IEventFullView getEventFullView() {
        return wrap(new EventFullView(), IEventFullView.class);
    }

    public static IProductFullView getProductFullView() {
        return wrap(new ProductFullView(), IProductFullView.class);
    }

    public static ITask getTaskView() {
        return wrap(new Task(), ITask.class);
    }

    public static IEditTask getEditTaskView() {
        return wrap(new EditTask(), IEditTask.class);
    }

    public static IProductDeviceCodesFullViewEdit getProductDeviceCodesFullViewEdit() {
        return wrap(new ProductDeviceCodesFullViewEdit(), IProductDeviceCodesFullViewEdit.class);
    }

    public static IProductDeviceCodeFullView getProductDeviceCodeFullView() {
        return wrap(new ProductDeviceCodeFullView(), IProductDeviceCodeFullView.class);
    }

    public static IProductFullViewEdit getProductFullViewEdit() {
        return wrap(new ProductFullViewEdit(), IProductFullViewEdit.class);
    }

    public static ISubstanceInformationEditPage getSubstanceInformationEdit() {
        return wrap(new SubstanceInformationEditPage(), ISubstanceInformationEditPage.class);
    }

    public static ISubstanceInformationGridViewPage getSubstanceInformationGridView() {
        return wrap(new SubstanceInformationGridViewPage(), ISubstanceInformationGridViewPage.class);
    }

    public static ISubstanceInformationFullViewPage getSubstanceInformationFullView() {
        return wrap(new SubstanceInformationFullViewPage(), ISubstanceInformationFullViewPage.class);
    }

    public static IParentProductHistoryGridViewPage getParentProdHistoryGridViewPage() {
        return wrap(new ParentProductHistoryGridViewPage(), IParentProductHistoryGridViewPage.class);
    }

    public static IParentProductHistoryFullView getParentProductHistoryFullView() {
        return wrap(new ParentProductHistoryFullView(), IParentProductHistoryFullView.class);
    }

    public static IProductInformationFullViewEdit getProductEditFullViewPage() {
        return wrap(new ProductInformationFullViewEdit(), IProductInformationFullViewEdit.class);
    }

    public static IEventProductAssessmentFullView getEventProductAssessmentFullView() {
        return wrap(new EventProductAssessmentFullView(), IEventProductAssessmentFullView.class);
    }

    public static IEventProductAssessmentFullViewEdit getEventProductAssessmentFullViewEdit() {
        return wrap(new EventProductAssessmentFullViewEdit(), IEventProductAssessmentFullViewEdit.class);
    }

    public static INarrativeCaseCommentsFullViewEdit getNarrativeCaseCommentsFullViewEdit() {
        return wrap(new NarrativeCaseCommentsFullViewEdit(), INarrativeCaseCommentsFullViewEdit.class);
    }

    public static INarrativeCaseCommentsFullView getNarrativeCaseCommentsFullView() {
        return wrap(new NarrativeCaseCommentsFullView(), INarrativeCaseCommentsFullView.class);

    }

/*    public static ICaseOverviewFullView getCaseOverviewFullView() {
        return wrap(new CaseOverviewFullView(), ICaseOverviewFullView.class);
    }*/

    public static ICaseOverviewFullView getCaseOverviewFullView() {
        return wrap(new CaseOverviewFullView(), ICaseOverviewFullView.class);
    }

    public static ICaseOverviewFullViewEdit getCaseOverviewFullViewEdit() {
        return wrap(new CaseOverviewFullViewEdit(), ICaseOverviewFullViewEdit.class);
    }

    public static ICaseErrorWarnings getCaseErrorWarnings() {
        return wrap(new CaseErrorWarnings(), ICaseErrorWarnings.class);
    }

    public static IHospitalizationFullView getHospitalizationFullview() {

        return wrap(new HospitalizationFullview(), IHospitalizationFullView.class);
    }

    public static IHospitalizationFullViewEdit getHospitalizationFullViewEdit() {
        return wrap(new HospitalizationFullViewEdit(), IHospitalizationFullViewEdit.class);
    }


    public static ILinkToDiagnosisFullView getLinkToDiagnosisFullView() {
        return wrap(new LinkToDiagnosisFullView(), ILinkToDiagnosisFullView.class);
    }

    public static ILinkToDiagnosisFullViewEdit getLinkToDiagnosisFullViewEdit() {
        return wrap(new LinkToDiagnosisFullViewEdit(), ILinkToDiagnosisFullViewEdit.class);
    }

    public static ITreatmentProductFullView getTreatmentProductFullView() {
        return wrap(new TreatmentProductFullView(), ITreatmentProductFullView.class);
    }

    public static ITreatmentProductFullViewEdit getTreatmentProductFullViewEdit() {
        return wrap(new TreatmentProductFullViewEdit(), ITreatmentProductFullViewEdit.class);
    }

    public static ILiteratureFullViewEdit getLiteratureFullViewEditPage() {
        return wrap(new LiteratureFullViewEdit(), ILiteratureFullViewEdit.class);
    }

    public static ILiteratureFullView getLiteratureFullView() {
        return wrap(new LiteratureFullView(), ILiteratureFullView.class);

    }

    public static IProdDosageFullView getProdDosageFullViewPage() {
        return wrap(new ProdDosageFullView(), IProdDosageFullView.class);
    }

    public static IProdDosageFullViewEdit getProdDosageFullViewEditPage() {
        return wrap(new ProdDosageFullViewEdit(), IProdDosageFullViewEdit.class);

    }


    public static IProductIndicationFullView getProductIndicationFullView() {
        return wrap(new ProductIndicationFullView(), IProductIndicationFullView.class);
    }

    public static IBatchInformationFullView getBatchInformationFullViewPage() {
        return wrap(new BatchInformationFullView(), IBatchInformationFullView.class);
    }

    public static IBatchInformationFullViewEdit getBatchInformationFullViewEditPage() {
        return wrap(new BatchInformationFullViewEdit(), IBatchInformationFullViewEdit.class);
    }

    public static IQAInvestigationFullViewEdit getQAInvestigationFullViewEdit() {
        return wrap(new QAInvestigationFullViewEdit(), IQAInvestigationFullViewEdit.class);
    }

    public static IQAInvestigationFullView getQAInvestigationFullView() {
        return wrap(new QAInvestigationFullView(), IQAInvestigationFullView.class);
    }

    public static IStudyFullView getStudyFullView() {
        return wrap(new StudyFullView(), IStudyFullView.class);
    }

    public static IStudyArmFullView getStudyArmFullView() {
        return wrap(new StudyArmFullView(), IStudyArmFullView.class);
    }

    public static IStudyProductGroupFullView getStudyProductGroupFullView() {
        return wrap(new StudyProductGroupFullView(), IStudyProductGroupFullView.class);
    }


    public static IStudyFullViewEdit getStudyFullViewEdit() {
        return wrap(new StudyFullViewEdit(), IStudyFullViewEdit.class);
    }
    public static IIntermediaryReportersFullViewEdit getIntermediaryReportersFullViewEdit() {
        return wrap(new IntermediaryReportersFullViewEdit(), IIntermediaryReportersFullViewEdit.class);
    }
    public static IIntermediaryReportersFullView getIntermediaryReportersFullView() {
        return wrap(new IntermediaryReportersFullView(), IIntermediaryReportersFullView.class);
    }
    public static ICaseDetails getWrappedCaseScreen() {
        return wrap(new CaseDetails(), ICaseDetails.class);
    }

    public static IAttachmentFullView getAttachmentFullView() {
        return wrap(new AttachmentFullView(), IAttachmentFullView.class);
    }

    public static IAttachmentFullViewEdit getAttachmentFullViewEdit() {
        return wrap(new AttachmentFullViewEdit(), IAttachmentFullViewEdit.class);
    }

    public static IRoutingForLocalCases getRoutingLocalCases() {
        return wrap(new RoutingForLocalCases(), IRoutingForLocalCases.class);
    }

    public static IProductSectionOverlay getProductSectionOverlay() {
        return wrap(new ProductSectionOverlay(), IProductSectionOverlay.class);
    }

    public static ICaseProcessingComponents getCaseProcessingComponents() {
        return wrap(new CaseProcessingComponents(), ICaseProcessingComponents.class);
    }

    public static ICaseProcessingComponents getCaseIntakeComponents() {
        return wrap(new CaseProcessingComponents(), ICaseProcessingComponents.class);
    }

    public static IInitialFollowUpFullView getInitialFollowUpFullView() {
        return wrap(new InitialFollowUpFullView(), IInitialFollowUpFullView.class);
    }

    public static IInitialFollowUpFullViewEdit getInitialFollowUpFullViewEdit() {
        return wrap(new InitialFollowUpFullViewEdit(), IInitialFollowUpFullViewEdit.class);
    }

    public static ITherapyDateFullView getTherapyDateFullViewPage() {
        return wrap(new TherapyDateFullView(), ITherapyDateFullView.class);
    }

    public static ITherapyDateFullViewEdit getTherapyDateFullViewEditPage() {
        return wrap(new TherapyDateFullViewEdit(), ITherapyDateFullViewEdit.class);
    }

    public static ILocalPacketView getLocalPacketView() {
        return wrap(new LocalPacketView(), ILocalPacketView.class);
    }

    public static ILocalPacketEventView getLocalPacketEventView() {
        return wrap(new LocalPacketEventView(), ILocalPacketEventView.class);
    }

    public static ILocalPacketEventProdAssessmentView getLocalPacketEventProdAssessmentView() {
        return wrap(new LocalPacketEventProdAssessmentView(), ILocalPacketEventProdAssessmentView.class);
    }
    public static ILocalPacketEventProdAssessmentFullViewEdit getLocalPacketEventProdAssessmentFullViewEdit() {
        return wrap(new LocalPacketEventProdAssessmentFullViewEdit(), ILocalPacketEventProdAssessmentFullViewEdit.class);
    }

    public static ILocalPacketNarrativeCommentsView getLocalPacketNarrativeCommentsView() {
        return wrap(new LocalPacketNarrativeCommentsView(), ILocalPacketNarrativeCommentsView.class);
    }

    public static ILocalPacketNarrativeCommentsFullViewEdit getLocalPacketNarrativeCommentsFullViewEdit() {
        return wrap(new LocalPacketNarrativeCommentsFullViewEdit(), ILocalPacketNarrativeCommentsFullViewEdit.class);
    }

    public static ILocalPacketProdView getLocalPacketProdView() {
        return wrap(new LocalPacketProdView(), ILocalPacketProdView.class);
    }

    public static ILocalPacketProdFullViewEdit getLocalPacketProdFullViewEdit() {
        return wrap(new LocalPacketProdFullViewEdit(), ILocalPacketProdFullViewEdit.class);
    }

    public static ILocalPacketProdVaccineView getLocalPacketProdVaccineView() {
        return wrap(new LocalPacketProdVaccineView(), ILocalPacketProdVaccineView.class);
    }

    public static ILocalPacketProdDeviceView getLocalPacketProdDeviceView() {
        return wrap(new LocalPacketProdDeviceView(), ILocalPacketProdDeviceView.class);
    }

    public static ILocalPacketAttachmentView getLocalPacketAttachmentView() {
        return wrap(new LocalPacketAttachmentView(), ILocalPacketAttachmentView.class);
    }

    public static IPatientVaccineHistoryFullView getPatientVaccineHistoryFullView() {
        return wrap(new PatientVaccineHistoryFullView(), IPatientVaccineHistoryFullView.class);
    }

    public static IPatientVaccineHistoryFullViewEdit getPatientVaccineHistoryFullViewEdit() {
        return wrap(new PatientVaccineHistoryFullViewEdit(), IPatientVaccineHistoryFullViewEdit.class);
    }

    public static IPatientProductHistoryFullView getPatientProductHistoryFullView() {
        return wrap(new PatientProductHistoryFullView(), IPatientProductHistoryFullView.class);
    }

    public static IPatientProductHistoryFullViewEdit getPatientProductHistoryFullViewEdit() {
        return wrap(new PatientProductHistoryFullViewEdit(), IPatientProductHistoryFullViewEdit.class);
    }

    public static IReferencesFullView getReferencesFullView() {
        return wrap(new ReferencesFullView(), IReferencesFullView.class);
    }

    public static IGlobalHeader getWrappedGlobalHeader() {
        return wrap(new GlobalHeader(), IGlobalHeader.class);
    }

    public static IParentProductHistoryFullViewEdit getParentProductHistoryFullViewEditPage() {
        return wrap(new ParentProductHistoryFullViewEdit(), IParentProductHistoryFullViewEdit.class);
    }

    public static IPatientMedicalHistoryFullView getPatientMedicalHistoryFullView() {
        return wrap(new PatientMedicalHistoryFullView(), IPatientMedicalHistoryFullView.class);
    }

    public static IParentMedicalHistoryFullView getParentMedicalHistoryFullView() {
        return wrap(new ParentMedicalHistoryFullView(), IParentMedicalHistoryFullView.class);
    }

    public static IParentMedicalHistoryFullViewEdit getParentMedicalHistoryFullViewEdit() {
        return wrap(new ParentMedicalHistoryFullViewEdit(), IParentMedicalHistoryFullViewEdit.class);
    }

    public static IQueryLetterViewAll getQueryLetterViewAll() {
        return wrap(new QueryLetterViewAll(), IQueryLetterViewAll.class);
    }
    public static IIntermediaryReportersViewAll getIntermediaryReporterViewAll() {
        return wrap(new IntermediaryReportersViewAll(), IIntermediaryReportersViewAll.class);
    }
    public static IProceedRecordGlobalFormsOverlay getProceedRecordGlobalFormsOverlay() {
        return wrap(new ProceedRecordGlobalFormsOverlay(), IProceedRecordGlobalFormsOverlay.class);
    }
    public static IGlobalFormsFullView getGlobalFormsFullView() {
        return wrap(new GlobalFormsFullView(), IGlobalFormsFullView.class);
    }
    public static ICPCaseNarrativeOverlay getCaseNarrativeOverlay() {
        return wrap(new CPCaseNarrativeOverlay(), ICPCaseNarrativeOverlay.class);
    }

    public static ICPJDrugBrowserOverlay getJDrugBrowserOverlay() {
        return wrap(new CPJDrugBrowserOverlay(), ICPJDrugBrowserOverlay.class);
    }

    public static IMeddraBrowserSectionOverlay getMeddraBrowserSectionOverlay() {
        return wrap(new MeddraBrowserSectionOverlay(), IMeddraBrowserSectionOverlay.class);
    }

    public static IProductDeviceCodeOverlay getProductDeviceCodeOverlay() {
        return wrap(new ProductDeviceCodeOverlay(), IProductDeviceCodeOverlay.class);
    }

    public static ICPDBrowserOverlay getCPDBrowserOverlay() {
        return wrap(new CPDBrowserOverlay(), ICPDBrowserOverlay.class);
    }

    public static ICustomizeColumnsOverlay getCustomizeColumnsDialog() {
        return wrap(new CustomizeColumnsOverlay(), ICustomizeColumnsOverlay.class);
    }

    public static IStudyOverlay getStudyOverlay() {
        return wrap(new StudyOverlay(), IStudyOverlay.class);
    }

    public static IDuplicateSearchPage getDuplicateSearchPage() {
        return wrap(new DuplicateSearchPage(), IDuplicateSearchPage.class);
    }

    public static ICaseComparisonPage getCaseComparisonPage() {
        return wrap(new CaseComparisonPage(), ICaseComparisonPage.class);
    }

    public static ICaseMergePage getCaseMergePage() {
        return wrap(new CaseMergePage(), ICaseMergePage.class);
    }

    public static IModifyXml getWrappedModifyXml(ModifyXmlModelDto modifyXmlModelDto) {
        return wrap(new ModifyXml(modifyXmlModelDto), IModifyXml.class);
    }

    public static IInboxItemRecordPage getWrappedInboxItemRecord() {
        return wrap(new InboxItemRecordPage(), IInboxItemRecordPage.class);
    }

    public static IIntakeItemRecordPage getWrappedIntakeItemRecord() {
        return wrap(new IntakeItemRecordPage(), IIntakeItemRecordPage.class);
    }

    public static IProductIndicatorFullViewEdit getProductIndicatorFullViewEdit() {
        return wrap(new ProductIndicatorFullViewEdit(), IProductIndicatorFullViewEdit.class);
    }

    public static IAddJustificationOverlay getAddJustificationOverlay() {
        return wrap(new AddJustificationOverlay(), IAddJustificationOverlay.class);
    }

    public static IQueryLetterOverlay getQueryLetterOverlay() {
        return wrap(new QueryLetterOverlay(), IQueryLetterOverlay.class);
    }

    public static IQueryLetterUploadFileOverlay getQueryLetterUploadFileOverlay() {
        return wrap(new QueryLetterUploadFileOverlay(), IQueryLetterUploadFileOverlay.class);
    }

    public static IQueryLetterFullView getQueryLetterFullView() {
        return wrap(new QueryLetterFullView(), IQueryLetterFullView.class);
    }

    public static IQueryLetterAttachmentDocumentPreview getQueryLetterAttachmentDocumentPreview() {
        return wrap(new QueryLetterAttachmentDocumentPreview(), IQueryLetterAttachmentDocumentPreview.class);
    }
    public static IAttachmentDocumentPreview getAttachmentDocumentPreview() {
        return wrap(new AttachmentDocumentPreview(), IAttachmentDocumentPreview.class);
    }

    public static IIntakeSearchPage getIntakeSearchPage() {
        return wrap(new IntakeSearchPage(), IIntakeSearchPage.class);
    }

    public static ICreateNewCaseOverlay getCreateNewCaseOverlay() {
        return wrap(new CreateNewCaseOverlay(), ICreateNewCaseOverlay.class);
    }

    public static IWhoDrugBrowserOverlay getWhoDrugBrowserOverlay() {
        return wrap(new WhoDrugBrowserOverlay(), IWhoDrugBrowserOverlay.class);
    }

    public static IArchiveJustificationOverlay getArchiveJustificationOverlay() {
        return wrap(new ArchiveJustificationOverlay(), IArchiveJustificationOverlay.class);
    }
    public static IUtilityBarFooter getUtilityBarFooter() {
        return wrap(new UtilityBarFooter(), IUtilityBarFooter.class);
    }
    public static IRecordPageHeader getRecordPageHeader() {
        return wrap(new RecordPageHeader(), IRecordPageHeader.class);
    }

    public static IUnarchiveJustificationOverlay getUnarchiveJustificationOverlay() {
        return wrap(new UnarchiveJustificationOverlay(), IUnarchiveJustificationOverlay.class);
    }

    public static IJustificationWarningOverlay getJustificationWarningOverlay(final String title) {
        return wrap(new JustificationWarningOverlay(title), IJustificationWarningOverlay.class);
    }
    public static ISwitchBusinessUnitOverlay getSwitchBusinessUnitOverlay() {
        return wrap(new SwitchBusinessUnitOverlay(), ISwitchBusinessUnitOverlay.class);
    }

    public static ICaseItemsPage getCaseItemsPage() {
        return wrap(new CaseItemsPage(), ICaseItemsPage.class);
    }
    public static ILocalCaseItemsPage getLocalCaseItemsPage() {
        return wrap(new LocalCaseItemsPage(), ILocalCaseItemsPage.class);
    }

    public static IChangeBUOverlay getChangeBUOverlay() {
        return wrap(new ChangeBUOverlay(), IChangeBUOverlay.class);
    }

    public static IChangeBUOverlayCP getChangeBUOverlayCP() {
        return wrap(new ChangeBUOverlayCP(), IChangeBUOverlayCP.class);
    }

    public static ISelectSourceDocumentOverlay getSelectSourceDocumentOverlay() {
        return wrap(new SelectSourceDocumentOverlay(), ISelectSourceDocumentOverlay.class);
    }

    public static IDocumentViewerPage getDocumentViewerPage() {
        return wrap(new DocumentViewerPage(), IDocumentViewerPage.class);
    }

    public static IDeleteAttachmentJustificationOverlay getDeleteAttachmentJustificationOverlay() {
        return wrap(new DeleteAttachmentJustificationOverlay(), IDeleteAttachmentJustificationOverlay.class);
    }

    public static IiTriageOverlay getItriageOverlay() {
        return wrap(new ITriageOverlay(), IiTriageOverlay.class);
    }

    public static ICPRecordPageHeader getCPRecordPageHeader() {
        return wrap(new CPRecordPageHeader(), ICPRecordPageHeader.class);
    }

    public static ICopyCaseOverlay getCopyCaseOverlay() {
        return wrap(new CopyCaseOverlay(), ICopyCaseOverlay.class);
    }
    public static ILocalManagementPage getLocalManagementPage() {
        return wrap(new LocalManagementPage(), ILocalManagementPage.class);
    }
    public static ILocalPacketFullViewEdit getLocalPacketFullViewEdit() {
        return wrap(new LocalPacketFullViewEdit(), ILocalPacketFullViewEdit.class);
    }
    public static ILocalPacketProdVaccineFullViewEdit getLocalPacketProdVaccineFullViewEdit() {
        return wrap(new LocalPacketProdVaccineFullViewEdit(), ILocalPacketProdVaccineFullViewEdit.class);
    }
    public static ILocalPacketProdDeviceFullViewEdit getLocalPacketProdVDeviceFullViewEdit() {
        return wrap(new LocalPacketProdDeviceFullViewEdit(), ILocalPacketProdDeviceFullViewEdit.class);
    }
    
    public static IRoutingCommentOverlay getRoutingCommentOverlay() {
        return wrap(new RoutingCommentOverlay(), IRoutingCommentOverlay.class);
    }
    public static INavigationMenu getNavigationMenu() {
        return wrap(new NavigationMenu(), INavigationMenu.class);
    }

    public static IQuickActionsErrorOverlay getQuickActionsErrorOverlay() {
        return wrap(new QuickActionsErrorOverlay(), IQuickActionsErrorOverlay.class);
    }
    public static ILocalPacketDeleteOverlay getLocalPacketDeleteOverlay() {
        return wrap(new LocalPacketDeleteOverlay(), ILocalPacketDeleteOverlay.class);
    }

    public static ILocalPacketUnDeleteOverlay getLocalPacketUnDeleteOverlay() {
        return wrap(new LocalPacketUnDeleteOverlay(), ILocalPacketUnDeleteOverlay.class);
    }
    public static ILocalPacketDeleteConfirmOverlay getLocalPacketDeleteConfirmOverlay() {
        return wrap(new LocalPacketDeleteConfirmOverlay(), ILocalPacketDeleteConfirmOverlay.class);
    }
    public static IRouteCaseBackwardsOverlay getRouteCaseBackwardsOverlay() {
        return wrap(new RouteCaseBackwardsOverlay(), IRouteCaseBackwardsOverlay.class);
    }

    public static IActivityPublisherComponent getActivityPublisherComponent() {
        return wrap(new ActivityPublisherComponent(), IActivityPublisherComponent.class);
    }
    public static IProductHistorySubstanceInformationOverlay getProductHistorySubstanceInformationOverlay() {
        return wrap(new ProductHistorySubstanceInformationOverlay(), IProductHistorySubstanceInformationOverlay.class);
    }
    public static IVaccineEventInformationOverlay getVaccineEventInformationOverlay() {
        return wrap(new VaccineEventInformationOverlay(), IVaccineEventInformationOverlay.class);
    }

    public static IImputabilityAssessmentOverlay getImputabilityAssessmentOverlay() {
        return wrap(new ImputabilityAssessmentOverlay(), IImputabilityAssessmentOverlay.class);
    }

    public static IAuditTrail getAuditTrailPage() {
        return wrap(new AuditTrail(), IAuditTrail.class);
    }
    public static INoticeOverlay getNoticeOverlay() {
        return wrap(new NoticeOverlay(), INoticeOverlay.class);
    }
    public static IInformationOverlay getInformationOverlay() {
        return wrap(new InformationOverlay(), IInformationOverlay.class);
    }
    public static IToasterOverlay getToasterOverlay() {
        return wrap(new ToasterOverlay(), IToasterOverlay.class);
    }
    public static IJustificationOverlay getJustificationOverlay() {
        return wrap(new JustificationOverlay(), IJustificationOverlay.class);
    }}
