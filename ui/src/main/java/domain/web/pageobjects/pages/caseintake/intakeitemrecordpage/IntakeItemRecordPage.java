package domain.web.pageobjects.pages.caseintake.intakeitemrecordpage;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import domain.web.pageobjects.components.caseintake.*;
import domain.web.pageobjects.components.caseintake.itemcomponents.*;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidOverlay;
import domain.web.pageobjects.overlays.caseintake.IRoutingCommentOverlay;
import domain.web.pageobjects.overlays.caseintake.literatureconfirmationoverlay.ILiteratureConfirmationOverlay;
import domain.web.pageobjects.overlays.caseintake.studyconfirmationoverlay.IStudyConfirmationOverlay;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import org.openqa.selenium.By;
import utils.TestContext;

import java.time.Duration;
import java.util.List;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$x;
import static utils.SeleniumUtils.verifyElementDisplayed;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class IntakeItemRecordPage extends AbstractPage implements IIntakeItemRecordPage {

    private final SelenideElement parent = $x("//div[contains(@class, 'navexWorkspaceManager')]//section//section[@aria-expanded='true']"),
            popup = parent.$("section[role=dialog]"),
            initialFollowUpSection = parent.$("span[id*='Version']"),
            studySection = parent.$("span[id*='Study']"),
            literatureSection = parent.$("span[id*='Literature']"),
            reporterSection = parent.$("span[id*='Reporter']"),
            patientSection = parent.$("span[id*='Patient']"),
            parentSection = parent.$("span[id*='Parent']"),
            productsSection = parent.$("span[id*='Product']"),
            eventsSection = parent.$("span[id*='Reaction']"),
            eventProductsAssessmentSection = parent.$("span[id*='Prod_Reaction']"),
            narrativeCommentsSection = parent.$("span[id*='Assessment']"),
            referencesSection = parent.$("span[id*='Reference']"),
            csrCaseOverviewSection = parent.$x(".//span[contains(text(),'Case Overview')]").closest("article"),
            csrSummarySection = parent.$x(".//span[@title='Summary']").closest("article"),
            csrAttachmentsSection = parent.$x(".//span[@title='Attachments']").closest("article"),
            csrErrorsWarningsSection = parent.$x(".//span[@title='Case Errors / Warnings']").closest("article"),
            csrNavigationSection = parent.$x(".//span[@title='CSR Navigation']").closest("article"),
            receiptDateTitle = parent.$x(".//label[contains(text(),'Receipt Date')]"),
            reporterTypeTitle = parent.$x(".//label[contains(text(),'Reporter Type')]"),
            reportSourceTitle = parent.$x(".//label[contains(text(),'Report Source')]"),
            countryTitle = parent.$x(".//label[contains(text(),'Country')]"),
            levelSeriousnessTitle = parent.$x(".//label[contains(text(),'Case level Seriousness Criteria')]"),
            causalityTitle = parent.$x(".//label[contains(text(),'Causality')]"),
            primaryEventTitle = parent.$x(".//label[contains(text(),'Primary Event')]"),
            primarySuspectProductTitle = parent.$x(".//label[contains(text(),'Primary Suspect Product')]"),
            productsTitle = parent.$x(".//label[contains(text(),'Products')]"),
            eventsTitle = parent.$x(".//label[contains(text(),'Events')]"),
            reportersTitle = parent.$x(".//label[contains(text(),'Reporters')]");

    private final By caseProductGridLocator = By.cssSelector("[id*='__CSR_Product__c'] div.slds-card");
    private final By caseStudyGridLocator = By.cssSelector("[id*='CSR_Study__c'] div.slds-card");
    private final By caseStudyGroupsGridLocator = By.cssSelector("[id*='CSR_Study_Arm__c'] div.slds-card");
    private final By priorVaccineRelatedAdverseEventComponent = By.cssSelector("[id*='CSR_Patient_Vaccine_Hist_Reaction__c'] div.slds-card");
    private final By patientProductHistoryComponent = By.cssSelector("[id*='CSR_Patient_Drug_Hist__c'] div.slds-card");
    private final By patientMedicalHistoryComponent = By.cssSelector("[id*='CSR_Patient_Med_Hist__c'] div.slds-card");
    private final By patientLabTestComponent = By.cssSelector("[id*='CSR_Patient_Lab_Test__c'] div.slds-card");
    private final By companyDiagnosisComponent = By.cssSelector("[id*='CSR_Company_Diagnosis__c'] div.slds-card");
    private final By parentMedicalHistoryComponent = By.cssSelector("[id*='CSR_Parent_Med_Hist__c'] div.slds-card");
    private final By causeOfDeathAutopsyComponent = By.cssSelector("[id*='CSR_Patient_Death_Cause__c'] div.slds-card");
    private final By parentProductHistoryComponent = By.cssSelector("[id*='CSR_Parent_Drug_Hist__c'] div.slds-card");
    private final By patientVaccineHistoryComponent = By.cssSelector("[id*='CSR_Patient_Vaccine_Hist__c'] div.slds-card");
    private final By productIndicationComponent = By.cssSelector("[id*='CSR_Prod_Indication__c'] div.slds-card");
    private final By casePatientGridLocator = By.cssSelector("[id*='Patient'] div.slds-card");
    private final By caseReporterGridLocator = By.cssSelector("[id*='CSR_Reporter'] div.slds-card");
    private final By caseInitialFollowUpGridLocator = By.cssSelector("[id*='Version'] div.slds-card");
    private final By caseEventGridLocator = By.cssSelector("[id*='CSR_Reaction'] div.slds-card");
    private final By caseReferenceGridLocator = By.cssSelector("[id*='CSR_Reference'] div.slds-card");
    private final By caseParentGridLocator = By.cssSelector("[id*='Parent'] div.slds-card");
    private final By caseEventProductAssessmentGridLocator = By.cssSelector("[id*='Prod_Reaction'] div.slds-card");
    private final By caseAttachmentGridLocator = By.cssSelector("[id*='CSR_Document'] div.slds-card");
    private final By caseErrorWarningGridLocator = By.xpath("(//*[contains(@id, 'ErrorsAndWarnings')])[last()]");
    private final By caseNarrativeCommentsLocator = By.cssSelector("[id*='Assessment'] div.slds-card");
    private final By caseEventHospitalizationsLocator = By.cssSelector("[id*='CSR_Reaction_Hospitalization__c'] div.slds-card");
    private final By activityPublisherComponent = By.xpath("//h2[text() = 'Activity Publisher']/..");
    private final By substanceInformationComponent = By.cssSelector("[id*='CSR_Prod_Substance__c'] div.slds-card");
    private final By dosageInformationComponent = By.cssSelector("[id*='CSR_Prod_Drug_Dosage__c'] div.slds-card");
    private final By literatureGridComponent = By.cssSelector("[id*='CSR_Literature__c'] div.slds-card");
    @Override
    public IRecordPageHeader<IntakeItemRecordPage> recordPageHeader() {
        return CaseIntakePageFactory.getWrappedRecordPageHeader(parent, this);
    }

    @Override
    public ISourceDocumentsComponent<IntakeItemRecordPage> getSourceDocumentsComponent() {
        return CaseIntakePageFactory.getWrappedSourceDocumentsComponent(parent, this);
    }

    @Override
    public ICaseOverviewComponent<IntakeItemRecordPage> getCaseOverviewComponent() {
        return CaseIntakePageFactory.getWrappedCaseOverviewComponent(parent, this);
    }

    @Override
    public IMarkAsInvalidOverlay getMarkAsInvalidOverlay() {
        return CaseIntakePageFactory.getWrappedMarkAsInvalidOverlay();
    }

    @Override
    public IDuplicateSearchComponent<IIntakeItemRecordPage> getDuplicateSearchComponent() {
        return CaseIntakePageFactory.getWrappedDuplicateSearchComponent(parent, this);
    }

    @Override
    public ICSCaseEventComponent getCaseEventComponent() {
        return CaseIntakePageFactory.getCaseEventComponent(parent, caseEventGridLocator);
    }

    @Override
    public ICSReferenceComponent getReferenceTestComponent() {
        return CaseIntakePageFactory.getReferenceComponent(parent, caseReferenceGridLocator);
    }

    @Override
    public IBoxPreviewerComponent getBoxPreviewerComponent() {
        return CaseIntakePageFactory.getBoxPreviewerComponent(parent);
    }


    @Override
    public ICSStudyComponent getStudyComponent() {
        return CaseIntakePageFactory.getStudyComponent(parent, caseStudyGridLocator);
    }

    @Override
    public ICSStudyGroupsComponent getStudyGroupsComponent() {
        return CaseIntakePageFactory.getStudyGroupsComponent(parent, caseStudyGroupsGridLocator);
    }

    @Override
    public ILiteratureConfirmationOverlay getLiteratureConfirmationOverlay() {
        return CaseIntakePageFactory.getWrappedLiteratureConfirmationOverlay();
    }

    @Override
    public IStudyConfirmationOverlay getStudyConfirmationOverlay() {
        return CaseIntakePageFactory.getWrappedStudyConfirmationOverlay();
    }

    @Override
    public IIntakeItemRecordPage verifyIntakePageDisplayed(boolean isDisplayed) {
        verifyElementDisplayed(parent, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyAccessToIntakePage(boolean isExist) {
        verifyElementDisplayed(initialFollowUpSection, isExist);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyCaseOverviewComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(csrCaseOverviewSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyStudyComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(studySection, isDisplayed);
        return this;
    }

    @Override
    public IIntakeItemRecordPage verifyLiteratureComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(literatureSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyInitialFollowUpComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(initialFollowUpSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyReporterComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(reporterSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyPatientComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(patientSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyParentComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(parentSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyProductsComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(productsSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyEventsComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(eventsSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyEventProductAssessmentsComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(eventProductsAssessmentSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyNarrativeCommentsComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(narrativeCommentsSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyReferencesComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(referencesSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifySummaryComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(csrSummarySection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifySummaryTitlesDisplayed() {
        csrNavigationSection.scrollIntoView(true);
        List.of(receiptDateTitle, reporterTypeTitle, reportSourceTitle,
                countryTitle, levelSeriousnessTitle, causalityTitle, primaryEventTitle,
                primarySuspectProductTitle, productsTitle, eventsTitle, reportersTitle)
                .forEach((title) -> verifyElementDisplayed(title, true));
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyAttachmentsComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(csrAttachmentsSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public IIntakeItemRecordPage verifyErrorsWarningsComponentDisplayed(boolean isDisplayed) {
        csrNavigationSection.scrollIntoView(true);
        verifyElementDisplayed(csrErrorsWarningsSection, isDisplayed);
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    @Override
    public ICSCaseReferenceComponent getCaseReferenceComponent() {
        return CaseIntakePageFactory.getCaseReferenceComponent(parent, caseProductGridLocator);
    }

    @Override
    public IActivityPublisherComponent getActivityPublisherComponent() {
        return CaseIntakePageFactory.getActivityPublisherComponent(parent, activityPublisherComponent);
    }

    @Override
    public ICSCaseCommentComponent getCaseCommentComponent() {
        return CaseIntakePageFactory.getCaseCommentComponent(parent, caseProductGridLocator);
    }

    @Override
    public ICSProductComponent getProductComponent() {
        return CaseIntakePageFactory.getProductComponent(parent, caseProductGridLocator);
    }

    @Override
    public ICSNarrativeAndCaseCommentsComponent getNarrativeCommentsComponent() {
        return CaseIntakePageFactory.getNarrativeAndCaseComponent(parent, caseNarrativeCommentsLocator);
    }

    @Override
    public IEventHospitalizationComponent getEventHospitalizationComponent() {
        return CaseIntakePageFactory.getEventHospitalizationComponent(parent, caseEventHospitalizationsLocator);
    }

    @Override
    public ICSLiteratureComponent getLiteratureComponent() {
        return CaseIntakePageFactory.getLiteratureComponent(parent, literatureGridComponent);
    }

    @Override
    public IPriorVaccineRelatedAdverseEventsComponent getPriorVaccineRelatedAdverseEventsComponent() {
        return CaseIntakePageFactory.getPriorVaccineRelatedAdverseEventsComponent(parent, priorVaccineRelatedAdverseEventComponent);
    }

    @Override
    public IPatientProductHistoryComponent getPatientProductHistoryComponent() {
        return CaseIntakePageFactory.getPatientProductHistoryComponent(parent, patientProductHistoryComponent);
    }

    @Override
    public IPatientProductMedicalComponent getPatientMedicalHistoryComponent() {
        return CaseIntakePageFactory.getPatientProductMedicalComponent(parent, patientMedicalHistoryComponent);
    }

    @Override
    public IPatientLabTestComponent getPatientLabTestComponent() {
        return CaseIntakePageFactory.getPatientLabTestComponent(parent, patientLabTestComponent);
    }

    @Override
    public ICompanyDiagnosisComponent getCompanyDiagnosisComponent() {
        return CaseIntakePageFactory.getCompanyDiagnosisComponent(parent, companyDiagnosisComponent);
    }

    @Override
    public IParentProductMedicalComponent getParentMedicalHistoryComponent() {
        return CaseIntakePageFactory.getParentProductMedicalComponent(parent, parentMedicalHistoryComponent);
    }

    @Override
    public ICauseOfDeathAutopsyComponent getCauseOfDeathAutopsyComponent() {
        return CaseIntakePageFactory.getCauseOfDeathAutopsyComponent(parent, causeOfDeathAutopsyComponent);
    }

    @Override
    public IParentProductHistoryComponent getParentProductHistoryComponent() {
        return CaseIntakePageFactory.getParentProductHistoryComponent(parent, parentProductHistoryComponent);
    }

    @Override
    public IPatientVaccineHistoryComponent getPatientVaccineHistoryComponent() {
        return CaseIntakePageFactory.getPatientVaccineHistoryComponent(parent, patientVaccineHistoryComponent);
    }

    @Override
    public IProductIndicationComponent getProductIndicationComponent() {
        return CaseIntakePageFactory.getProductIndicationComponent(parent, productIndicationComponent);
    }

    @Override
    public ICSReporterComponent getReporterComponent() {
        return CaseIntakePageFactory.getReporterComponent(parent, caseReporterGridLocator);
    }

    @Override
    public ICSPatientComponent getPatientComponent() {
        return CaseIntakePageFactory.getPatientComponent(parent, casePatientGridLocator);
    }

    @Override
    public ICSInitialFollowUpComponent getInitialFollowUpComponent() {
        return CaseIntakePageFactory.getInitialFollowUpComponent(parent, caseInitialFollowUpGridLocator);
    }

    @Override
    public ICSParentComponent getParentComponent() {
        return CaseIntakePageFactory.getParentComponent(parent, caseParentGridLocator);
    }

    @Override
    public IInboxItemRecordPage verifyPopupNotDisplayed() {
        popup.shouldNotBe(exist, Duration.ofSeconds(45));
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    @Override
    public ICSEventProductAssessmentComponent getEventProductAssessmentComponent() {
        return CaseIntakePageFactory.getEventProductAssessmentComponent(parent, caseEventProductAssessmentGridLocator);
    }

    @Override
    public ICSAttachmentComponent getAttachmentComponent() {
        return CaseIntakePageFactory.getAttachmentComponent(parent, caseAttachmentGridLocator);
    }

    @Override
    public ICSCaseErrorWarningComponent getCaseErrorWarningComponent() {
        return CaseIntakePageFactory.getCaseErrorWarningComponent(parent, caseErrorWarningGridLocator);
    }

    @Override
    public IRoutingCommentOverlay getRoutingCommentOverlay() {
        return CaseIntakePageFactory.getRoutingCommentOverlay();
    }

    @Override
    public IPotentialDuplicatesComponent<IntakeItemRecordPage> getPotentialDuplicatesComponent() {
        return CaseIntakePageFactory.getWrappedPotentialDuplicatesComponentComponent(parent, this);
    }
    @Override
    public ICaseCompareComponent<IIntakeItemRecordPage> getCaseCompareComponent() {
        return CaseIntakePageFactory.getWrappedCaseCompareComponent(parent, this);
    }
    @Override
    public ISubstanceInformationComponent getSubstanceInformationComponent() {
        return CaseIntakePageFactory.getSubstanceInformationComponent(parent, substanceInformationComponent);
    }
    @Override
    public IDosageInformationComponent getDosageInformationComponent() {
        return CaseIntakePageFactory.getDosageInformationComponent(parent, dosageInformationComponent);
    }
    @Override
    public IIntakeItemRecordPage rememberIntakeIdFromCurrentUrl() {
        TestContext.setIntakeId(WebDriverRunner.getWebDriver().getCurrentUrl().replaceAll(".*Intake__c/(.*)/.*", "$1"));
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

}