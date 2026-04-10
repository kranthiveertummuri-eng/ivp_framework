package domain.web.pageobjects.pages.IntakeItem;

import com.codeborne.selenide.*;
import data.SystemProperties;
import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.Button;
import data.models.caseintake.ProductComponentModel;
import data.picklists.Status;
import data.sobjectfields.CaseFields;
import data.sobjectfields.ProductFields;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.page_objects_unified.overlays.IArchiveJustificationOverlay;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.FullViewComponent;
import domain.web.pageobjects.components.GridComponent;
import domain.web.pageobjects.components.RelatedList;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.overlays.IntakeForm.ICaseEventSectionOverlay;
import domain.web.pageobjects.overlays.IntakeForm.ICreateNewCasePopup;
import domain.web.pageobjects.overlays.IntakeForm.IProductSectionOverlay;
import domain.web.pageobjects.overlays.IntakeForm.IStudySectionOverlay;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import domain.web.pageobjects.pages.caseprocessing.ICPProductFullView;
import lombok.extern.java.Log;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.LocalizationUtils;
import utils.TestContext;
import utils.TimeUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static data.constans.UIStrings.*;
import static domain.web.pageobjects.pages.CaseIntakePageFactory.getIntakeScreenPage;
import static utils.JavaScriptFunction.*;
import static utils.LocalizationUtils.translate;
import static utils.SeleniumUtils.INLINE_CENTER;
import static utils.TimeUtils.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;
import static utils.WaitUtils.waitForStencilToDisappear;

@Log
public class IntakeItemScreen implements IIntakeItemScreen {
    IProductSectionOverlay productSectionOverlay = CaseIntakePageFactory.getProductSectionOverlay();
    ICaseEventSectionOverlay eventSectionOverlay = CaseIntakePageFactory.getCaseEventSectionOverlay();

    int timeout = 120;
    SelenideElement splitScreenBar = $x("//button[@title='Split view mode']//span");
    SelenideElement pageParent = $("div.slds-brand-band.slds-brand-band_cover.slds-brand-band_medium.slds-template_default.forceBrandBand");
    SelenideElement sourceDocumentGrid = $("div.slds-scrollable.slds-grow." + SystemProperties.IN_PACKAGE + "DynamicTable");
    SelenideElement sourceDocumentsParent = pageParent.$("div[class=slds-card]");
    SelenideElement editPage = $x(".//div[contains(@class,'csrform " + SystemProperties.CORE_PACKAGE + "')]");
    SelenideElement editPageParent = $x("(//div[contains(@class,'csrform " + SystemProperties.CORE_PACKAGE + "')])[3]");
    SelenideElement intakeComment_Value = pageParent.$$("div").find(exactText("Comment")).parent().$x(".//lightning-formatted-rich-text");
    SelenideElement intakeStatus_Value = $x("//div[text()='" + LocalizationUtils.translate("Status") + "']/..//span");
    SelenideElement intakeOwner_Value = $x("//div[text()='Owner']").parent();
    SelenideElement isRedacted = $x(".//div[text()='Is Redacted']");
    SelenideElement isTranslationRequired = $x(".//div[text()='Is Translation Required']");
    SelenideElement overrideCaseSeriousnessCheckbox = editPage.$$("span").findBy(text("Override Case Seriousness")).parent().parent().$x(".//input");
    SelenideElement justificationForOverridingCaseSeriousness_Txt = editPage.$$("label").findBy(text("Justification for overriding Case Seriousness")).parent().$x(".//textarea");
    SelenideElement nonSeriousCheckbox = editPage.$$("span").findBy(text("Non-Serious")).parent().parent().$x(".//input");
    //    SelenideElement intakeCaseNumber_Value = pageParent.$x(".//div[text()='Case Number']").parent().$x(".//span");
    SelenideElement intakeCaseNumber_Value = pageParent.$x(".//div[text()='" + UiSheetLabelsFromSnowflake_A_C.CASE_NUMBER__CASE_OVERVIEW__NA.getLocalizedLabel() + "']").parent().$x(".//lightning-formatted-text");
    SelenideElement intakeCaseNumber = pageParent.$x(".//div[text()='" + UiSheetLabelsFromSnowflake_A_C.CASE_NUMBER__CASE_OVERVIEW__NA.getLocalizedLabel() + "']").parent().$x(".//lightning-formatted-text");
    SelenideElement archivedFlag = pageParent.$$("div").find(text("Archived")).parent().$x(".//img");
    SelenideElement intakeItemNumber = pageParent.$x(".//span[contains(@class, 'slds-page-header__title')]");
    SelenideElement caseNumber_Value = $x(".//div[contains(@class,'custom_default-field-text-label-style')][text()='Case Number']/following-sibling::div//lightning-formatted-text");
    SelenideElement editCaseOverview = $x("(//button[text()='Edit'])[1]");
    SelenideElement intakeFormParent = $x("(//div[contains(@class,'csrform " + SystemProperties.CORE_PACKAGE + "CSRForm')])[1]");
    SelenideElement createNewPatientButton = $x("//span[text()='Patient']/ancestor::header//button[@title='New']");
    SelenideElement createNewParentButton = intakeFormParent.$x(".//span[text()='Parent']/ancestor::header//button[@title='New']");
    SelenideElement createNewReporterButton = intakeFormParent.$x(".//span[text()='Reporters']/ancestor::header//button[@title='New']");
    SelenideElement createNewGridReporterButton = $x("//span[contains(@id,'CSR_Reporter')]//following::button[1][@title='New']");
    SelenideElement createNewProductButton = intakeFormParent.$x(".//span[text()='Products']/ancestor::header//button[@title='New']");
    SelenideElement createNewStudyButton = $x("//span[text()='Study']/ancestor::header//button[@title='New']");
    SelenideElement createNewEventButton = intakeFormParent.$x(".//span[text()='Events']/ancestor::header//button[@title='New']");
    SelenideElement createNewLiteratureButton = intakeFormParent.$x(".//span[text()='Literature']/ancestor::header//button[@title='New']");
    SelenideElement selectForPreviewing = pageParent.$x(".//table[contains(@class,'slds-table slds-table--header')]//tr[1]//th[1]//button");
    SelenideElement clickNewNarrativeGridButton = intakeFormParent.$x(".//span[text()='Narrative and Case Comments']/ancestor::header//button[@title='New']");

    //Study Section
    SelenideElement studySectionParent = $$("div.slds-card.slds-m-top_small").find(text("Study"));
    SelenideElement editStudyDetails_Btn = studySectionParent.$x(".//button[@name='edit']");
    SelenideElement noRecordFoundInStudy = studySectionParent.$x(".//div[text()='No Study found.']");

    //Parent Section
    SelenideElement parentSectionParent = $x("//span[text()='Parent']/ancestor::span");
    SelenideElement editParentDetails = parentSectionParent.$x(".//button[@name='edit']");
    SelenideElement editParent_Btn = parentSectionParent.$x(".//button[@name=\"view\"]");
    SelenideElement newParentRaceButton = $x("//span[contains(@id,'Parent_Race')]//button[@title='New']");
    SelenideElement newParentMedHistoryButton = $x("//span[contains(@id,'Parent_Med_Hist')]//button[@title='New']");
    SelenideElement newParentProdHistoryButton = $x("//span[contains(@id,'Parent_Drug_Hist')]//button[@title='New']");
    SelenideElement newParentNeonateSectionButton = $x("//span[contains(@id,'Parent_Neonate__c')]//button[@title='New']");

    //Event Section
    SelenideElement eventSectionParent = $x("//span[text()='Events']/ancestor::span");
    SelenideElement editEventDetails_Btn = eventSectionParent.$x(".//button[@name='edit']");
    SelenideElement addNewTreatmentProductsSection = $x("//span[contains(@id,\"CSR_Reaction_Treatment\")]//button[@title='New']");
    SelenideElement editEvent_Btn = eventSectionParent.$x(".//lightning-button//button");
    SelenideElement openEventDetails_Btn = eventSectionParent.$x(".//button[@name='view']");
    SelenideElement eventStartDate_Value = eventSectionParent.$x(".//lightning-primitive-cell-factory[@data-label='Start Date']//lightning-base-formatted-text");
    SelenideElement eventEncodingStatusColumn = eventSectionParent.$x(".//td[@class='encoding-success']");
    SelenideElement reorderEventButton = intakeFormParent.$$("header").find(text("Events")).$x(".//button[text()='Reorder']");
    SelenideElement reorderEventSaveButton = eventSectionParent.$x(".//button[text()='Save']");
    SelenideElement reorderEventCancelButton = eventSectionParent.$x(".//button[text()='Cancel']");
    SelenideElement viewAllEventButton = eventSectionParent.$x(".//button[text()='View All']");

    //Product Section
    SelenideElement productSectionParent = $x("//span[text()='Products']/ancestor::span");
    SelenideElement editProductDetails_Btn = productSectionParent.$x(".//button[@name='edit']");
    SelenideElement deleteProductDetails_Btn = productSectionParent.$x(".//button[@name='delete']");
    SelenideElement confirmDeleteProduct_Btn = $x(".//button[@name='ok']");
    SelenideElement productEncodingStatusColumn = productSectionParent.$x(".//td[@class='encoding-success']");
    SelenideElement editProduct_Btn = productSectionParent.$x(".//lightning-button//button");
    SelenideElement createNewProductIndicationButton = editPageParent.$$("header").find(text("Product Indication")).$x(".//button");
    SelenideElement createNewDosageInformationButton = editPageParent.$$("header").find(text("Dosage Information")).$x(".//button");
    SelenideElement createNewQAInvestigationButton = editPageParent.$$("header").find(text("QA Investigations")).$x(".//button");
    SelenideElement reorderProductButton = intakeFormParent.$$("header").find(text("Products")).$x(".//button[text()='Reorder']");
    SelenideElement reorderProductSaveButton = productSectionParent.$x(".//button[text()='Save']");
    SelenideElement reorderProductCancelButton = productSectionParent.$x(".//button[text()='Cancel']");
    SelenideElement viewAllProductButton = productSectionParent.$x(".//button[text()='View All']");
    SelenideElement dcdeCard = pageParent.$x(".//lightning-card[.//h2[contains(text(),'" + DUPLICATE_CASE_DETECTION + "')]]");
    SelenideElement scheduledCaseComparisonCard = pageParent.$x(".//lightning-card[.//h2[contains(text(),'" + SCHEDULED_CASE_COMPARISON + "')]]");
    SelenideElement viewAllDCDE = dcdeCard.$x(".//span[text()='View All']");
    SelenideElement reorderButtonOnProductViewAll = editPageParent.$x(".//button[text()='Reorder']");
    SelenideElement reorderSaveButtonOnProductViewAll = editPageParent.$x(".//button[text()='Save']");
    SelenideElement opensavedproduct = productSectionParent.$x(".//button[@name='Paracetamol']");
    SelenideElement therapyDates = editPageParent.$x("(.//span[text()='Therapy Dates'])[2]");
    SelenideElement importerProblemCodes = editPageParent.$x("(.//span[text()='Importer Problem Codes'])[2]");
    SelenideElement investigatorProblemcodes = editPageParent.$x("(.//span[text()='Investigator Problem Codes'])[2]");
    SelenideElement evaluationCodes = editPageParent.$x("(.//span[text()='Evaluation Codes'])[2]");
    SelenideElement remedialActions = editPageParent.$x("(.//span[text()='Remedial Actions'])[2]");
    SelenideElement newTherapyDates = editPageParent.$$("header").find(text("Therapy Dates")).$x(".//button[text()='New']");
    SelenideElement newImporterProblemCode = editPageParent.$$("header").find(text("Importer Problem Codes")).$x(".//button[text()='New']");
    SelenideElement newInvestigatorProblemCode = editPageParent.$$("header").find(text("Investigator Problem Codes")).$x(".//button[text()='New']");
    SelenideElement newEvaluationCode = editPageParent.$$("header").find(text("Evaluation Codes")).$x(".//button[text()='New']");
    SelenideElement newRemedialAction = editPageParent.$$("header").find(text("Remedial Actions")).$x(".//button[@title='New']");
    SelenideElement vaccineEventInformation = editPageParent.$x("(.//span[text()='Vaccine Event Information'])[2]");
    SelenideElement newVaccinationEventInfo = editPageParent.$$("header").find(text("Vaccine Event Information")).$x(".//button[text()='New']");
    SelenideElement productIndicatorInProductEdit = editPageParent.$$("span").find(text("Product Indicator")).parent().$x(".//lightning-formatted-text");
    SelenideElement productIdentifierInProductEdit = editPageParent.$$("span").find(text("Product Identifier")).parent().$x(".//lightning-formatted-text");
    SelenideElement productNameInProductEdit = editPageParent.$$("span").find(text("Product Name")).parent().$x(".//lightning-formatted-text");
    SelenideElement noRecordFoundInProduct = productSectionParent.$x(".//div[text()='No Products found.']");
    SelenideElement openDosageSectionButton = $x("//span[text()='Dosage Information']/ancestor::span[contains(@id,'Drug_Dosage__c')]//button[@name='view']");
    SelenideElement createNewBatchInformationButton = $x("//span[contains(@id,'Prod_Drug_Dosage_Lot')]//button[@title='New']");

    //Patient Section
    SelenideElement patientSectionParent = $x("//span[text()='Patient']/ancestor::h3/..");
    SelenideElement deletePatientDetails_Btn = patientSectionParent.$x(".//button[@name='delete']");
    SelenideElement editPatient_Btn = patientSectionParent.$x(".//lightning-button//button");
    SelenideElement createNewPatientRaceDetailsButton = editPageParent.$$("header").find(text("Patient's Race Details")).$x(".//button");
    SelenideElement createNewPatientMedicalHistoryButton = editPageParent.$$("header").find(text("Patient's Medical History")).$x(".//button");
    SelenideElement createNewPatientProductHistoryButton = editPageParent.$$("header").find(text("Patient's Product History")).$x(".//button");
    SelenideElement createNewPatientNeonateButton = editPageParent.$$("header").find(text("Neonates")).$x(".//button");
    SelenideElement createNewPatientLabTestButton = $x("//span[contains(text(),'Patient Lab Tests')]//ancestor::div[contains(@class,'slds-media__body')]//following-sibling::div/button");
    SelenideElement createNewPatientLabNotesButton = $x("//span[contains(text(),'Patient Lab Notes')]//ancestor::div[contains(@class,'slds-media__body')]//following-sibling::div/button");
    SelenideElement createNewPatientOtherRelevantExamButton = editPageParent.$$("header").find(text("Other Relevant Exams")).$x(".//button");
    SelenideElement createNewPatientPriorVaccineRelatedAdverseEventsButton = editPageParent.$$("header").find(text("Prior Vaccine Related Adverse Events")).$x(".//button");
    SelenideElement createNewPatientVaccinationHistoryButton = editPageParent.$$("header").find(text("Patient's Vaccine History ")).$x(".//button");
    SelenideElement dateOfBirth = $x(".//span[text()='Date of Birth']//following::lightning-formatted-text[1]");
    SelenideElement createNewPatientdeathcauseButton = editPageParent.$$("header").find(text("Cause of Death / Autopsy")).$x(".//button");

    //Reporter Section
    SelenideElement reporterSectionParent = $x("//span[text()='Reporters']/ancestor::h3/..");
    SelenideElement editReporterDetails_Btn = reporterSectionParent.$x(".//button[@name='edit']");
    SelenideElement editReporter_Btn = reporterSectionParent.$x(".//lightning-button//button");
    SelenideElement reorderReporterButton = intakeFormParent.$$("header").find(text("Reporters")).$x(".//button[text()='Reorder']");
    SelenideElement reorderReporterSaveButton = reporterSectionParent.$x(".//button[text()='Save']");
    SelenideElement reorderReporterCancelButton = reporterSectionParent.$x(".//button[text()='Cancel']");
    SelenideElement viewAllReporterButton = reporterSectionParent.$x(".//button[text()='View All']");
    SelenideElement reporterContactForCorrespondenceEditPage = editPageParent.$$("span").find(text("Contact for Correspondence")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterQualificationEditPage = editPageParent.$$("label").find(text("Qualification")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterTitleEditPage = editPageParent.$$("span").find(text("Title / Salutation")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterFirstNameEditPage = editPageParent.$$("span").find(text("First Name")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterMiddleNameEditPage = editPageParent.$$("span").find(text("Middle Name")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterLastNameEditPage = editPageParent.$$("span").find(text("Last Name")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterOrganizationEditPage = editPageParent.$$("span").find(text("Organization / Institution")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterDepartmentEditPage = editPageParent.$$("span").find(text("Department")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterStreetAddressEditPage = editPageParent.$$("span").find(text("Street Address")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterCityEditPage = editPageParent.$$("span").find(text("City")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterPostalCodeEditPage = editPageParent.$$("span").find(text("Postal Code")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterStateEditPage = editPageParent.$$("span").find(text("State or Province")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterCountyEditPage = editPageParent.$$("span").find(text("County")).parent().$x(".//lightning-formatted-text");
    SelenideElement reporterPhoneNumberEditPage = editPageParent.$$("span").find(text("Phone Number")).parent().$x(".//a");
    SelenideElement reporterFaxNumberEditPage = editPageParent.$$("span").find(text("Fax Number")).parent().$x(".//a");
    SelenideElement reporterEmailAddressEditPage = editPageParent.$$("span").find(text("Email Address")).parent().$x(".//a");
    SelenideElement deathDetailsButton = $x("(//button[contains(@name,'DeathDetails')])[2]");

    //Case Overview Section
    SelenideElement caseOverviewParent = $("article.slds-card.card-no-header.sldu-highlight-input.sldu-hide-timepicker");
    SelenideElement caseValidityLabel = caseOverviewParent.$$("span").find(text("Case Validity"));
    SelenideElement invalidJustificationLabel = caseOverviewParent.$$("label").find(text("Invalid Justification"));
    SelenideElement invalidCaseDescriptionLabel = caseOverviewParent.$$("span").find(text("Invalid Case Description"));
    SelenideElement caseTypeLabel = caseOverviewParent.$$("label").find(text("Case Type"));
    SelenideElement caseCategoryLabel = caseOverviewParent.$$("label").find(text("Case Category"));
    SelenideElement caseSeriousLabel = caseOverviewParent.$$("span").find(text("Case Serious?"));
    SelenideElement overrideCaseSeriousnessLabel = caseOverviewParent.$$("span").find(text("Override Case Seriousness"));
    SelenideElement nonSeriousLabel = caseOverviewParent.$$("span").find(text("Non-Serious"));
    SelenideElement medicallySignificantLabel = caseOverviewParent.$$("span").find(text("Medically Significant"));
    SelenideElement requiringInterventionLabel = caseOverviewParent.$$("span").find(text("Requiring Intervention"));
    SelenideElement causedProlongedHospitalizationLabel = caseOverviewParent.$$("span").find(text("Caused / Prolonged Hospitalization"));
    SelenideElement lifeThreateningLabel = caseOverviewParent.$$("span").find(text("Life Threatening"));
    SelenideElement resultsInDeathLabel = caseOverviewParent.$$("span").find(text("Results in Death"));
    SelenideElement disablingIncapacitatingLabel = caseOverviewParent.$$("span").find(text("Disabling / Incapacitating"));
    SelenideElement congenitalAnomalyBirthDefectLabel = caseOverviewParent.$$("span").find(text("Congenital Anomaly / Birth Defect"));
    SelenideElement medicallyConfirmedLabel = caseOverviewParent.$$("span").find(text("Medically confirmed"));
    SelenideElement countryOfIncidenceLabel = caseOverviewParent.$$("label").find(text("Country Of Incidence"));
    SelenideElement medicallySignificantCheckbox = editPage.$$("span").findBy(text("Medically Significant")).parent().parent().$x(".//input");

    //Initial / Follow-Up Section
    SelenideElement initialFollowUpSectionParent = $$("div.slds-card.slds-m-top_small").find(text("Initial / Follow Up"));
    SelenideElement editInitialFollowUpDetails_Btn = initialFollowUpSectionParent.$x(".//button[@name='edit']");

    //Narrative and Case Comments
    SelenideElement narrativeAndCaseComments = $$("div.slds-card.slds-m-top_small").find(text("Narrative and Case Comments"));
    SelenideElement editNarrativeAndCaseComments_Btn = narrativeAndCaseComments.$x(".//button[@name='edit']");
    SelenideElement click_CaseNarrative = $x("//td[@data-label='Reporter Comments']//preceding-sibling::td//button");
    SelenideElement deleteNarrativeAndCaseCommentsDetails_Btn = narrativeAndCaseComments.$x(".//button[@name='delete']");
    SelenideElement editNarrativeAndCaseComments = $x("//td[contains(@data-col-key-value,'" + SystemProperties.CORE_PACKAGE + "__Narrative_Text_EN__c-button-1')]//button[contains(@name,'view')]");
    SelenideElement newCaseAssessmentEditPage = editPageParent.$$("header").find(text("Reporter Comments (Local Language)")).$x(".//button[@title='New']");
    SelenideElement newCompanyDiagnosesEditPage = $x("//span[contains(text(),'Company Diagnosis')]/ancestor::header//div/button[@title='New']");
    SelenideElement closeTab = $x(".//ul[@class='tabBarItems slds-tabs--default__nav']//button[contains(@title,'Close')]");

    //Event-Product assessments
    SelenideElement eventProductAssessmentsParent = $x("//span[text()='Event-Product Assessments']/ancestor::h3/..");
    SelenideElement editProductAssessmentsParent_Btn = eventProductAssessmentsParent.$x(".//button[@name='edit']");
    SelenideElement noRecordFoundInProductAssessments = eventProductAssessmentsParent.$x(".//div[text()='No Event-Product assessments found.']");
    SelenideElement duplicateSearch_btn = $x("//button[text()='" + LocalizationUtils.translate("Duplicate Search") + "']");
    SelenideElement edit_btn = $x("(//button[text()='" + LocalizationUtils.translate("Edit") + "'])[1]");
    SelenideElement modalFormParent = $x("//div[contains(@class, 'slds-modal__content')]");
    SelenideElement saveButtonOnCaseOverview = $$("button").find(text("Save"));
    SelenideElement saveButton = modalFormParent.$x(".//button[normalize-space()='Save']");
    SelenideElement configSettingsDropDown = pageParent.$x(".//*[text()='" + LocalizationUtils.translate("Action") + "']/parent::*");
    SelenideElement CommentButton = pageParent.$x(".//a//span[text()='Comment']");
    SelenideElement NewTaskButton = pageParent.$x(".//a//span[text()='New Task']");
    SelenideElement onHoldButton = pageParent.$x(".//a//span[text()='On Hold']");
    SelenideElement releaseHoldButton = pageParent.$x(".//a//span[text()='Release Hold']");
    SelenideElement archiveButton = pageParent.$x(".//a//span[text()='Archive']");
    SelenideElement unarchiveButton = pageParent.$x(".//a//span[text()='Unarchive']");
    SelenideElement createNewCaseButton = $x("//a//span[text()='" + LocalizationUtils.translate("Create New Case") + "']");
    SelenideElement populateNF = $x("//a//span[text()='" + LocalizationUtils.translate("Populate Null Flavors") + "']");
    SelenideElement reprocessButton = $x("//a//span[text()='" + LocalizationUtils.translate("Reprocess") + "']");
    SelenideElement createNewCasePopupYes = $x("//button[text()='Yes']");
    SelenideElement createNewCasePopupProceed = $x("//button[text()='Proceed anyway']");
    SelenideElement markAsInvalid = pageParent.$x(".//a//span[text()='Mark as Invalid']");
    SelenideElement changeOwnerIconBtn = pageParent.$$x(".//button").findBy((attribute("title", "Edit")));
    SelenideElement changeOwnerName = pageParent.$x(".//div[text()='Owner']/following-sibling::div//a");
    SelenideElement inboxItemNumber = pageParent.$$("span").find(text("Intake Item")).parent().$x(".//span[contains(@class,'slds-page-header__title')]");
    SelenideElement uploadButton = pageParent.$$("button").find(text("Upload"));
    SelenideElement fileUploadErrorMessage = $x(".//span[text()='SD with such name has been already processed by the system. Please try uploading a document with a different name.']");
    SelenideElement reorderItem2 = pageParent.$x(".//span[text()='Select Item 2']");
    SelenideElement reorderItem3 = pageParent.$x(".//span[text()='Select Item 3']");
    SelenideElement reorderJumpToTop = pageParent.$x(".//*[local-name()='svg' and @data-key='jump_to_top']").parent().parent();
    SelenideElement reorderJumpToBottom = pageParent.$x(".//*[local-name()='svg' and @data-key='jump_to_bottom']").parent().parent();
    ElementsCollection optionAvailableSetting = pageParent.$$x(".//a[@role='menuitem']//span");
    SelenideElement reorderItem3OnViewAll = editPageParent.$x(".//span[text()='Select Item 3']");
    SelenideElement reorderJumpToTopOnViewAll = editPageParent.$x(".//*[local-name()='svg' and @data-key='jump_to_top']").parent().parent();
    SelenideElement reorderSuccessMessageOnViewAll = editPageParent.$x(".//span[contains(text(), 'Saved Successfully')]");
    SelenideElement unarchiveSuccessMessage = $x(".//span[contains(text(), 'is successfully unarchived')]");
    SelenideElement refreshThePageBtn = pageParent.$x(".//a[@class='refresh_page_button']");
    SelenideElement SuccessMessage = $x(".//span[text()='The record has been updated successfully']");

    // Task Section
    SelenideElement taskWidget = $x(".//div[@id='activityPanelContainer']");
    SelenideElement TaskSubject = taskWidget.$x(".//a[@class='subjectLink slds-truncate']");
    SelenideElement UpcomingOverviewTab = taskWidget.$x(".//button[text()=\"Upcoming & Overdue\"]");
    SelenideElement expandAll = taskWidget.$x(".//a[text()='Expand All']");
    SelenideElement OverdueFlag = taskWidget.$x(".//div[text()='Overdue Flag']");
    SelenideElement DueDateTime = taskWidget.$x(".//div[text()='Due Date Time']");
    SelenideElement TaskDescription = taskWidget.$x(".//div[text()='Description']");
    SelenideElement DescriptionText = taskWidget.$x(".//div[@class='slds-item--detail description bodyText tenLinesScroll']");
    SelenideElement CloseTask = $x("(//ul[contains(@class,'tabBarItems')]//child::button)[last()]");
    SelenideElement MonthYearOfTask = taskWidget.$x(".//span[@class='groupLabel slds-col_bump-right']");
    SelenideElement Refreshbutton = taskWidget.$x(".//a[@class='testonly-refreshTimeline slds-button']");
    SelenideElement recalculateWarningsButton = $x(".//button[text()='Recalculate']");

    //Summary Section
    SelenideElement summaryParent = $x(".//article[contains(@class, 'csr_summary')]");
    SelenideElement receiptDate_SummaryLabel = summaryParent.$x(".//label[text()='Receipt Date']");
    SelenideElement receiptDate_SummaryValue = summaryParent.$x(".//label[text()='Receipt Date']//following::lightning-formatted-date-time[1]");
    SelenideElement reporterType_SummaryLabel = summaryParent.$x(".//label[text()='Reporter Type']");
    SelenideElement reporterType_SummaryValue = summaryParent.$x(".//label[text()='Reporter Type']//following::div[1]");
    SelenideElement reportSource_SummaryLabel = summaryParent.$x(".//label[text()='Report Source']");
    SelenideElement reportSource_SummaryValue = summaryParent.$x(".//label[text()='Report Source']//following::div[1]");
    SelenideElement country_SummaryLabel = summaryParent.$x(".//label[text()='Country']");
    SelenideElement country_SummaryValue = summaryParent.$x(".//label[text()='Country']//following::div[1]");
    SelenideElement caseLevelSeriousnessCriteria_SummaryLabel = summaryParent.$x(".//label[text()='Case level Seriousness Criteria']");
    SelenideElement caseLevelSeriousnessCriteria_SummaryValue = summaryParent.$x(".//label[text()='Case level Seriousness Criteria']//following::div[1]");
    SelenideElement causality_SummaryLabel = summaryParent.$x(".//label[text()='Causality']");
    SelenideElement causality_SummaryValue = summaryParent.$x(".//label[text()='Causality']//following::div[1]");
    SelenideElement primaryEvent_SummaryLabel = summaryParent.$x(".//label[text()='Primary Event']");
    SelenideElement primaryEvent_SummaryValue = summaryParent.$x(".//label[text()='Primary Event']//following::div[1]");
    SelenideElement primarySuspectProduct_SummaryLabel = summaryParent.$x(".//label[text()='Primary Suspect Product']");
    SelenideElement primarySuspectProduct_SummaryValue = summaryParent.$x(".//label[text()='Primary Suspect Product']//following::div[1]");
    SelenideElement clickEditButtonProductSection1 = $x("(//span[contains(@id,'Product__c')]//button[@name='edit'])[1]");
    SelenideElement clickEditButtonProductSection2 = $x("(//span[contains(@id,'Product__c')]//button[@name='edit'])[2]");
    SelenideElement uploadAttachmentModal = $x("//h2[text()='Upload File']/ancestor::section[@role=\"dialog\"]");
    SelenideElement fileUploadInputField = $x("//c-file-upload-widget//input");
    SelenideElement submitAttachmentButton = $x("//button[text()='Submit']");
    SelenideElement fileUploadedSuccessMessage = $x("//span[text()='File is successfully uploaded!']");
    SelenideElement attachmentsSection = $x("//article[contains(@class,'CSR_Attachments')]");
    SelenideElement editAttachmentButton = attachmentsSection.$x(".//button[@name='edit']");
    SelenideElement editAttachmentPopup = $x("//h2[text()='Edit Attachment']/ancestor::div[contains(@class,'modal-container')]");
    SelenideElement attachmentTypeField = editAttachmentPopup.$x(".//label[text()='Type']").parent().$x(".//input");
    SelenideElement saveAttachmentButton = editAttachmentPopup.$x(".//button[text()='Save']");

    private SelenideElement taskDescription(String taskName) {
        return Selenide.$x(".//a[@class='subjectLink slds-truncate' and text()='"
                +taskName +"']/ancestor::div[@class='slds-media__body']//div[@class='slds-grid']//span");
    }

    //CSR Navigation Section
    SelenideElement CSRParent = $x(".//article[contains(@class, 'csr_navigation')]");
    SelenideElement selectOnHoldDropdown = $x("//select[contains(@id,'select-')]");
    public static ThreadLocal<String> caseNumber = new ThreadLocal<>();
    public static ThreadLocal<String> caseId = new ThreadLocal<>();

    private final FullViewComponent fullViewComponent = new FullViewComponent(CaseFields.CASE_SOBJECT_NAME);
    private final GridComponent gridComponent = new GridComponent(CaseFields.CASE_SOBJECT_NAME);
    private final GridComponent productGridComponent = new GridComponent(ProductFields.PRODUCT_SOBJECT_NAME);

    // Alias

    @Override
    public IIntakeItemScreen manualEncodeAndSaveFirstProductFromSearchResults(String productNameAsReported) {
        return addNewProductSection()
                .setProductNameAsReported(productNameAsReported)
                .launchCPDBrowser()
                .executeBrowserSearch()
                .selectFirstProductWithName(productNameAsReported)
                .clickSelectBtn()
                .clickConfirmSelectionBtn()
                .saveProductDetails();
    }

    @Override
    public IIntakeItemScreen manualEncodeAndSaveFirstProductFromSearchResults(ProductComponentModel productModel) {
        addNewProductSection()
                .setProductNameAsReported(productModel.getProductNameAsReported())
                .launchCPDBrowser()
                .executeBrowserSearch()
                .selectFirstProductWithName(productModel.getProductNameAsReported())
                .clickSelectBtn()
                .clickConfirmSelectionBtn();

        if (productModel.getFormulation() != null) {
            productSectionOverlay.selectFormulationWithClear(productModel.getFormulation());
        }
        if (productModel.getConcentration() != null) {
            productSectionOverlay.setConcentration(productModel.getConcentration());
        }
        if (productModel.getConcentrationUnit() != null) {
            productSectionOverlay.selectConcentrationUnit(productModel.getConcentrationUnit());
        }
        if (null != productModel.getCompoundedProduct() && productModel.getCompoundedProduct()) {
            productSectionOverlay.selectCompoundedProduct();
        }
        if (null != productModel.getGenericProduct() && productModel.getGenericProduct()) {
            productSectionOverlay.checkGenericProduct();
        }
        if (productModel.getDeviceReportType() != null) {
            productSectionOverlay.selectDeviceReportType(productModel.getDeviceReportType());
        }
        if (productModel.getClassificationOfIncident() != null) {
            productSectionOverlay.selectClassificationOfIncident(productModel.getClassificationOfIncident());
        }
        if (productModel.isWasTheDeviceLabeledSterile()) {
            productSectionOverlay.selectWasTheDeviceLabeledSterile();
        }
        if (productModel.getAvailabilityOfDeviceForEvaluation() != null) {
            productSectionOverlay.selectAvailabilityForEvaluation(productModel.getAvailabilityOfDeviceForEvaluation());
        }
        if (productModel.getNonEvalutationJustification() != null) {
            productSectionOverlay.setNonEvaluationJustification(productModel.getNonEvalutationJustification());
        }
        if (productModel.getProcode() != null) {
            productSectionOverlay.setProcode(productModel.getProcode());
        }
        if (null != productModel.getContactName()) {
            productSectionOverlay.setContactName(productModel.getContactName());
        }
        if (null != productModel.getInfusionDrug() && productModel.getInfusionDrug()) {
            productSectionOverlay.setInfusionDrug(productModel.getInfusionDrug());
        }
        productSectionOverlay.saveProductDetails();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen editProductClearFieldAndSave(String productNameAsReported, String fieldToClear) {
        openRecordUnderSectionByRecordNameAndSectionName("Products", productNameAsReported, "Product Information")
                .clickOnEditButton()
                .clearProductFieldValue(fieldToClear)
                .clickOnSaveButtonAfterEditing();
        CaseIntakePageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
        IntakeRecordBaseFeature intakeRecordBaseFeature = new IntakeRecordBaseFeature();
        intakeRecordBaseFeature.waitUntilTabWithNameClosed(productNameAsReported);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen editProductAndSave(ProductComponentModel productModel) {
        gridComponent.clickOnEditButtonInRowThatContainsText(RelatedList.PRODUCTS.getText(), productModel.getProductNameAsReported());
        if (productModel.getFormulation() != null) {
            productSectionOverlay.selectFormulationWithClear(productModel.getFormulation());
        }
        if (productModel.getConcentration() != null) {
            productSectionOverlay.setConcentration(productModel.getConcentration());
        }
        if (productModel.getConcentrationUnit() != null) {
            productSectionOverlay.selectConcentrationUnit(productModel.getConcentrationUnit());
        }
        if (null != productModel.getCompoundedProduct() && productModel.getCompoundedProduct()) {
            productSectionOverlay.selectCompoundedProduct();
        }
        if (null != productModel.getOtcProduct() && productModel.getOtcProduct()) {
            productSectionOverlay.selectOTCProduct();
        }
        productSectionOverlay.saveProductDetails();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen encodeStudyAndSave(String studyProtocolId, String studyArmName, String studyProductName) {
        addNewStudySection()
                .fillProtocolID(studyProtocolId)
                .launchStudyBrowser()
                .selectStudyByStudyArmName(studyArmName)
                .clickSelectBtn()
                .selectStudyProductName(studyProductName)
                .clickOnAddButtonStudyProduct()
                .clickOnSaveButton();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen addEventAndSave(String eventNameAsReported) {
        addNewEventSection()
                .fillEventAsReported(eventNameAsReported)
                .clickOnSaveButton();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen encodeEventAndSave(String eventNameAsReported) {
        addNewEventSection()
                .fillEventAsReported(eventNameAsReported)
                .pressEnter()
                .verifyEventEncoding()
                .clickOnSaveButton();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    // Methods
    @Override
    public IChangeOwnerOverlay getChangeOwnerOverlay() {
        changeOwnerIconBtn.shouldBe(visible, Duration.ofSeconds(30)).should(enabled).execute(jsClick());
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    @Override
    public IIntakeItemScreen verifyIntakeComment(String comment) {
        intakeComment_Value.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(comment));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyIntakeStatus(String status) {
        intakeStatus_Value.shouldBe(visible, Duration.ofSeconds(200));
        JavaScriptFunction.scrollIntoView(intakeStatus_Value);
        intakeStatus_Value.shouldHave(text(LocalizationUtils.translate(status)), Duration.ofSeconds(200));
        return getIntakeScreenPage();
    }


    @Override
    public IIntakeItemScreen verifyIntakeOwner(String owner) {
        intakeOwner_Value.shouldBe(visible, Duration.ofSeconds(200));
        JavaScriptFunction.scrollIntoView(intakeOwner_Value);
        intakeOwner_Value.shouldHave(partialText(owner), Duration.ofSeconds(200));
        Selenide.refresh();
        waitForPageLoadNew();
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyIntakeStatusEqualsTo(String status) {
        SelenideElement intakeStatus_Value = $x("//div[text()='Status']/..//span[text()='" + status + "']");
        intakeStatus_Value.shouldBe(visible, Duration.ofSeconds(50));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCaseNumberDisplay() {
        JavaScriptFunction.scrollIntoView(intakeCaseNumber_Value);
        intakeCaseNumber_Value.shouldBe(visible, Duration.ofSeconds(timeout));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCaseNumberNotDisplay() {
        JavaScriptFunction.scrollIntoView(intakeCaseNumber_Value);
        intakeCaseNumber_Value.shouldBe(empty, Duration.ofSeconds(timeout));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyUploadButtonIsEnabled() {
        uploadButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyUploadButtonIsDisabled() {
        uploadButton.shouldBe(visible, Duration.ofSeconds(20)).shouldNotBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyUploadButtonNotDisplayed() {
        uploadButton.shouldNot(visible);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyPreviewIsEnabled(int row) {
        sourceDocumentGrid.shouldBe(visible, Duration.ofSeconds(50));
        sourceDocumentsParent.$x(".//table[contains(@class,'slds-table slds-table--header')]//tr[" + row + "]//th[1]//button").shouldBe(visible, Duration.ofSeconds(50)).shouldBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyIsRedactedIsEnabled(int row) {
        sourceDocumentGrid.shouldBe(visible, Duration.ofSeconds(50));
        sourceDocumentsParent.$x(".//tr[" + row + "]//th[5]//input").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyIsRedactedIsDisabled(int row) {
        sourceDocumentGrid.shouldBe(visible, Duration.ofSeconds(50));
        sourceDocumentsParent.$x(".//tr[" + row + "]//th[5]//input").shouldNotBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyIsRedactedNotDisplayed(int row) {
        isRedacted.shouldNot(visible);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyIsTranslationRequiredIsEnabled(int row) {
        sourceDocumentGrid.shouldBe(visible, Duration.ofSeconds(50));
        sourceDocumentsParent.$x(".//tr[" + row + "]//th[6]//input").shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyIsTranslationRequiredIsDisabled(int row) {
        sourceDocumentGrid.shouldBe(visible, Duration.ofSeconds(50));
        sourceDocumentsParent.$x(".//tr[" + row + "]//th[6]//input").shouldNotBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyIsTranslationRequiredNotDisplayed(int row) {
        isTranslationRequired.shouldNot(visible);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyMarkAsInvalidButtonIsEnabled() {
        markAsInvalid.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyMarkAsInvalidButtonNotDisplayed() {
        markAsInvalid.shouldNot(visible);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyOnHoldButtonIsEnabled() {
        onHoldButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyOnHoldButtonNotDisplayed() {
        onHoldButton.shouldNot(visible);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReleaseHoldButtonIsEnabled() {
        releaseHoldButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyDuplicateSearchButtonIsEnabled() {
        duplicateSearch_btn.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyDuplicateSearchButtonIsDisabled() {
        duplicateSearch_btn.shouldBe(visible, Duration.ofSeconds(20)).shouldNotBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyProductNameAsReported(int row, String ProductName) {
        String textOfProductSection = productSectionParent.$x(".//tbody//tr[" + row + "]").getText();
        Assert.assertTrue(textOfProductSection.contains(ProductName));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyEventAsReported(int row, String EventName) {
        String textOfEventSection = eventSectionParent.$x(".//tbody//tr[" + row + "]").getText();
        Assert.assertTrue(textOfEventSection.contains(EventName));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyPrimaryReporter(int row) {
        reporterSectionParent.$x(".//tbody//tr[" + row + "]//lightning-primitive-icon").should(visible);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterName(int row, String ReporterName) {
        editReporter_Btn.shouldBe(visible, Duration.ofSeconds(20));
        JavaScriptFunction.scrollIntoView(editReporter_Btn);
        String textOfReporterSection = reporterSectionParent.$x(".//table//tbody//tr[" + row + "]").getText();
        Assert.assertTrue(textOfReporterSection.contains(ReporterName));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterQualification(int row, String ReporterName) {
        String textOfReporterSection = reporterSectionParent.$x(".//tbody//tr[" + row + "]").getText();
        Assert.assertTrue(textOfReporterSection.contains(ReporterName));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterCountry(int row, String ReporterCountry) {
        String textOfReporterSection = reporterSectionParent.$x(".//tbody//tr[" + row + "]").getText();
        Assert.assertTrue(textOfReporterSection.contains(ReporterCountry));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyEventReorderNotDisplayed() {
        reorderEventButton.shouldNot(visible);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyProductReorderNotDisplayed() {
        reorderProductButton.shouldNot(visible);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterReorderNotDisplayed() {
        reorderReporterButton.shouldNot(visible);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyEventReorderShouldDisplay() {
        reorderEventButton.shouldBe(visible, Duration.ofSeconds(20)).should(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyProductReorderShouldDisplay() {
        reorderProductButton.shouldBe(visible, Duration.ofSeconds(20)).should(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterReorderShouldDisplay() {
        reorderReporterButton.shouldBe(visible, Duration.ofSeconds(20)).should(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyEventViewAllIsEnabled() {
        viewAllEventButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyProductViewAllIsEnabled() {
        viewAllProductButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterViewAllIsEnabled() {
        viewAllReporterButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return getIntakeScreenPage();
    }


    @Override
    public IIntakeItemScreen verifyEventStartDate(String value) {
        eventStartDate_Value.shouldBe(visible, Duration.ofSeconds(timeout));
        eventStartDate_Value.shouldHave(text(value));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyDateOfBirth(String value) {
        dateOfBirth.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(attribute("value", value));
        return getIntakeScreenPage();
    }


    @Override
    public ICaseEventSectionOverlay addNewEventSection() {
        createNewEventButton.shouldBe(visible, Duration.ofSeconds(120));
        JavaScriptFunction.scrollIntoView(createNewEventButton);
        createNewEventButton.execute(jsClick());
        saveButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseEventSectionOverlay addNewEventSectionUPD() {
        gridComponent.clickNewButtonOnGrid(RelatedList.EVENTS.getText());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public ICaseDetails caseDetailPage() {
        return UnifiedPageFactory.getCaseDetailsPage();
    }


    @Override
    public ICaseEventSectionOverlay editEventSection() {
        Selenide.sleep(40000);
        Selenide.sleep(40000);
        Selenide.sleep(40000);
        for (int i = 0; i <= 20; i++) {
            if (editEventDetails_Btn.isEnabled()) {
                waitForPageLoadNew();
                break;
            } else {
                Selenide.sleep(20000);
                Selenide.refresh();
                waitForPageLoadNew();
                Selenide.sleep(10000);
            }
        }
        editEventDetails_Btn.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        editEventDetails_Btn.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public IStudySectionOverlay addNewStudySection() {
        createNewStudyButton.shouldBe(visible, Duration.ofSeconds(90));
        createNewStudyButton.scrollIntoView(true).execute(jsClick());
        saveButton.shouldBe(visible, Duration.ofSeconds(30));
        return CaseIntakePageFactory.getStudySectionOverlay();
    }

    @Override
    public IProductSectionOverlay addNewProductSection() {
        createNewProductButton.shouldBe(visible, Duration.ofSeconds(120));
        JavaScriptFunction.scrollIntoView(createNewProductButton);
        createNewProductButton.execute(jsClick());
        saveButton.shouldBe(exist, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        return CaseIntakePageFactory.getProductSectionOverlay();
    }

    @Override
    public IIntakeItemScreen deleteProuctDetails() {
        productSectionParent.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        deleteProductDetails_Btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        JavaScriptFunction.scrollIntoView(deleteProductDetails_Btn);
        deleteProductDetails_Btn.execute(jsClick());
        confirmDeleteProduct_Btn.click();
        Selenide.sleep(10000);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnReporterGrid() {
        SelenideElement reporter_Grid = $x("//div[contains(@id,'CSR_Reporter')]//child::button//child::span//child::lightning-icon");
        reporter_Grid.shouldBe(visible, Duration.ofSeconds(20));
        reporter_Grid.execute(jsClick());
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnNarrativeGrid() {
        SelenideElement reporter_Grid = $x("//div[contains(@id,'CSR_Assessment')]//child::button//child::span//child::lightning-icon");
        reporter_Grid.shouldBe(visible, Duration.ofSeconds(30));
        reporter_Grid.execute(jsClick());
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen deleteNarrativeAndCaseComments() {
        narrativeAndCaseComments.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        deleteNarrativeAndCaseCommentsDetails_Btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        JavaScriptFunction.scrollIntoView(deleteNarrativeAndCaseCommentsDetails_Btn);
        deleteNarrativeAndCaseCommentsDetails_Btn.execute(jsClick());
        confirmDeleteProduct_Btn.click();
        Selenide.sleep(10000);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen expandOrCollapseAllSections() {
        actions().keyDown(Keys.CONTROL).sendKeys("e").keyUp(Keys.CONTROL).build().perform();
        Selenide.sleep(5000);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public ICPProductFullView openRecordForEPASection(int row) {
        SelenideElement record = $x("//span//div[@id='" + SystemProperties.CORE_PACKAGE + "__CSR_Prod_Reaction__c']//tbody/tr[" + row + "]/th//button[contains(@name,'edit')]");
        record.shouldBe(visible, Duration.ofSeconds(20));
        record.execute(jsClick());
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public IIntakeItemScreen editProductNameReported(int row) {
        waitForSpinnerToDisappear();
        SelenideElement record = $x("//div[@id='" + SystemProperties.CORE_PACKAGE + "__CSR_Product__c']//table//tbody/tr[" + row + "]/td[2]//button");
        record.shouldBe(visible, Duration.ofSeconds(30)).scrollIntoView(true);
        record.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnHoldDropdown() {
        selectOnHoldDropdown.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyOptionsInOnHoldDropdown(String justificationEditedText) {
        ElementsCollection dropdownElements = $$x("//select[contains(@id,'select-')]//option");
        System.out.println("Size of the collection is-->" + " " + dropdownElements.size());
        for (SelenideElement element : dropdownElements) {
            if (element.getText().equalsIgnoreCase(justificationEditedText)) {
                System.out.println("Justification edited text from Hold Justification - Config is-->" + " " + element.getText());
                org.testng.Assert.assertEquals(justificationEditedText, element.getText());
                break;
            }
        }
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnProductLink() {
        editProduct_Btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        JavaScriptFunction.scrollIntoView(editProduct_Btn);
        editProduct_Btn.execute(jsClick());
        $x("//p[contains(@id,'CSR_Product')]").shouldBe(visible, Duration.ofSeconds(30));
        Selenide.sleep(5000);
        actions().keyDown(Keys.CONTROL).sendKeys("e").keyUp(Keys.CONTROL).build().perform();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnEditButtonForProductFromSection(String sectionName, String recordName) {
        $x("//span[text()='" + sectionName + "']/ancestor::span[contains(@id,'CSR')]//button[text()='" + recordName + "']/ancestor::tr//button[@name=\"edit\"]")
                .scrollIntoView(true)
                .shouldBe(visible, Duration.ofSeconds(30))
                .shouldBe(enabled, Duration.ofSeconds(30)).click();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen editProductRow(int row) {
        SelenideElement editProductRow_Btn = productSectionParent.$x("(.//lightning-button//button)[" + row + "]");
        editProductRow_Btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        JavaScriptFunction.scrollIntoView(editProductRow_Btn);
        editProductRow_Btn.execute(jsClick());
        JavaScriptFunction.waitForPageLoadNew();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen openPatientRecord() {
        Selenide.sleep(20000);
        if (!editPatient_Btn.isDisplayed()) {
            actions().keyDown(Keys.CONTROL).sendKeys("e").keyUp(Keys.CONTROL).build().perform();
        }
        editPatient_Btn.shouldBe(visible, Duration.ofSeconds(80)).shouldBe(enabled, Duration.ofSeconds(80));
        JavaScriptFunction.scrollIntoView(editPatient_Btn);
        editPatient_Btn.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnPatientLink() {
        editPatient_Btn.scrollIntoView(true);
        editPatient_Btn.shouldBe(visible, Duration.ofSeconds(40)).shouldBe(enabled, Duration.ofSeconds(40));
        editPatient_Btn.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen editParent() {
        Selenide.sleep(10000);
        editParent_Btn.shouldBe(visible, Duration.ofSeconds(70)).shouldBe(enabled, Duration.ofSeconds(70));
        JavaScriptFunction.scrollIntoView(editParent_Btn);
        editParent_Btn.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen editEvent() {
        editEvent_Btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        JavaScriptFunction.scrollIntoView(editEvent_Btn);
        editEvent_Btn.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }


    @Override
    public IIntakeItemScreen deletePatientDetails() {
        patientSectionParent.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        deletePatientDetails_Btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        JavaScriptFunction.scrollIntoView(deletePatientDetails_Btn);
        deletePatientDetails_Btn.execute(jsClick());
        confirmDeleteProduct_Btn.click();
        Selenide.sleep(10000);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen editReporter() {
//        editReporter_Btn.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(editReporter_Btn);
        editReporter_Btn.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen editNarrativeAndCaseComments() {
        editNarrativeAndCaseComments.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10));
        JavaScriptFunction.scrollIntoView(editNarrativeAndCaseComments);
        editNarrativeAndCaseComments.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen waitForProductEncodingToBeDone() {
        JavaScriptFunction.scrollIntoView(productSectionParent);
        productEncodingStatusColumn.shouldBe(visible, Duration.ofSeconds(50));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen waitForEventEncodingToBeDone() {
        eventEncodingStatusColumn.shouldBe(visible, Duration.ofSeconds(50));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IDuplicateSearchPage clickOnDuplicateSearchButton() {
        waitForPageLoadNew();
        // Sleep to make sure data is saved, and no updates appears on Duplicate Search Screen
        Selenide.sleep(30000);
        //Selenide.sleep(10000);
        duplicateSearch_btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        duplicateSearch_btn.scrollIntoView(true).execute(jsClick());
        waitForStencilToDisappear();
        $x("//article[contains(@class,'" + SystemProperties.IN_PACKAGE + "DuplicateSearchScreen')]").shouldBe(visible, Duration.ofSeconds(100));
        SelenideElement popUp = $x("//h2[contains(text(),'There is an update to the record. System will close the Screen.')]");
        if (popUp.is(visible)) {
            SelenideElement okButton = $x("//button[contains(text(),'OK')]");
            okButton.execute(jsClick());
            duplicateSearch_btn.shouldBe(visible, Duration.ofSeconds(30));
            duplicateSearch_btn.scrollIntoView(true).execute(jsClick());
        }
        return CaseIntakePageFactory.getDuplicateSearchOverlay();
    }

    @Override
    public IIntakeItemScreen clickOnEditButton() {
        edit_btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        edit_btn.execute(jsClick());
        waitForSpinnerToDisappear();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickCreateNewCaseButton() {
        createNewCaseButton.execute(jsClick());
        return getIntakeScreenPage();

    }

    @Override
    public IIntakeItemScreen clickReprocessButton() {
        reprocessButton.execute(jsClick());
        return getIntakeScreenPage();

    }

    @Override
    public IIntakeItemScreen clickCreateCasePopup() {
        createNewCasePopupYes.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible).execute(jsClick());
        createNewCasePopupProceed.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible).execute(jsClick()).execute(jsClick());
        waitForSpinnerToDisappear();
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickSettingsDropDown() {
        waitForPageLoadNew();
        configSettingsDropDown.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(configSettingsDropDown);
        Selenide.sleep(5000);
        configSettingsDropDown.execute(jsClick());
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen closeTab() {
        closeTab.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }


    @Override
    public IIntakeItemScreen verifySettingsDropDownNotDisplayed() {
        configSettingsDropDown.shouldNot(visible);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifySettingsDropDownShouldDisplay() {
        configSettingsDropDown.shouldBe(visible, Duration.ofSeconds(20));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnReleaseHoldButton() {
        releaseHoldButton.shouldBe(visible, Duration.ofSeconds(10)).shouldBe(enabled, Duration.ofSeconds(10)).execute(jsClick());
        waitForSpinnerToDisappear();
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen selectCountryWhereDrugWasObtained(String Country) {
        return null;
    }

    @Override
    public IIntakeItemScreen selectDrugAuthorizationCountry(String Country) {
        return null;
    }

    @Override
    public IProductSectionOverlay setConcentration(String concentration) {
        return null;
    }

    @Override
    public IProductSectionOverlay selectConcentrationUnit(String concentrationUnit) {
        return null;
    }

    @Override
    public IProductSectionOverlay selectFormulation(String formulation) {
        return null;
    }

    public void selectItem(SelenideElement parent, String comboBoxLabelXpath, String item) {
        SelenideElement comboboxInput = parent.$x(comboBoxLabelXpath).parent().parent().parent().parent().$x(".//input");
        comboboxInput.setValue(item);
        Selenide.sleep(300);
        actions().sendKeys(Keys.ARROW_DOWN).pause(500).sendKeys(Keys.ENTER).build().perform();
    }

    @Override
    public String getIntakeItemNumber() {
        intakeItemNumber.shouldBe(visible, Duration.ofSeconds(50));
        return intakeItemNumber.getText();
    }

    @Override
    public String getLocalReceiptDate() {
        SelenideElement localReceiptDate = $x("//td[@data-label='Local Receipt Date']//lightning-base-formatted-text");
        localReceiptDate.shouldBe(visible, Duration.ofSeconds(50));
        return localReceiptDate.getText();
    }

    @Override
    public String getManufacturingReceiptDate() {
        SelenideElement manufacturingReceiptDate = $x("//td[@data-label='Manufacturer Receipt Date']//lightning-base-formatted-text");
        manufacturingReceiptDate.shouldBe(visible, Duration.ofSeconds(50));
        return manufacturingReceiptDate.getText();
    }

    @Override
    public String getCase() {
        String caseNumber = "";
        if (SystemProperties.PTE_CODE.equalsIgnoreCase("DITB0002") || SystemProperties.PTE_CODE.equalsIgnoreCase("SITF0001") || SystemProperties.PTE_CODE.equalsIgnoreCase("SITF0003")) {
            intakeCaseNumber.shouldBe(visible, TimeUtils.TIMEOUT_XXXL);
            caseNumber = intakeCaseNumber.getText();
            System.out.println("Case number is: '" + intakeCaseNumber.getText() + "'.");
        } else {
            intakeCaseNumber_Value.shouldBe(visible, TimeUtils.TIMEOUT_XXXL);
            caseNumber = intakeCaseNumber_Value.getText();
            System.out.println("Case number is: '" + intakeCaseNumber_Value.getText() + "'.");
        }
        return caseNumber;
    }

    @Override
    public String getCaseIntakeDivpcinNumber() {
        String url = WebDriverRunner.currentFrameUrl();
        String subUrl = url.substring(url.lastIndexOf(SystemProperties.IN_PACKAGE + "__Intake__c/") + 19, url.lastIndexOf("/"));
        return subUrl;
    }

    @Override
    public String getIntakeStatus() {
        String intakeStatus = intakeStatus_Value.shouldBe(appear, Duration.ofSeconds(100)).getText();
        return intakeStatus;
    }

    @Override
    public IIntakeItemScreen waitUntilInboxItemNumberIsDisplayed() {
        inboxItemNumber.shouldBe(visible, Duration.ofSeconds(30));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCreateNewCaseButtonIsEnabled() {
        createNewCaseButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCreateNewCaseButtonNotDisplayed() {
        createNewCaseButton.shouldNot(visible);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemPage verifyFieldISPresentInScreen(String field) {
        pageParent.$$("div").find(text(field)).isDisplayed();
        return CaseIntakePageFactory.getIntakeItemPage();
    }

    @Override
    public IIntakeItemScreen verifySettingOptionAvailableForIntakeSettings(List<String> expectedList) {

        configSettingsDropDown.shouldBe(visible, Duration.ofSeconds(50)).execute(jsClick());

        List<String> actualColumnValue = new ArrayList<>();

        for (SelenideElement columnElement : optionAvailableSetting) {
            actualColumnValue.add(columnElement.getText());
        }

        Collections.sort(expectedList);
        System.out.println("ajhahgahja  " + expectedList);
        Collections.sort(actualColumnValue);
        System.out.println("ajhahgahja  " + actualColumnValue);
        Assert.assertEquals(expectedList, actualColumnValue);

        return CaseIntakePageFactory.getIntakeScreenPage();

    }

    @Override
    public IIntakeItemScreen verifyIntakeColumnSourceDocumentSection(List<String> expectedSourceGroupColumn) {

        for (String columnValue : expectedSourceGroupColumn) {
            pageParent.$$(".div").find(text(columnValue)).isDisplayed();
        }
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyUploadButtonSourceGroupSection() {
        uploadButton.isDisplayed();
        return CaseIntakePageFactory.getIntakeScreenPage();

    }

    @Override
    public IRecordPageHeader<IIntakeItemScreen> recordPageHeader() {
        return CaseIntakePageFactory.getWrappedRecordPageHeader(pageParent, this);
    }

    @Override
    public IIntakeItemScreen clickOnProductReorderButton() {
        reorderProductButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        JavaScriptFunction.scrollIntoView(reorderProductButton);
        reorderProductButton.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnEventReorderButton() {
        reorderEventButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        JavaScriptFunction.scrollIntoView(reorderEventButton);
        reorderEventButton.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnReporterReorderButton() {
        reorderReporterButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        JavaScriptFunction.scrollIntoView(reorderReporterButton);
        reorderReporterButton.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen selectThirdReorderItem() {
        reorderItem3.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();

    }

    @Override
    public IIntakeItemScreen selectSecondReorderItem() {
        reorderItem2.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen reorderToTop() {
        reorderJumpToTop.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen reorderToBottom() {
        reorderJumpToBottom.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnProductSaveButton() {
        reorderProductSaveButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnProductCancelButton() {
        reorderProductCancelButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnEventSaveButton() {
        reorderEventSaveButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnEventCancelButton() {
        reorderEventCancelButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnReporterSaveButton() {
        reorderReporterSaveButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnSaveButton() {
        saveButtonOnCaseOverview.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnReporterCancelButton() {
        reorderReporterCancelButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnEventViewAll() {
        viewAllEventButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnProductViewAll() {
        viewAllProductButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnDCDEViewAll() {
        viewAllDCDE.shouldBe(visible, TIMEOUT_XL).execute(jsClick());
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyDCDEViewAllNotDisplayed() {
        dcdeCard.shouldBe(visible, TimeUtils.TIMEOUT_XXL).scrollIntoView(true);
        viewAllDCDE.shouldNotBe(visible, TIMEOUT_XL);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyDCDEViewAllDisplayed() {
        dcdeCard.shouldBe(visible, TimeUtils.TIMEOUT_XXL).scrollIntoView(true);
        viewAllDCDE.shouldBe(visible, TIMEOUT_XL);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnReporterViewAll() {
        viewAllReporterButton.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnProductReorderButtonOnViewAll() {
        reorderButtonOnProductViewAll.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen selectThirdReorderItemOnViewAll() {
        reorderItem3OnViewAll.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen reorderToTopOnViewAll() {
        reorderJumpToTopOnViewAll.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnProductSaveButtonOnViewAll() {
        reorderSaveButtonOnProductViewAll.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen checkOverrideCaseSeriousness() {
        overrideCaseSeriousnessCheckbox.shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen fillJustificationForOverridingCaseSeriousness(String Justification) {
        justificationForOverridingCaseSeriousness_Txt.shouldBe(visible, Duration.ofSeconds(20)).setValue(Justification);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen checkNonSerious() {
        nonSeriousCheckbox.shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen checkMedicallySignificant() {
        medicallySignificantCheckbox.shouldBe(enabled, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifySameNameFileUploadMessage() {
        fileUploadErrorMessage.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyEditInitialFollowUpSectionNotDisplayed() {
        editInitialFollowUpDetails_Btn.shouldNot(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReorderSuccessMessage() {
        reorderSuccessMessageOnViewAll.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyArchivedFlagShouldDisplay() {
        archivedFlag.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyArchivedFlagShouldNotDisplay() {
        archivedFlag.shouldNot(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyUnarchivedSuccessMessage() {
        unarchiveSuccessMessage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyOwner(String OwnerName) {
        changeOwnerName.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(OwnerName));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyArchiveButtonDisplayed() {
        archiveButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyArchiveButtonNotDisplayed() {
        archiveButton.shouldNot(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyUnarchiveButtonDisplayed() {
        unarchiveButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyUnarchiveButtonNotDisplayed() {
        unarchiveButton.shouldNot(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyNewTaskButtonDisplayed() {
        NewTaskButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyNewCaseCreated() {
        intakeStatus_Value.shouldBe(visible, Duration.ofSeconds(120)).shouldHave(text("New Case Created"), Duration.ofSeconds(120));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyTaskWidgetDisplayed() {
        taskWidget.isDisplayed();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    public IIntakeItemScreen verifyTaskDisplayed() {
        TaskSubject.isDisplayed();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyUpcomingOverviewTab() {
        UpcomingOverviewTab.isDisplayed();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen expandUpcomingOverdueTab() {
        expandAll.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyFieldsInUpcomingOverviewTab() {
        TaskSubject.isDisplayed();
        DueDateTime.isDisplayed();
        OverdueFlag.isDisplayed();
        TaskDescription.isDisplayed();
        TaskSubject.getText().equalsIgnoreCase("Subject");
        DescriptionText.getText().equalsIgnoreCase("Description");
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen closeTask() {
        Selenide.sleep(8000);
        CloseTask.execute(jsClick());
        Selenide.sleep(15000);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyRefresh() {
        Refreshbutton.isDisplayed();
        Refreshbutton.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyDocumentDisplayedInSourceDocuments(String documentName) {
        SelenideElement sourceDocumentName = $x(".//lightning-formatted-text[@title='" + documentName + "']");
        sourceDocumentName.shouldBe(visible, Duration.ofSeconds(20));
        sourceDocumentName.shouldBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyEventPTInEventProductAssessments(int row, String EventName) {
        SelenideElement eventPT = eventProductAssessmentsParent.$x(".//span[text()='Event-Product assessments']//following::tbody/tr[" + row + "]//button[text()='" + EventName + "']");
        eventPT.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyProductNameInEventProductAssessments(int row, String ProductName) {
        SelenideElement productName = eventProductAssessmentsParent.$x(".//span[text()='Event-Product assessments']//following::tbody/tr[" + row + "]//lightning-base-formatted-text[text()='" + ProductName + "']");
        productName.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifySeriousnessInEventProductAssessments(int row, String Seriousness) {
        SelenideElement SeriousnessName = eventProductAssessmentsParent.$x(".//span[text()='Event-Product assessments']//following::tbody/tr[" + row + "]//lightning-base-formatted-text[text()='" + Seriousness + "']");
        SeriousnessName.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyNoRecordFoundInEventProductAssessments() {
        noRecordFoundInProductAssessments.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyNoRecordFoundInProductSection() {
        noRecordFoundInProduct.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyNoRecordFoundInStudySection() {
        noRecordFoundInStudy.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReceiptDateUnderSummarySection() {
        receiptDate_SummaryLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReceiptDateValueUnderSummarySection(String Value) {
        receiptDate_SummaryValue.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(Value));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterTypeUnderSummarySection() {
        reporterType_SummaryLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterValueTypeUnderSummarySection(String Value) {
        reporterType_SummaryValue.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(Value));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReportSourceUnderSummarySection() {
        reportSource_SummaryLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReportSourceValueUnderSummarySection(String Value) {
        reportSource_SummaryValue.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(Value));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCountryUnderSummarySection() {
        country_SummaryLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCountryValueUnderSummarySection(String Value) {
        country_SummaryValue.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(Value));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCaseLevelSeriousnessCriteriaUnderSummarySection() {
        caseLevelSeriousnessCriteria_SummaryLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCaselevelSeriousnessCriteriaValueUnderSummarySection(String Value) {
        caseLevelSeriousnessCriteria_SummaryValue.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(Value));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCausalityUnderSummarySection() {
        causality_SummaryLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCausalityValueUnderSummarySection(String Value) {
        causality_SummaryValue.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(Value));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyPrimaryEventUnderSummarySection() {
        primaryEvent_SummaryLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyPrimaryEventValueUnderSummarySection(String Value) {
        primaryEvent_SummaryValue.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(Value));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyPrimarySuspectProductUnderSummarySection() {
        primarySuspectProduct_SummaryLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyPrimarySuspectProductValueUnderSummarySection(String Value) {
        primarySuspectProduct_SummaryValue.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(Value));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCSRValues(List<String> Values) {
        SelenideElement combobox = pageParent.$$x(".//span").findBy(text("CSR Navigation")).parent().parent().parent().parent().$x(".//lightning-base-combobox");
        JavaScriptFunction.scrollIntoView(combobox.$x(".//input"));
        combobox.$x(".//input").execute(jsClick());
        ElementsCollection list = $$x("//lightning-base-combobox//lightning-base-combobox-item//span[@title]");
        List option = new ArrayList();
        for (WebElement we : list) {
            option.add(we.getText());
        }
        Collections.sort(option);
        Collections.sort(Values);
        org.testng.Assert.assertEquals(Values, option);
        option.clear();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyProductIndicatorInProduct(String ProductIndicator) {
        productIndicatorInProductEdit.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(ProductIndicator));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyProductIdentifierInProduct(String ProductIdentifier) {
        productIdentifierInProductEdit.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(ProductIdentifier));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyProductNameInProduct(String ProductName) {
        productNameInProductEdit.shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(ProductName));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCaseValidityShouldDisplayedInCaseOverview() {
        caseValidityLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyInvalidJustificationShouldDisplayedInCaseOverview() {
        invalidJustificationLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyInvalidCaseDescriptionShouldDisplayedInCaseOverview() {
        invalidCaseDescriptionLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCaseTypeShouldDisplayedInCaseOverview() {
        caseTypeLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCaseCategoryShouldDisplayedInCaseOverview() {
        caseCategoryLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCaseSeriousShouldDisplayedInCaseOverview() {
        caseSeriousLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyOverrideCaseSeriousnessShouldDisplayedInCaseOverview() {
        overrideCaseSeriousnessLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyNonSeriousShouldDisplayedInCaseOverview() {
        nonSeriousLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyMedicallySignificantShouldDisplayedInCaseOverview() {
        medicallySignificantLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyRequiringInterventionShouldDisplayedInCaseOverview() {
        requiringInterventionLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCausedProlongedHospitalizationShouldDisplayedInCaseOverview() {
        causedProlongedHospitalizationLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyLifeThreateningShouldDisplayedInCaseOverview() {
        lifeThreateningLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyResultsInDeathShouldDisplayedInCaseOverview() {
        resultsInDeathLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyDisablingIncapacitatingShouldDisplayedInCaseOverview() {
        disablingIncapacitatingLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCongenitalAnomalyBirthDefectShouldDisplayedInCaseOverview() {
        congenitalAnomalyBirthDefectLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyMedicallyConfirmedShouldDisplayedInCaseOverview() {
        medicallyConfirmedLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCountryOfIncidenceShouldDisplayedInCaseOverview() {
        countryOfIncidenceLabel.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyFieldsInMonthYearTab() {
        MonthYearOfTask.isDisplayed();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCommentButtonDisplayed() {
        CommentButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }


    @Override
    public IIntakeItemScreen closeSplitScreen() {
        splitScreenBar.shouldBe(visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public ICaseEventSectionOverlay openEventDetails() {
        openEventDetails_Btn.shouldBe(visible, Duration.ofSeconds(40)).shouldBe(enabled, Duration.ofSeconds(40));
        openEventDetails_Btn.execute(jsClick());
        return CaseIntakePageFactory.getCaseEventSectionOverlay();
    }

    @Override
    public IIntakeItemScreen clickRecalculateWarningsButton() {
        recalculateWarningsButton.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        recalculateWarningsButton.execute(jsClick());
        Selenide.sleep(20000);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen refreshPage() {
        refreshThePageBtn.shouldBe(Condition.visible, Duration.ofSeconds(20)).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen refresh() {
        Selenide.refresh();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen getCaseNumber() {
        JavaScriptFunction.waitForPageLoadNew();
        caseNumber_Value.shouldBe(visible, Duration.ofSeconds(100));
        caseNumber.set(caseNumber_Value.getText());
        //log.info("Case Number: "+caseNumber);
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen getCaseNumber(AppUser appUser) {
        Selenide.sleep(5000);
        JavaScriptFunction.waitForPageLoad();
        caseNumber.set(caseNumber_Value.shouldBe(visible, TimeUtils.TIMEOUT_XXL).getText());
        log.info("Case Number: " + caseNumber.get());
        TimeUtils.tryWaitUntil(() -> APIPageFactory.getCaseQuery().getCaseIdByCaseNumber(caseNumber.get(), appUser) != null, TIMEOUT_XL, TIMEOUT_L);
        TestContext.setCaseId(APIPageFactory.getCaseQuery().getCaseIdByCaseNumber(caseNumber.get(), appUser));
        return getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyIntakeNumber(String intakeNumber) {
        intakeItemNumber.shouldBe(Condition.visible, Duration.ofSeconds(20)).should(text(intakeNumber));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterTabHeader(String TabHeader) {
        $x(".//span[text()='" + TabHeader + "']").shouldBe(Condition.visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterContactForCorrespondenceEditPage(String ContactForCorrespondence) {
        reporterContactForCorrespondenceEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(ContactForCorrespondence));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterQualificationEditPage(String ContactForCorrespondence) {
        reporterQualificationEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(ContactForCorrespondence));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterTitleEditPage(String Title) {
        reporterTitleEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(Title));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterFirstNameEditPage(String FirstName) {
        reporterFirstNameEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(FirstName));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterMiddleNameEditPage(String MiddleName) {
        reporterMiddleNameEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(MiddleName));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterLastNameEditPage(String LastName) {
        reporterLastNameEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(LastName));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterOrganizationEditPage(String Organization) {
        reporterOrganizationEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(Organization));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterDepartmentEditPage(String Department) {
        reporterDepartmentEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(Department));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterAddressEditPage(String Address) {
        reporterStreetAddressEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(Address));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterCityEditPage(String City) {
        reporterCityEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(City));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterPostalCodeEditPage(String PostalCode) {
        reporterPostalCodeEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(PostalCode));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterStateEditPage(String State) {
        reporterStateEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(State));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterCountyEditPage(String County) {
        reporterCountyEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(County));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterPhoneNumberEditPage(String PhoneNumber) {
        reporterPhoneNumberEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(PhoneNumber));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterFaxNumberEditPage(String FaxNumber) {
        reporterFaxNumberEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(FaxNumber));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyReporterEmailAddressEditPage(String EmailAddress) {
        reporterEmailAddressEditPage.shouldBe(visible, Duration.ofSeconds(timeout)).shouldHave(text(EmailAddress));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifySuccessMessage() {
        SuccessMessage.shouldHave(exactText("The record has been updated successfully"));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyMultirowSections() {
        therapyDates.isDisplayed();
        importerProblemCodes.isDisplayed();
        investigatorProblemcodes.isDisplayed();
        evaluationCodes.isDisplayed();
        remedialActions.isDisplayed();
        return CaseIntakePageFactory.getIntakeScreenPage();

    }

    @Override
    public IIntakeItemScreen verifyVaccineEventInformation() {
        vaccineEventInformation.isDisplayed();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen selectEditProductOne() {
        clickEditButtonProductSection1.shouldBe(visible, Duration.ofSeconds(60));
        clickEditButtonProductSection1.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen selectEditProductTwo() {
        clickEditButtonProductSection2.shouldBe(visible, Duration.ofSeconds(timeout));
        clickEditButtonProductSection2.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen addNewCompanyDiagnoses() {
        newCompanyDiagnosesEditPage.shouldBe(visible, Duration.ofSeconds(30)).shouldBe(enabled, Duration.ofSeconds(30));
        newCompanyDiagnosesEditPage.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public ICPProductFullView openRecordUnderSectionByRecordNameAndSectionName(String sectionName, String recordName, String openedPageText) {
        gridComponent.expandGrid(sectionName);
        SelenideElement productNameLink = $x("(//span[text()='" + sectionName + "']/ancestor::span//lightning-primitive-cell-button//button[text()='" + recordName + "'])[1]");
        productNameLink.shouldBe(visible, Duration.ofSeconds(50)).execute(jsClick());
        JavaScriptFunction.scrollIntoView(productNameLink);
        $x("//span[text()='" + openedPageText + "']/ancestor::article").shouldBe(visible, TimeUtils.TIMEOUT_XXL);
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView openRecordUnderSectionByRecordNameAndSectionNameAndOrder(String sectionName, String recordName, String openedPageText, int order) {
        SelenideElement productNameLink = $x("(//span[contains(text(), '" + sectionName + "')]/ancestor::span//lightning-primitive-cell-button//button[text()='" + recordName + "'])[" + order + "]");
        productNameLink.scrollIntoView(true).shouldBe(visible, Duration.ofSeconds(50)).shouldBe(enabled, Duration.ofSeconds(50)).execute(jsClick());
        $x("//span[text()='" + openedPageText + "']/ancestor::article").shouldBe(visible, Duration.ofSeconds(30));
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView openRecordUnderSectionByRecordNameAndSectionNameInOpenedSection(String sectionName, String recordName, String openedPageText) {
        SelenideElement productNameLink = $x("//span[contains(text(),'" + sectionName + "')]/ancestor::span//th[@data-col-key-value='1-button-icon-1']/..//button[text()='" + recordName + "']");
        productNameLink.shouldBe(visible, Duration.ofSeconds(50)).execute(jsClick());
        $x("//span[text()='" + openedPageText + "']/ancestor::article").shouldBe(visible, Duration.ofSeconds(30));
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public ICPProductFullView openRecordUnderSectionByRowNumbedAndSectionName(String sectionName, int rowNumber, String openedPageText) {
        SelenideElement productNameLink = $x("(//span[contains(text(),'" + sectionName + "')]/ancestor::span//lightning-primitive-cell-button//button[@name=\"view\"])[" + rowNumber + "]");
        productNameLink.shouldBe(visible, Duration.ofSeconds(50)).execute(jsClick());
        JavaScriptFunction.scrollIntoView(productNameLink);
        $x("//span[text()='" + openedPageText + "']/ancestor::article").shouldBe(visible, Duration.ofSeconds(30));
        return CaseProcessingPageFactory.getCPProductFullView();
    }

    @Override
    public String getMRDDate() {
        SelenideElement mrdDate = $x("//label[text()='Manufacturer Receipt Date']/parent::div/div/lightning-formatted-text");
        String MRDDateinddMONYYYY = mrdDate.getText().substring(0, 11);
        return MRDDateinddMONYYYY;
    }

    @Override
    public IIntakeItemScreen verifyThatCaseTypeAndCaseCategoryDisplayed(String caseType, String caseCategory) {
        $x("//label[text()='Case Type']/..//lightning-formatted-text").shouldBe(visible, Duration.ofSeconds(60)).shouldHave(text(caseType));
        $x("//label[text()='Case Category']/..//lightning-formatted-text").shouldBe(visible, Duration.ofSeconds(60)).shouldHave(text(caseCategory));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyThatPatientWithNamePresent(String patientName) {
        $x("//span[contains(@id, 'Patient')]//lightning-primitive-cell-factory[@data-label='Patient Name']//lightning-base-formatted-text").shouldBe(visible, Duration.ofSeconds(20)).shouldHave(text(patientName));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen uploadAndVerifySampleFileAsAttachment() {
        uploadButton.shouldBe(visible, Duration.ofSeconds(90)).shouldBe(enabled, Duration.ofSeconds(120)).execute(jsClick());
        uploadAttachmentModal.shouldBe(visible, Duration.ofSeconds(20));
        fileUploadInputField.uploadFromClasspath("sample.png");
        submitAttachmentButton.shouldBe(visible, Duration.ofSeconds(20)).shouldBe(enabled, Duration.ofSeconds(20)).click();
        fileUploadedSuccessMessage.should(appear, Duration.ofSeconds(120));
        fileUploadedSuccessMessage.should(disappear, Duration.ofSeconds(120));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen openAttachedFileAndChangeTypeTo(String attachmentName) {
        editAttachmentButton.shouldBe(visible, Duration.ofSeconds(60)).execute(jsClick());
        editAttachmentPopup.shouldBe(visible, Duration.ofSeconds(30));
        attachmentTypeField.shouldBe(visible, Duration.ofSeconds(20)).setValue(attachmentName);
        SelenideElement dropDownOption = $x("//span[text()='" + attachmentName + "']");
        dropDownOption.shouldBe(visible, Duration.ofSeconds(20)).click();
        saveAttachmentButton.shouldBe(visible, Duration.ofSeconds(20)).click();
        editAttachmentPopup.shouldNotBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyAttachmentType(String attachmentType) {
        SelenideElement attachmentTypeField = attachmentsSection.$x(".//td[contains(@data-col-key-value,'_Type')]//lightning-base-formatted-text");
        attachmentTypeField.shouldHave(text(attachmentType), Duration.ofSeconds(40));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen createCaseFromIntakeWithProceedAnyway() {
        clickSettingsDropDown()
                .selectCreateCaseOptionInAction()
                .clickOnYesButton()
                .clickOnProceedAnyway()
                .verifyIntakeStatus(LocalizationUtils.translate(Status.NEW_CASE_CREATED.getName()));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }


    @Override
    public IIntakeItemScreen clickPopulateNullFlavor() {
        clickSettingsDropDown()
                .selectPopulateNF();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen createCaseFromIntakeWithoutProceedAnyway() {
        clickSettingsDropDown()
                .selectCreateCaseOptionInAction()
                .clickOnYesButton();
        CaseIntakePageFactory.getIntakeScreenPage().verifyIntakeStatus(LocalizationUtils.translate(Status.NEW_CASE_CREATED.getName()));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen createCaseFromIntakeWithoutProceedAnywayForCIOnly() {
        clickSettingsDropDown()
                .selectCreateCaseOptionInAction()
                .clickOnYesButton();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen createCaseFromIntakeWithProceedAnywayForCIOnly() {
        clickSettingsDropDown()
                .selectCreateCaseOptionInAction()
                .clickOnYesButton()
                .clickOnProceedAnyway();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public ICreateNewCasePopup selectCreateCaseOptionInAction() {
        createNewCaseButton.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public ICreateNewCasePopup selectPopulateNF() {
        populateNF.shouldBe(visible, Duration.ofSeconds(40)).execute(jsClick());
        return CaseIntakePageFactory.getCreateNewCasePopup();
    }

    @Override
    public IIntakeItemScreen createBasicProduct() {
        addNewProductSection()
                .setProductNameAsReported("Wonder Drug US")
                .launchCPDBrowser()
                .executeBrowserSearch()
                .selectFirstProductWithName("Wonder Drug US")
                .clickSelectBtn()
                .clickConfirmSelectionBtn()
                .saveProductDetails();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    public IIntakeItemScreen createProductWithIndicatorAndName(String productIndicator, String productName) {
        addNewProductSection()
                .selectProductIndicator(productIndicator)
                .setProductNameAsReported(productName)
                .launchCPDBrowser()
                .selectNameTypeDropdown("All")
                .executeBrowserSearch()
                .selectFirstProductWithName(productName)
                .clickSelectBtn()
                .clickConfirmSelectionBtn()
                .saveProductDetails();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen createBasicEvent(String event) {
        addNewEventSection()
                .fillEventAsReported(event)
                .pressEnter()
                .verifyEventEncoding()
                .selectEventOutcome("Not Applicable")
                .clickOnSaveButton();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen createBasicStudy() {
        addNewStudySection()
                .fillProtocolID("WNDG002")
                .launchStudyBrowser()
                .selectItemOne()
                .clickSelectBtn()
                .clickOnAddButtonStudyGroups()
                .clickOnSaveButton();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyIntakeItemsListViewPageIsDisplayed() {
        SelenideElement intakeItemsListViewPage = $x("//lst-breadcrumbs//span[text()='Intake Items']/ancestor::div[contains(@class, 'windowViewMode')]");
        intakeItemsListViewPage.shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnViewIntakeErrorButton() {
        waitForPageLoadNew();
        SelenideElement errorButton = $x("//button[text()='" + LocalizationUtils.translate("View Error") + "']");
        errorButton.shouldBe(visible, Duration.ofSeconds(50));
        JavaScriptFunction.scrollIntoView(errorButton);
        Selenide.sleep(5000);
        actions().moveToElement(errorButton).doubleClick().build().perform();
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyIntakeErrorMessage(String errorMessage) {
        SelenideElement errorPopupMessage = $x("//h2[text()='" + LocalizationUtils.translate("Notice") + "']/ancestor::section[@role=\"alertdialog\"]//div[@class=\"slds-modal__container\"]//p");
        errorPopupMessage.shouldBe(visible).shouldHave(text(errorMessage));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen closeIntakeErrorMessage() {
        SelenideElement closeButton = $x("//button[text()='" + LocalizationUtils.translate("Close") + "']");
        closeButton.shouldBe(visible).execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyThatSpinnerDisplayedForOnlyOneSection(String sectionName) {
        SelenideElement spinnerForSection = $x("//h2/span[text()='" + sectionName + "']/ancestor::div[contains(@id,'IVPBASE__CSR_')]//div[@aria-hidden='false']//lightning-spinner");
        spinnerForSection.shouldBe(visible, Duration.ofSeconds(20));
        SelenideElement spinnerForOtherSections = $x("//h2/span[not(text()='" + sectionName + "')]/ancestor::div[contains(@id,'IVPBASE__CSR_')]//div[@aria-hidden='false']//lightning-spinner");
        spinnerForOtherSections.shouldNotBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen editProduct() {
        editProduct_Btn.shouldBe(visible, Duration.ofSeconds(timeout)).shouldBe(enabled, Duration.ofSeconds(timeout));
        JavaScriptFunction.scrollIntoView(editProduct_Btn);
        editProduct_Btn.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    public IIntakeItemScreen scrollIntoIntakeSection(String section) {
        $x("//span[text()='" + section + "']").scrollIntoView(true);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyCaseClassificationTitleIsPresent(String caseClassification) {
        scrollIntoIntakeSection(UIStrings.CASE_SERIOUSNESS_CRITERIA);
        $x(".//span[@title='" + caseClassification + "']")
                .shouldBe(visible, Duration.ofSeconds(20));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyFieldsContainWarnings(Map<String, String> fieldLabelsAndExpectedWarnings) {
        for (String fieldLabel : fieldLabelsAndExpectedWarnings.keySet()) {
            TimeUtils.tryWaitUntil(() -> fieldLabelsAndExpectedWarnings.get(fieldLabel).equals(fullViewComponent.getFieldWarning(fieldLabel)));
            Assert.assertTrue(fullViewComponent.getFieldWarning(fieldLabel).contains(fieldLabelsAndExpectedWarnings.get(fieldLabel)), "Warning does not match for the field: " + fieldLabel);
        }
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyFieldsContainErrors(Map<String, String> fieldLabelsAndExpectedErrors) {
        for (String fieldLabel : fieldLabelsAndExpectedErrors.keySet()) {
            TimeUtils.tryWaitUntil(() -> fieldLabelsAndExpectedErrors.get(fieldLabel).equals(fullViewComponent.getFieldWarning(fieldLabel)));
            Assert.assertTrue(fullViewComponent.getFieldError(fieldLabel).contains(fieldLabelsAndExpectedErrors.get(fieldLabel)), "Error does not match for the field: " + fieldLabel);
        }
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickSettingsDropDownAndCreateNewCaseButton() {
        SelenideElement actionButton = Selenide.$x(
                ".//button[.//text()='Action']");
        SelenideElement createNewCaseButton = Selenide.$x(".//a//span[text()='" + translate("Create New Case") + "']");

        actionButton.shouldBe(Condition.enabled, TimeUtils.TIMEOUT_XL).execute(JavaScriptFunction.jsClick());
        for (int i = 0; i < 5; i++) {
            if (createNewCaseButton.isDisplayed()) {
                createNewCaseButton.execute(JavaScriptFunction.jsClick());
                break;
            } else {
                actionButton.execute(JavaScriptFunction.jsClick());
            }
        }
        return getIntakeScreenPage();
    }

    @Override
    public IArchiveJustificationOverlay clickOnArchiveButton() {
        archiveButton.shouldBe(visible, TimeUtils.TIMEOUT_XL).shouldBe(enabled, TimeUtils.TIMEOUT_XL).execute(JavaScriptFunction.jsClick());
        return UnifiedPageFactory.getArchiveJustificationOverlay();
    }

    @Override
    public IIntakeItemScreen verifyDCDEPanelDisplayedWithAllColumns() {
        Selenide.refresh();
        waitForPageLoadNew();
        dcdeCard.shouldBe(visible, TimeUtils.TIMEOUT_XXL);
        ElementsCollection columns = dcdeCard.$$x(".//span[@title]");
        scrollIntoView(dcdeCard);
        columns.shouldHave(CollectionCondition.exactTextsCaseSensitive(UiSheetLabelsFromSnowflake_A_C.CASE_NUMBER__CASE_OVERVIEW__NA.getLocalizedLabel(), CONFIDENCE_SCORE, BUSINESS_UNIT));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public boolean verifyDCDEPanelHasFiveCasesWithPercentageInDescendingOrder() {
        dcdeCard.shouldBe(visible, TimeUtils.TIMEOUT_XXL);
        scrollIntoView(dcdeCard);
        ElementsCollection confidenceScore = $$x("//lightning-primitive-cell-factory[@data-label='" + CONFIDENCE_SCORE + "']//lightning-base-formatted-text");
        confidenceScore.shouldHave(CollectionCondition.size(5));
        double[] doubleArray = confidenceScore.texts().stream().mapToDouble(Double::parseDouble).toArray();
        for (int i = 0; i < doubleArray.length - 1; i++) {
            if (doubleArray[i] < doubleArray[i + 1]) {
                return false;
            }
        }
        return true;
    }

    @Override
    public IIntakeItemScreen verifyDCDEPanelNotDisplayed() {
        Selenide.refresh();
        waitForPageLoadNew();
        $x("//span[contains(text(),'Case Errors / Warnings')]").scrollIntoView(true);
        dcdeCard.shouldNotBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyScheduledCaseComparisonPanelNotDisplayed() {
        Selenide.refresh();
        waitForPageLoadNew();
        $x("//span[contains(text(),'Case Errors / Warnings')]").shouldBe(visible)
                .scrollIntoView(true);
        scheduledCaseComparisonCard.shouldNotBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnRefreshButtonForScheduledCaseComparisonAndVerifyCaseOrIntakeDisplayedWithStatus(String caseIntakeNumber, String status) {
        scheduledCaseComparisonCard.shouldBe(visible, TimeUtils.TIMEOUT_XXL);
        SelenideElement refreshButton = scheduledCaseComparisonCard.$x(".//button[@title='" + REFRESH + "']");
        refreshButton.shouldBe(visible);
        JavaScriptFunction.scrollIntoView(refreshButton);
        refreshButton.execute(JavaScriptFunction.jsClick());
        SelenideElement caseOrIntakeWithNumberAndStatus = scheduledCaseComparisonCard.$x(".//tr[.//lightning-base-formatted-text[text()='" + caseIntakeNumber + "']]//button[text()='" + status + "']");
        caseOrIntakeWithNumberAndStatus.shouldBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnRefreshButtonForScheduledCaseComparisonAndVerifyRecordsNotGenerated() {
        scheduledCaseComparisonCard.shouldBe(visible, TimeUtils.TIMEOUT_XXL);
        SelenideElement refreshButton = scheduledCaseComparisonCard.$x(".//button[@title='" + REFRESH + "']");
        refreshButton.shouldBe(visible)
                .scrollIntoView(INLINE_CENTER)
                .execute(JavaScriptFunction.jsClick());
        waitABit(TIMEOUT_L);
        SelenideElement caseOrIntake = scheduledCaseComparisonCard.$x(".//tr");
        caseOrIntake.shouldNotBe(visible);
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnInProgressStatusAndVerifyDisplayedMessage(String caseNumber, String message) {
        scheduledCaseComparisonCard.shouldBe(visible, TimeUtils.TIMEOUT_XXL);
        SelenideElement inProgressStatus = scheduledCaseComparisonCard.$x(".//tr[.//lightning-base-formatted-text[text()='" + caseNumber + "']]//button[@title='" + Status.IN_PROGRESS.getName() + "']");
        inProgressStatus.shouldBe(visible)
                .scrollIntoView(INLINE_CENTER)
                .execute(JavaScriptFunction.jsClick());
        SelenideElement popupWithMessage = $x("//div[.//h1[text()='" + UIStrings.INFORMATION + "']]//p");
        popupWithMessage.shouldBe(visible).shouldHave(text(message));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen closePopup() {
        SelenideElement okButton = $x("//button[contains(text(),'" + UIStrings.OK + "')]");
        okButton.execute(jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen clickOnCompareStatusOnScheduledCaseComparisonCard(String caseNumber) {
        scheduledCaseComparisonCard.shouldBe(visible, TimeUtils.TIMEOUT_XXL);
        SelenideElement refreshButton = scheduledCaseComparisonCard.$x(".//button[@title='" + REFRESH + "']");
        refreshButton.shouldBe(visible);
        JavaScriptFunction.scrollIntoView(refreshButton);
        refreshButton.execute(JavaScriptFunction.jsClick());
        SelenideElement compareStatus = scheduledCaseComparisonCard.$x(".//tr[.//lightning-base-formatted-text[text()='" + caseNumber + "']]//button[@title='" + Button.COMPARE.getName() + "']");
        compareStatus.shouldBe(visible)
                .scrollIntoView(INLINE_CENTER)
                .execute(JavaScriptFunction.jsClick());
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyDisplayedMessageOnComplexCaseComparisonScreenFeature(String message) {
        SelenideElement displayedMessage = $x("//div[contains(@class, 'ScheduleCompareRequestValidator')]/p");
        displayedMessage.shouldBe(visible).shouldHave(text(message));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }

    @Override
    public IIntakeItemScreen verifyTaskOwner(String taskName, String text) {
        taskDescription(taskName).scrollIntoView(true);
        taskDescription(taskName).shouldHave(text(text));
        return CaseIntakePageFactory.getIntakeScreenPage();
    }
}
