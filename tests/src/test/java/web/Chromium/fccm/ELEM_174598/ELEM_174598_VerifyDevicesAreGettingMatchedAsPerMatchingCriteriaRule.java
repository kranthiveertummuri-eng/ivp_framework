package web.Chromium.fccm.ELEM_174598;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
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
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.constans.UIStrings.*;
import static data.enums.caseintake.ProductEncodingTerms.*;
import static data.enums.casesubmission.reportscheduler.Country.UNITED_STATES;

public class ELEM_174598_VerifyDevicesAreGettingMatchedAsPerMatchingCriteriaRule extends NoLoginWebTest {

    private final int rowNumber1 = 1;
    private final int rowNumber2 = 2;
    private final int rowNumber3 = 3;
    private final int rowNumber4 = 4;
    private final String productName1 = Section.PRODUCT.getValue() + " #1";
    private final String productName2 = Section.PRODUCT.getValue() + " #2";
    private final String productName3 = Section.PRODUCT.getValue() + " #3";
    private final String productName4 = Section.PRODUCT.getValue() + " #4";
    private final String productNameProduct1 = "csr_product[0].product_name.text_en";
    private final String modelNumberProduct1 = "csr_product[0].device_model_number";
    private final String licenseCodeTypeProduct1 = "csr_product[0].license_number_type.name.text_en";
    private final String licenseNumberProduct1 = "csr_product[0].license_number";
    private final String licenseCountryRegionProduct1 = "csr_product[0].license_country.text_en";
    private final String productNameProduct2 = "csr_product[1].product_name.text_en";
    private final String modelNumberProduct2 = "csr_product[1].device_model_number";
    private final String licenseCodeTypeProduct2 = "csr_product[1].license_number_type.name.text_en";
    private final String licenseNumberProduct2 = "csr_product[1].license_number";
    private final String licenseCountryRegionProduct2 = "csr_product[1].license_country.text_en";
    private final ProductComponentModel product1ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DEVICE_1)
            .productName(WONDER_DEVICE_1)
            .modelNumber(ABC_1234567)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .build();
    private final ProductComponentModel product2ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DEVICE_2)
            .productName(WONDER_DEVICE_2)
            .modelNumber(ABC_1234567)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .build();
    private final ProductComponentModel product3ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DEVICE_3)
            .productName(WONDER_DEVICE_3)
            .modelNumber(ABC_1234567)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .licenseCountryRegion(UNITED_STATES.getCountry())
            .build();
    private final ProductComponentModel product4ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DEVICE_1)
            .productName(WONDER_DEVICE_1)
            .modelNumber(ABC_1234568)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .licenseCountryRegion(UNITED_STATES.getCountry())
            .build();

    String productNameFieldLabel;
    String modelNumberFieldLabel;
    String licenseCodeTypeFieldLabel;
    String licenseNumberFieldLabel;
    String licenseCountryRegionFieldLabel;
    List<String> productUnmatchedFields;
    List<String> productNewFields;
    List<String> licenseCountryRegionField;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174598_VerifyDevicesAreGettingMatchedAsPerMatchingCriteriaRule() {

        productNameFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        modelNumberFieldLabel = UiSheetLabelsFromSnowflake_M_Z.MODEL_NUMBER__DEVICE__DEVICE_DETAILS.getLocalizedLabel();
        licenseCodeTypeFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_CODE_TYPE__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseNumberFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_NUMBER__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseCountryRegionFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_COUNTRY_REGION__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();

        productUnmatchedFields = List.of(productNameFieldLabel,
                modelNumberFieldLabel,
                licenseCodeTypeFieldLabel,
                licenseNumberFieldLabel);

        productNewFields = List.of(productNameFieldLabel,
                modelNumberFieldLabel,
                licenseCodeTypeFieldLabel,
                licenseNumberFieldLabel,
                licenseCountryRegionFieldLabel);

        licenseCountryRegionField = List.of(licenseCountryRegionFieldLabel);
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-174598-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-174598-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-174598-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-174598-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174598")})
    @Description("Full IVP | FCCM | Un-Matching Criteria | Product -> Device | Device are getting matched as per matching criteria rule")
    @Test(groups = {"ELEM-174598", "Formal", "Regression", "Smoke", "English", "V8.2"})
    public void ELEM_174598_VerifyDevicesAreGettingMatchedAsPerMatchingCriteriaRule() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), productNewFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName4, Section.PRODUCT.getValue(), productNewFields)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-174598", differenceReport.getName());

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, licenseCountryRegionField, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, licenseCountryRegionField, rowNumber2)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        add(new ChangeCaseOwnerFeature(getCaseModel().getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId())).trigger();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();

        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), productNewFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName4, Section.PRODUCT.getValue(), productNewFields)).trigger();

        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();

        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName1, productUnmatchedFields)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName2, productUnmatchedFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName3, productNewFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName4, productNewFields)).trigger();

        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();

        add(new VerifyProductAllFieldsFeature(List.of(product2ModelForCase))).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(product3ModelForCase))).trigger();

        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(Section.PRODUCTS.getValue(), PRODUCT_INFORMATION, product1ModelForCase.getProductNameAsReported(), rowNumber1, productNameFieldLabel, product1ModelForCase.getProductName())).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(Section.PRODUCTS.getValue(), DEVICE_DETAILS, product1ModelForCase.getProductNameAsReported(), rowNumber1, modelNumberFieldLabel, product1ModelForCase.getModelNumber())).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(Section.PRODUCTS.getValue(), ADDITIONAL_INFORMATION, product1ModelForCase.getProductNameAsReported(), rowNumber1, licenseCodeTypeFieldLabel, product1ModelForCase.getLicenseCodeType())).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(Section.PRODUCTS.getValue(), ADDITIONAL_INFORMATION, product1ModelForCase.getProductNameAsReported(), rowNumber1, licenseNumberFieldLabel, product1ModelForCase.getLicenseNumber())).trigger();

        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(Section.PRODUCTS.getValue(), PRODUCT_INFORMATION, product4ModelForCase.getProductNameAsReported(), rowNumber2, productNameFieldLabel, product4ModelForCase.getProductName())).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(Section.PRODUCTS.getValue(), DEVICE_DETAILS, product4ModelForCase.getProductNameAsReported(), rowNumber2, modelNumberFieldLabel, product4ModelForCase.getModelNumber())).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(Section.PRODUCTS.getValue(), ADDITIONAL_INFORMATION, product4ModelForCase.getProductNameAsReported(), rowNumber2, licenseCodeTypeFieldLabel, product4ModelForCase.getLicenseCodeType())).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(Section.PRODUCTS.getValue(), ADDITIONAL_INFORMATION, product4ModelForCase.getProductNameAsReported(), rowNumber2, licenseNumberFieldLabel, product4ModelForCase.getLicenseNumber())).trigger();
        add(new VerifyFieldDisplayedOnUIWithTextUnderSectionFeature(Section.PRODUCTS.getValue(), ADDITIONAL_INFORMATION, product4ModelForCase.getProductNameAsReported(), rowNumber2, licenseCountryRegionFieldLabel, product4ModelForCase.getLicenseCountryRegion())).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-174598", summaryReport.getName());

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, licenseCountryRegionField, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, licenseCountryRegionField, rowNumber2)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product3ModelForCase.getProductName(), productNameProduct1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product3ModelForCase.getModelNumber(), modelNumberProduct1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product3ModelForCase.getLicenseCodeType(), licenseCodeTypeProduct1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product3ModelForCase.getLicenseNumber(), licenseNumberProduct1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product3ModelForCase.getLicenseCountryRegion(), licenseCountryRegionProduct1)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4ModelForCase.getProductName(), productNameProduct2)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4ModelForCase.getModelNumber(), modelNumberProduct2)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4ModelForCase.getLicenseCodeType(), licenseCodeTypeProduct2)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4ModelForCase.getLicenseNumber(), licenseNumberProduct2)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4ModelForCase.getLicenseCountryRegion(), licenseCountryRegionProduct2)).trigger();
    }
}