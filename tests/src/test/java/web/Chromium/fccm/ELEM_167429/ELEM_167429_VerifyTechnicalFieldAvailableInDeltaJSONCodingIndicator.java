package web.Chromium.fccm.ELEM_167429;

import data.enums.AppUser;
import data.enums.Color;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.picklists.Status;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCPFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import utils.TestData;
import utils.wsc.api_query.CaseQuery;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;
import java.util.Map;

import static data.constans.UIStrings.*;
import static data.enums.Color.*;
import static data.enums.caseintake.ProductEncodingTerms.*;

public class ELEM_167429_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator extends NoLoginWebTest {

    private final String productSubsectionName1 = PRODUCT_INFORMATION + " #1";
    private final String productSubsectionName2 = PRODUCT_INFORMATION + " #2";
    private final String productSubsectionName3 = PRODUCT_INFORMATION + " #3";
    private final String productSubsectionName4 = PRODUCT_INFORMATION + " #4";
    private final String productSubsectionName5 = PRODUCT_INFORMATION + " #5";
    private final String productSubsectionName6 = PRODUCT_INFORMATION + " #6";
    private final int rowNumber1 = 1;
    private final int rowNumber2 = 2;
    private final int rowNumber3 = 3;
    private final int rowNumber4 = 4;
    private final int rowNumber5 = 5;
    private final int rowNumber6 = 6;
    private final String productName1 = "Product #1";
    private final String productName2 = "Product #2";
    private final String productName3 = "Product #3";
    private final String productName4 = "Product #4";
    private final String productName5 = "Product #5";
    private final String productName6 = "Product #6";
    private final String dictionaryNamePath1 = "csr_product[0].dictionary_name.name.text_en";
    private final String dictionaryNamePath2 = "csr_product[1].dictionary_name.name.text_en";
    private final String codingIndicatorPath1 = "csr_product[0].coding_indicator.name.text_en";
    private final String codingIndicatorPath2 = "csr_product[1].coding_indicator.name.text_en";
    private final int columnIndex1 = 1;
    private final ProductComponentModel product1Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_US)
            .build();
    private final ProductComponentModel product2Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_VACCINE)
            .build();
    private final ProductComponentModel product3Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_COMBO)
            .build();
    private final ProductComponentModel product4Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DEVICE_1)
            .build();
    private final ProductComponentModel product5Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_UK)
            .build();
    private final ProductComponentModel product6Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DEVICE_2)
            .build();
    Map<Integer, Color> ccExpectedProductsFooterColors;
    List<String> productNameAsReported;
    List<String> codingIndicator;
    private String codingIndicatorFieldLabel;
    private String productNameAsReportedFieldLabel;
    private List<String> sectionsToScroll;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167429_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator() {

        codingIndicatorFieldLabel = UiSheetLabelsFromSnowflake_A_C.CODING_INDICATOR__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        productNameAsReportedFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME_AS_REPORTED__CASE_OVERVIEW__PRODUCTS.getLocalizedLabel();

        ccExpectedProductsFooterColors = Map.of(1, RED, 2, GRAY, 3, GRAY, 4, RED, 5, GREEN, 6, GREEN);

        productNameAsReported = List.of(productNameAsReportedFieldLabel);
        codingIndicator = List.of(codingIndicatorFieldLabel);

        sectionsToScroll = List.of(Section.PATIENT.getValue(),
                Section.EVENTS.getValue(),
                Section.PRODUCT.getValue());
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-167429-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-167429-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-167429-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-167429-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167429")})
    @Description("FCCM | FULL IVP | In-Active | Un-Matched | Product Section-->Drug,Vaccine,Device | Verify the technical field is to be available into Delta JSON")
    @Test(groups = {"ELEM-167429", "Formal", "Regression", "English", "V8.1"})
    public void ELEM_167429_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName4, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName5, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName6, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyFooterRowsColorsFeature(Section.PRODUCT, ccExpectedProductsFooterColors)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-167429", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber2)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber3)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber5)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber6)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();

        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName1, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName4, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();

        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName2, productNameAsReported)).trigger();
        add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName3, productNameAsReported)).trigger();
        add(new VerifyToggleDisabledForSectionFeature(Section.PRODUCT.getValue())).trigger();

        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName5, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName6, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();

        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();

        add(new VerifyCountForItemsForSection(Section.PRODUCTS.getValue(), 6)).trigger();
        add(new VerifyCountForItemsForSection(Section.ATTACHMENTS.getValue(), 2)).trigger();

        add(new ClickOnViewAllFeature(Section.PRODUCTS.getValue())).trigger();
        add(new VerifyProductFieldLabelNotDisplayedOnUIFeature(product1Model.getProductNameAsReported(), PRODUCT_INFORMATION, codingIndicator)).trigger();
        add(new VerifyProductFieldLabelNotDisplayedOnUIFeature(product2Model.getProductNameAsReported(), PRODUCT_INFORMATION, codingIndicator)).trigger();
        add(new VerifyProductFieldLabelNotDisplayedOnUIFeature(product3Model.getProductNameAsReported(), PRODUCT_INFORMATION, codingIndicator)).trigger();
        add(new VerifyProductFieldLabelNotDisplayedOnUIFeature(product4Model.getProductNameAsReported(), PRODUCT_INFORMATION, codingIndicator)).trigger();
        add(new VerifyProductFieldLabelNotDisplayedOnUIFeature(product5Model.getProductNameAsReported(), PRODUCT_INFORMATION, codingIndicator)).trigger();
        add(new VerifyProductFieldLabelNotDisplayedOnUIFeature(product6Model.getProductNameAsReported(), PRODUCT_INFORMATION, codingIndicator)).trigger();
        add(new CloseActiveSubtabInCPFeature()).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(productSubsectionName1, codingIndicatorFieldLabel, columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(productSubsectionName2, codingIndicatorFieldLabel, columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(productSubsectionName3, codingIndicatorFieldLabel, columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(productSubsectionName4, codingIndicatorFieldLabel, columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(productSubsectionName5, codingIndicatorFieldLabel, columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedUnderSubsectionOfReportFeature(productSubsectionName6, codingIndicatorFieldLabel, columnIndex1)).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-167429", summaryReport.getName());

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, WHO_DRUG_DICTIONARY, dictionaryNamePath1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CPD_DICTIONARY, dictionaryNamePath2)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CODING_INDICATOR_FULLY_ENCODED, codingIndicatorPath1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CODING_INDICATOR_FULLY_ENCODED, codingIndicatorPath2)).trigger();
    }
}