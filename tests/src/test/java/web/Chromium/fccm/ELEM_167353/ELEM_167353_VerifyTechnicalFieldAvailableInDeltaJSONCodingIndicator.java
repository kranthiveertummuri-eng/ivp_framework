package web.Chromium.fccm.ELEM_167353;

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
import static data.enums.Color.GREEN;
import static data.enums.Color.RED;
import static data.enums.caseintake.ProductEncodingTerms.*;

public class ELEM_167353_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator extends NoLoginWebTest {

    private final String productSubsectionName1 = PRODUCT_INFORMATION + " #1";
    private final String productSubsectionName2 = PRODUCT_INFORMATION + " #2";
    private final String productSubsectionName3 = PRODUCT_INFORMATION + " #3";
    private final String productSubsectionName4 = PRODUCT_INFORMATION + " #4";
    private final String productSubsectionName5 = PRODUCT_INFORMATION + " #5";
    private final String productSubsectionName6 = PRODUCT_INFORMATION + " #6";
    private final String productSubsectionName7 = PRODUCT_INFORMATION + " #7";
    private final int rowNumber1 = 1;
    private final int rowNumber2 = 2;
    private final int rowNumber3 = 3;
    private final int rowNumber4 = 4;
    private final int rowNumber5 = 5;
    private final int rowNumber6 = 6;
    private final int rowNumber7 = 7;
    private final String productName1 = "Product #1";
    private final String productName2 = "Product #2";
    private final String productName3 = "Product #3";
    private final String productName4 = "Product #4";
    private final String productName5 = "Product #5";
    private final String productName6 = "Product #6";
    private final String productName7 = "Product #7";
    private final String dictionaryNamePath1 = "csr_product[0].dictionary_name.name.text_en";
    private final String dictionaryNamePath2 = "csr_product[1].dictionary_name.name.text_en";
    private final String dictionaryNamePath3 = "csr_product[2].dictionary_name.name.text_en";
    private final String dictionaryNamePath4 = "csr_product[3].dictionary_name.name.text_en";
    private final String dictionaryNamePath5 = "csr_product[4].dictionary_name.name.text_en";
    private final String dictionaryNamePath6 = "csr_product[5].dictionary_name.name.text_en";
    private final String codingIndicatorPath1 = "csr_product[0].coding_indicator.name.text_en";
    private final String codingIndicatorPath2 = "csr_product[1].coding_indicator.name.text_en";
    private final String codingIndicatorPath3 = "csr_product[2].coding_indicator.name.text_en";
    private final String codingIndicatorPath4 = "csr_product[3].coding_indicator.name.text_en";
    private final String codingIndicatorPath5 = "csr_product[4].coding_indicator.name.text_en";
    private final String codingIndicatorPath6 = "csr_product[5].coding_indicator.name.text_en";
    private final int columnIndex1 = 1;
    private final ProductComponentModel product1Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DEVICE_1)
            .build();
    private final ProductComponentModel product2Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_UK)
            .build();
    private final ProductComponentModel product3Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_VACCINE)
            .build();
    private final ProductComponentModel product4Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_COMBO)
            .build();
    private final ProductComponentModel product5Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DEVICE_2)
            .build();
    private final ProductComponentModel product6Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_WHO)
            .build();
    private final ProductComponentModel product7Model = ProductComponentModel.builder()
            .productNameAsReported(WONDER_VACCINE_WHO)
            .build();
    Map<Integer, Color> ccExpectedProductsFooterColors;
    List<String> productNameAsReported;
    List<String> codingIndicator;
    private String codingIndicatorFieldLabel;
    private String productNameAsReportedFieldLabel;
    private List<String> sectionsToScroll;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167353_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator() {

        codingIndicatorFieldLabel = UiSheetLabelsFromSnowflake_A_C.CODING_INDICATOR__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        productNameAsReportedFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME_AS_REPORTED__CASE_OVERVIEW__PRODUCTS.getLocalizedLabel();

        ccExpectedProductsFooterColors = Map.of(1, RED, 2, GREEN, 3, GREEN, 4, GREEN, 5, GREEN, 6, GREEN, 7, GREEN);

        productNameAsReported = List.of(productNameAsReportedFieldLabel);
        codingIndicator = List.of(codingIndicatorFieldLabel);

        sectionsToScroll = List.of(Section.PATIENT.getValue(),
                Section.EVENTS.getValue(),
                Section.PRODUCT.getValue());
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-167353-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-167353-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-167353-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-167353-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167353")})
    @Description("FCCM | FULL IVP | In-Active | Product Section-->Drug,Vaccine,Device | Verify the technical field is to be available into Delta JSON")
    @Test(groups = {"ELEM-167353", "Formal", "Regression", "English", "V8.1"})
    public void ELEM_167353_VerifyTechnicalFieldAvailableInDeltaJSONCodingIndicator() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, productNameAsReportedFieldLabel, product1Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, productNameAsReportedFieldLabel, product2Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, productNameAsReportedFieldLabel, product3Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName4, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, productNameAsReportedFieldLabel, product4Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName5, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName5, productNameAsReportedFieldLabel, product5Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName6, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName6, productNameAsReportedFieldLabel, product6Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldLabelNotDisplayedOnCaseCompareScreenFeature(Section.PRODUCT, productName7, Section.PRODUCT.getValue(), codingIndicatorFieldLabel)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName7, productNameAsReportedFieldLabel, product7Model.getProductNameAsReported(), columnIndex1)).trigger();

        add(new VerifyFooterRowsColorsFeature(Section.PRODUCT, ccExpectedProductsFooterColors)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-167353", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();

        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(productSubsectionName1, productNameAsReportedFieldLabel, columnIndex1, product1Model.getProductNameAsReported())).trigger();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(productSubsectionName2, productNameAsReportedFieldLabel, columnIndex1, product2Model.getProductNameAsReported())).trigger();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(productSubsectionName3, productNameAsReportedFieldLabel, columnIndex1, product3Model.getProductNameAsReported())).trigger();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(productSubsectionName4, productNameAsReportedFieldLabel, columnIndex1, product4Model.getProductNameAsReported())).trigger();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(productSubsectionName5, productNameAsReportedFieldLabel, columnIndex1, product5Model.getProductNameAsReported())).trigger();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(productSubsectionName6, productNameAsReportedFieldLabel, columnIndex1, product6Model.getProductNameAsReported())).trigger();
        add(new VerifyThatFieldUnderSectionOfSummaryAndDifferenceReportHasText(productSubsectionName7, productNameAsReportedFieldLabel, columnIndex1, product7Model.getProductNameAsReported())).trigger();

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber5)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber6)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameAsReportedFieldLabel, rowNumber7)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();

        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName1, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName2, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName3, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName4, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName5, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName6, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName7, productNameAsReported)).trigger();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).trigger();

        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();

        add(new VerifyCountForItemsForSection(Section.PRODUCTS.getValue(), 7)).trigger();
        add(new VerifyCountForItemsForSection(Section.ATTACHMENTS.getValue(), 2)).trigger();

        add(new ClickOnViewAllFeature(Section.PRODUCTS.getValue())).trigger();

        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product1Model.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameAsReportedFieldLabel, product1Model.getProductNameAsReported())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product2Model.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameAsReportedFieldLabel, product2Model.getProductNameAsReported())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product3Model.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameAsReportedFieldLabel, product3Model.getProductNameAsReported())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product4Model.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameAsReportedFieldLabel, product4Model.getProductNameAsReported())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product5Model.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameAsReportedFieldLabel, product5Model.getProductNameAsReported())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product6Model.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameAsReportedFieldLabel, product6Model.getProductNameAsReported())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product7Model.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameAsReportedFieldLabel, product7Model.getProductNameAsReported())).trigger();

        add(new CloseActiveSubtabInCPFeature()).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(productSubsectionName1, productSubsectionName1, productNameAsReportedFieldLabel, product1Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(productSubsectionName2, productSubsectionName2, productNameAsReportedFieldLabel, product2Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(productSubsectionName3, productSubsectionName3, productNameAsReportedFieldLabel, product3Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(productSubsectionName4, productSubsectionName4, productNameAsReportedFieldLabel, product4Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(productSubsectionName5, productSubsectionName5, productNameAsReportedFieldLabel, product5Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(productSubsectionName6, productSubsectionName6, productNameAsReportedFieldLabel, product6Model.getProductNameAsReported(), columnIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(productSubsectionName7, productSubsectionName7, productNameAsReportedFieldLabel, product7Model.getProductNameAsReported(), columnIndex1)).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-167353", summaryReport.getName());

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameAsReportedFieldLabel, C, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameAsReportedFieldLabel, I, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameAsReportedFieldLabel, I, rowNumber3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameAsReportedFieldLabel, I, rowNumber4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameAsReportedFieldLabel, I, rowNumber5)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameAsReportedFieldLabel, I, rowNumber6)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameAsReportedFieldLabel, I, rowNumber7)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CPD_DICTIONARY, dictionaryNamePath1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CPD_DICTIONARY, dictionaryNamePath2)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, WHO_DRUG_DICTIONARY, dictionaryNamePath3)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, WHO_DRUG_DICTIONARY, dictionaryNamePath4)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CPD_DICTIONARY, dictionaryNamePath5)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CPD_DICTIONARY, dictionaryNamePath6)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CODING_INDICATOR_FULLY_ENCODED, codingIndicatorPath1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CODING_INDICATOR_FULLY_ENCODED, codingIndicatorPath2)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CODING_INDICATOR_FULLY_ENCODED, codingIndicatorPath3)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CODING_INDICATOR_FULLY_ENCODED, codingIndicatorPath4)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CODING_INDICATOR_FULLY_ENCODED, codingIndicatorPath5)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, CODING_INDICATOR_FULLY_ENCODED, codingIndicatorPath6)).trigger();
    }
}