package domain.web.featuresimpl.chromium;

import data.constans.UIStrings;
import data.enums.Color;
import data.enums.caseintake.*;
import data.picklists.CountrySnowflake;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import domain.web.featuresimpl.caseintake.event.EncodeEventAndSaveFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import data.sobjectfields.CSRReactionFields;
import data.sobjectfields.ProductFields;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsOnEventProductAssessmentPageFeature;
import domain.web.pageobjects.components.caseprocessing.ICaseProcessingComponents;
import domain.web.page_objects_unified.overlays.IAddJustificationOverlay;
import domain.web.page_objects_unified.pages.IDuplicateSearchPage;
import domain.web.page_objects_unified.pages.ICaseComparisonPage;
import domain.web.page_objects_unified.pages.ICaseMergePage;
import domain.web.pageobjects.overlays.caseprocessing.ICaseProcessingItemScreen;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemCreation;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemScreen;
import data.models.caseintake.ProductComponentModel;
import utils.TestContext;
import data.enums.AppUser;

import java.util.List;
import java.util.Map;

import static data.enums.Color.GRAY;
import static data.enums.Color.RED;

public class VerifyDrugAndEPAAreComparedWithNewMatchingCriteriaFieldsAndMergeIsSuccessfulDrugAndEPAMatchingImpl extends IntakeRecordBaseFeature implements Feature {

    IAddJustificationOverlay addJustificationOverlay = CaseIntakePageFactory.getAddJustificationOverley();
    ICaseProcessingItemScreen caseProcessingItemScreen = CaseIntakePageFactory.getCasePreocessingItemScreen();
    IIntakeItemCreation intakeItemCreation = CaseIntakePageFactory.getIntakeCreationPage();
    IIntakeItemScreen intakeItemScreen = CaseIntakePageFactory.getIntakeScreenPage();
    IDuplicateSearchPage duplicateSearchOverlay = CaseIntakePageFactory.getDuplicateSearchOverlay();
    ICaseComparisonPage caseComparison = CaseIntakePageFactory.getCaseComparisonPage();
    ICaseProcessingComponents caseProcessingComponents = CaseIntakePageFactory.getCaseProcessingComponents();
    ICaseMergePage caseMerge = CaseIntakePageFactory.getCaseMerge();

    private String studyProtocolId = "PdM UAT 002";
    private String studyArmName = "Undefined Study Arm";
    private ProductComponentModel studyProductModelForCase = ProductComponentModel.builder()
            .productNameAsReported("PdM UAT INV Clinical Drug 1")
            .studyProductName("PdM UAT INV Clinical Drug 1 (Injection (PFT), 50 mg)")
            .build();

    private ProductComponentModel studyProductModelForIntake = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.PDM_UAT_INV_CLINICAL_DRUG_1)
            .studyProductName("PdM UAT INV Clinical Drug 1 (Injection (PFT), 50 mg)")
            .otcProduct(true)
            .build();

    private ProductComponentModel product1ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US)
            .build();

    private ProductComponentModel product1ModelForIntake = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US)
            .compoundedProduct(true)
            .productName(ProductEncodingTerms.WONDER_DRUG_US)
            .formulation("Tablet")
            .concentration("75.000")
            .concentrationUnit("mg")
            .licenseCodeType("PMA")
            .licenseNumber("PMA-692")
            .licenseCountry(CountrySnowflake.US.getLabelLocalized())
            .build();

    private ProductComponentModel product2Model = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
            .formulation("")
            .build();

    private ProductComponentModel product3ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.BLANK_TERM)
            .formulation("Aerosol")
            .concentration("10")
            .concentrationUnit("%")
            .build();

    private ProductComponentModel product3ModelForIntake = ProductComponentModel.builder()
            .productNameAsReported(ProductEncodingTerms.BLANK_TERM)
            .genericProduct(true)
            .formulation("Aerosol")
            .concentration("10")
            .concentrationUnit("%")
            .build();

    private String eventAsReportedForFailedEncoding = "ABC";
    private String eventAsReportedForSuccessfulEncoding = "Fever";
    private String eventNameForSuccessfulEncoding = "Pyrexia";

    Map<Integer, Color> ccExpectedProductsFooterColors = Map.of(1, RED, 2, GRAY, 3, RED, 4, RED);
    String product1CCName = "Product #1";
    String product1SummaryReportSectionName = "Product Information #1";
    List<String> product1CCExpectedFields = List.of(ProductFields.PRODUCT_NAME_EN.getLabel(),
            ProductFields.FORMULATION.getLabel(),
            ProductFields.CONCENTRATION.getLabel(),
            ProductFields.CONCENTRATION_UNIT_ID.getLabel(),
            ProductFields.LICENSE_NUMBER_TYPE.getLabel(),
            ProductFields.LICENSE_NUMBER.getLabel(),
            ProductFields.LICENSE_COUNTRY_EN.getLabel());
    List<String> product1SummaryReportExpectedFields = List.of(ProductFields.PRODUCT_NAME_EN.getLabel(),
            ProductFields.FORMULATION.getLabel(),
            ProductFields.CONCENTRATION.getLabel(),
            ProductFields.CONCENTRATION_UNIT_ID.getLabel(),
            ProductFields.LICENSE_NUMBER_TYPE.getLabel(),
            ProductFields.LICENSE_NUMBER.getLabel(),
            UIStrings.LICENSE_COUNTRY);

    Map<Integer, Color> ccExpectedEPAsFooterColors = Map.of(1, GRAY, 2, GRAY, 3, GRAY, 4, GRAY, 5, GRAY, 6, GRAY);
    String epa2CCName = "Event - Product Assessment #2";
    String epaSummaryReportName = "Event-Product Assessment #2";
    List<String> epa2CCExpectedFields = List.of(ProductFields.PRODUCT_NAME_EN.getLabel(),
            ProductFields.PRODUCT_NAME_EN.getLabel(),
            ProductFields.FORMULATION.getLabel(),
            ProductFields.CONCENTRATION.getLabel(),
            ProductFields.CONCENTRATION_UNIT_ID.getLabel(),
            ProductFields.LICENSE_NUMBER_TYPE.getLabel(),
            ProductFields.LICENSE_NUMBER.getLabel(),
            ProductFields.LICENSE_COUNTRY_EN.getLabel(),
            CSRReactionFields.REPORTED_TERM_TRANSLATED_EN.getLabel(),
            UIStrings.EVENT_MED_DRA_LLT);

    List<String> epa2SummaryReportExpectedFields = List.of(ProductFields.PRODUCT_NAME_EN.getLabel(),
            ProductFields.PRODUCT_NAME_EN.getLabel(),
            ProductFields.FORMULATION.getLabel(),
            ProductFields.CONCENTRATION.getLabel(),
            ProductFields.CONCENTRATION_UNIT_ID.getLabel(),
            ProductFields.LICENSE_NUMBER_TYPE.getLabel(),
            ProductFields.LICENSE_NUMBER.getLabel(),
            UIStrings.LICENSE_COUNTRY,
            CSRReactionFields.REPORTED_TERM_TRANSLATED_EN.getLabel(),
            UIStrings.EVENT_MED_DRA_LLT);

    Map<Integer, Color> ccExpectedEventsFooterColors = Map.of(1, GRAY, 2, GRAY);

    Map<String, List<String>> togglesToSelectForProducts = Map.of(
            "Product #1", List.of(ProductFields.COMPOUNDED_PRODUCT.getLabel()),
            "Product #3", List.of(ProductFields.GENERIC_PRODUCT.getLabel()),
            "Product #4", List.of(ProductFields.OTC_PRODUCT.getLabel())
    );

    @Override
    public void init() {
        openIntakeItemPage();
    }

    @Override
    public void execute() {
        new CreateBasicIntakeFeature().execute();
        new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product1ModelForCase).execute();
        new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product2Model).execute();
        new EditProductAndSaveFeature(product2Model).execute();
        new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product3ModelForCase).execute();
        new EncodeStudyAndSaveFeature(studyProtocolId, studyArmName, studyProductModelForCase.getStudyProductName()).execute();
        new AddEventAndSaveFeature(eventAsReportedForFailedEncoding).execute();
        new EncodeEventAndSaveFeature(eventAsReportedForSuccessfulEncoding).execute();
        new CreateCaseFromIntakeWithProceedAnywayFeature().execute();

        String caseNumber = TestContext.getCaseNumber();
        String caseId = TestContext.getCaseId();

//        // Create Case
//        intakeItemCreation.createBasicIntake()
//                .manualEncodeAndSaveFirstProductFromSearchResults(product1ModelForCase)
//                .manualEncodeAndSaveFirstProductFromSearchResults(product2Model)
//                .editProductClearFieldAndSave(product2Model.getProductNameAsReported(), ProductFields.FORMULATION.getLabel())
//                .manualEncodeAndSaveFirstProductFromSearchResults(product3ModelForCase)
//                .encodeStudyAndSave(studyProtocolId, studyArmName, studyProductModelForIntake.getStudyProductName())
//                .addEventAndSave(eventAsReportedForFailedEncoding)
//                .encodeEventAndSave(eventAsReportedForSuccessfulEncoding)
//                .createCaseFromIntakeWithProceedAnyway();
//        String caseNumber = intakeItemScreen.getCase();
//        String caseId = CaseQuery.getCaseIdByCaseNumberAndStatus(caseNumber, AppUser.CASE_PROCESSING_SUPERVISOR, "Initial");

        new CreateBasicIntakeFeature().execute();
        new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product1ModelForIntake).execute();
        new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product2Model).execute();
        new EditProductAndSaveFeature(product2Model).execute();
        new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(product3ModelForIntake).execute();
        new EncodeStudyAndSaveFeature(studyProtocolId, studyArmName, studyProductModelForIntake.getStudyProductName()).execute();
        new EditProductAndSaveFeature(studyProductModelForIntake).execute();
        new AddEventAndSaveFeature(eventAsReportedForFailedEncoding).execute();
        new EncodeEventAndSaveFeature(eventAsReportedForSuccessfulEncoding).execute();

        String intakeId = TestContext.getIntakeId();

        // Create Intake
//        openIntakeItemPage()
//                .createBasicIntake()
//                .manualEncodeAndSaveFirstProductFromSearchResults(product1ModelForIntake)
//                .manualEncodeAndSaveFirstProductFromSearchResults(product2Model)
//                .editProductClearFieldAndSave(product2Model.getProductNameAsReported(), ProductFields.FORMULATION.getLabel())
//                .manualEncodeAndSaveFirstProductFromSearchResults(product3ModelForIntake)
//                .encodeStudyAndSave(studyProtocolId, studyArmName, studyProductModelForCase.getStudyProductName())
//                .editProductAndSave(studyProductModelForIntake)
//                .addEventAndSave(eventAsReportedForFailedEncoding)
//                .encodeEventAndSave(eventAsReportedForSuccessfulEncoding);
//        String intakeNumber = intakeItemScreen.getIntakeItemNumber();
//        String intakeId = CaseQuery.getIntakeIdByIntakeNumber(intakeNumber, AppUser.CASE_INTAKE_US_SUPERVISOR);

        new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseNumber).execute();
//        // Open Duplicate Search and verify footer colors and objects fields
//        duplicateSearchOverlay
//                .launchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButton(caseNumber);

        new VerifyFooterRowsColorsFeature(Section.PRODUCT, ccExpectedProductsFooterColors);
        new VerifyIfFieldsLabelsAreDisplayedFeature(Section.PRODUCT, product1CCName, product1CCExpectedFields);

        new VerifyFooterRowsColorsFeature(Section.EVENT_PRODUCT_ASSESSMENT, ccExpectedEPAsFooterColors);
        new VerifyIfFieldsLabelsAreDisplayedFeature(Section.EVENT_PRODUCT_ASSESSMENT, epa2CCName, epa2CCExpectedFields);

        new VerifyFooterRowsColorsFeature(Section.EVENT, ccExpectedEventsFooterColors);

//        caseComparison.verifyFooterRowsColors(Section.PRODUCT, ccExpectedProductsFooterColors)
//                .verifyIfFieldsLabelsAreDisplayed(Section.PRODUCT, product1CCName, product1CCExpectedFields)
//                .verifyFooterRowsColors(Section.EVENT_PRODUCT_ASSESSMENT, ccExpectedEPAsFooterColors)
//                .verifyIfFieldsLabelsAreDisplayed(Section.EVENT_PRODUCT_ASSESSMENT, epa2CCName, epa2CCExpectedFields)
//                .verifyFooterRowsColors(Section.EVENT, ccExpectedEventsFooterColors);


        new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED);
//         Mark "Suspected Follow Up" and provide "Incoming file is not related to existing case selected" justification
//        addJustificationOverlay.selectRelationshipStatusAndProvideJustification(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED);

        new WaitUntilFollowUpCreatedFeature(intakeId, AppUser.CASE_INTAKE_US_SUPERVISOR);
//        // Wait until status equal to "Follow-Up Created"
//        waitUntilFollowUpCreated(intakeId, AppUser.CASE_INTAKE_US_SUPERVISOR);

        new ChangeCaseOwnerFeature(caseId, AppUser.CASE_PROCESSING_SUPERVISOR);

//        // Change case owner to "CP Supervisor" user
//        APIPageFactory.getAPIUpdate().changeCaseOwner(caseId, AppUser.CASE_PROCESSING_SUPERVISOR);

        new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR);
//        // Log in as "CP Supervisor" user
//        LoginAnotherUser.logoutAndLoginAnotherUser(AppUser.CASE_PROCESSING_SUPERVISOR);

        new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseId).execute();
//        // Open "Case Processing" app and go to created case record
//        openCaseProcessingAppAndOpenCaseById(caseId);

        new ClickOnFollowUpReceivedNotificationFeature().execute();
//        // Click on "Follow-up received" icon
//        caseProcessingItemScreen.clickOnFollowUpReceivedNotification();

        new OpenCaseComparisonFeature().execute();
//        // Click on "Follow Up" link
//        caseProcessingItemScreen.openCaseComparison();

        new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED).execute();
//        addJustificationOverlay.selectRelationshipStatusAndProvideJustification(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED);


        new SelectTogglesForProductsFeature(togglesToSelectForProducts).execute();
//        caseComparison.selectTogglesForProducts(togglesToSelectForProducts);

        new ClickOnCreateFollowUpAndAcceptPopUpFeature();
//        // Click on "Create Follow-up" button and then click on "OK" button
//        caseMerge.clickOnCreateFollowUpAndAcceptPopUp();

        new VerifyProductAllFieldsFeature(List.of(product1ModelForIntake)).execute();
        new VerifyProductAllFieldsOnEventProductAssessmentPageFeature(eventNameForSuccessfulEncoding, product1ModelForIntake).execute();

        new VerifyFollowUpCreatedNotificationFeature().execute();
//        // Wait until "Follow Up Received" notification is not displayed
//        caseProcessingItemScreen.verifyFollowUpCreatedNotification();

        new ClickOnDocumentNameAndSwitchToSecondTabFeature().execute();
//        // Click and navigate to the pdf document
//        caseProcessingComponents.clickOnDocumentNameAndSwitchToSecondTab();


//        // Scroll no necessary section
//        caseProcessingComponents.switchToFrameAndScrollToSection("Study Arm(s)");
//        caseProcessingComponents.switchToFrameAndScrollToSection("Product Information #1");
//
//        // Verify fields of summary report
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Product Information #1", "Product Name", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Product Information #1", "Formulation", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Product Information #1", "Concentration", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Product Information #1", "Concentration [Unit]", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Product Information #1", "License Code Type", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Product Information #1", "License Number", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Product Information #1", "License Country", 1);


        new VerifyThatFieldsUnderSectionOfSummaryReportArePresentFeature(product1SummaryReportSectionName, product1SummaryReportExpectedFields).execute();
//        caseProcessingComponents.verifyThatFieldsUnderSectionOfSummaryReportArePresent(product1SummaryReportSectionName, product1SummaryReportExpectedFields.toArray(new String[0]));


//        // Scroll no necessary section
//        caseProcessingComponents.switchToFrameAndScrollToSection("Product Information #2");
//        caseProcessingComponents.switchToFrameAndScrollToSection("Product Information #3");
//        caseProcessingComponents.switchToFrameAndScrollToSection("Product Information #4");
//        caseProcessingComponents.switchToFrameAndScrollToSection("Event-Product Assessment #1");
//        caseProcessingComponents.switchToFrameAndScrollToSection("Event-Product Assessment #2");
//
//        // Verify fields of summary report
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Event-Product Assessment #2", "Product Name", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Event-Product Assessment #2", "Formulation", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Event-Product Assessment #2", "Concentration", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Event-Product Assessment #2", "Concentration [Unit]", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Event-Product Assessment #2", "License Code Type", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Event-Product Assessment #2", "License Number", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Event-Product Assessment #2", "License Country", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Event-Product Assessment #2", "Event As Reported", 1);
//        caseProcessingComponents.verifyThatFieldUnderSectionOfSummaryReportIsPresent("Event-Product Assessment #2", "Event - MedDRA LLT", 1);

        new VerifyThatFieldsUnderSectionOfSummaryReportArePresentFeature(epaSummaryReportName, epa2SummaryReportExpectedFields).execute();
//        caseProcessingComponents.verifyThatFieldsUnderSectionOfSummaryReportArePresent(epaSummaryReportName, epa2SummaryReportExpectedFields.toArray(new String[0]));


//        // Verify that Case JSON contains required field values
//        caseProcessingComponents.verifyThatCaseJSONForCaseInSubmissionStateContains(caseNumber, "csr_product[0].product_name.text_en", "Wonder Drug US");
//        caseProcessingComponents.verifyThatCaseJSONForCaseInSubmissionStateContains(caseNumber, "csr_product[0].formulation.name.text_en", "Tablet");
//        caseProcessingComponents.verifyThatCaseJSONForCaseInSubmissionStateContains(caseNumber, "csr_product[0].concentration_strength", "75");
//        caseProcessingComponents.verifyThatCaseJSONForCaseInSubmissionStateContains(caseNumber, "csr_product[0].concentration_strength_unit.name.text_en", "mg");
//        caseProcessingComponents.verifyThatCaseJSONForCaseInSubmissionStateContains(caseNumber, "csr_product[0].license_number_type.name.text_en", "CTA");
//        caseProcessingComponents.verifyThatCaseJSONForCaseInSubmissionStateContains(caseNumber, "csr_product[0].license_name", "FDA-2020-MKT-000002");
//        caseProcessingComponents.verifyThatCaseJSONForCaseInSubmissionStateContains(caseNumber, "csr_product[0].license_country.text_en", "United States");
//
//        // Verify that Case JSON contains required field values
//        caseProcessingComponents.verifyThatCaseJSONForCaseInSubmissionStateContains(caseNumber, "csr_prod_reaction[0].product_name.text_en", "PdM UAT INV Clinical Drug 1");
//        caseProcessingComponents.verifyThatCaseJSONForCaseInSubmissionStateContains(caseNumber, "csr_prod_reaction[0].reported_term_translated.text_en", "ABC");
    }
}