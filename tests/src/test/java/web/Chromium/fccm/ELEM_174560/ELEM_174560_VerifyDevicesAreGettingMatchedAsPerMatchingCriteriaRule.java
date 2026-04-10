package web.Chromium.fccm.ELEM_174560;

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

import static data.constans.UIStrings.NDA;
import static data.constans.UIStrings.NDA_WD1274;
import static data.enums.caseintake.ProductEncodingTerms.*;
import static data.enums.casesubmission.reportscheduler.Country.UNITED_STATES;

public class ELEM_174560_VerifyDevicesAreGettingMatchedAsPerMatchingCriteriaRule extends NoLoginWebTest {

    private final int rowNumber1 = 1;
    private final int rowNumber2 = 2;
    private final int rowNumber3 = 3;
    private final int rowNumber4 = 4;
    private final String productName1 = Section.PRODUCT.getValue() + " #1";
    private final String productName2 = Section.PRODUCT.getValue() + " #2";
    private final String productName3 = Section.PRODUCT.getValue() + " #3";
    private final String productName4 = Section.PRODUCT.getValue() + " #4";
    private final String licenseCountryRegionProduct1 = "csr_product[1].license_country.text_en";
    private final String licenseCountryRegionProduct2 = "csr_product[2].license_country.text_en";
    private final String licenseCountryRegionProduct3 = "csr_product[3].license_country.text_en";
    private final String licenseCountryRegionProduct4 = "csr_product[0].license_country.text_en";
    private final String licenseCodeTypeProduct4 = "csr_product[0].license_number_type.name.text_en";
    private final String licenseNumberProduct4 = "csr_product[0].license_number";
    private final ProductComponentModel product1ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DEVICE_1)
            .productName(WONDER_DEVICE_1)
            .modelNumber(ABC_1234567)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .licenseCountryRegion(UNITED_STATES.getCountry())
            .build();
    private final ProductComponentModel product2ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DEVICE_2)
            .productName(WONDER_DEVICE_2)
            .modelNumber(ABC_1234567)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .licenseCountryRegion(UNITED_STATES.getCountry())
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
            .productNameAsReported(WONDER_DEVICE_4)
            .productName(WONDER_DEVICE_4)
            .modelNumber(ABC_1234567)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .licenseCountryRegion(UNITED_STATES.getCountry())
            .build();

    String productNameFieldLabel;
    String modelNumberFieldLabel;
    String licenseCodeTypeFieldLabel;
    String licenseNumberFieldLabel;
    String licenseCountryRegionFieldLabel;
    List<String> product1MatchedFields;
    List<String> product2UnmatchedFields;
    List<String> product2MatchedFields;
    List<String> product3UnmatchedFields;
    List<String> product3MatchedFields;
    List<String> product4NewFields;
    List<String> licenseCountryRegionField;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174560_VerifyDevicesAreGettingMatchedAsPerMatchingCriteriaRule() {

        productNameFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        modelNumberFieldLabel = UiSheetLabelsFromSnowflake_M_Z.MODEL_NUMBER__DEVICE__DEVICE_DETAILS.getLocalizedLabel();
        licenseCodeTypeFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_CODE_TYPE__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseNumberFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_NUMBER__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseCountryRegionFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_COUNTRY_REGION__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();

        product1MatchedFields = List.of(productNameFieldLabel,
                modelNumberFieldLabel,
                licenseCodeTypeFieldLabel,
                licenseNumberFieldLabel);

        product2UnmatchedFields = List.of(licenseCodeTypeFieldLabel,
                licenseNumberFieldLabel);

        product2MatchedFields = List.of(productNameFieldLabel,
                modelNumberFieldLabel);

        product3UnmatchedFields = List.of(licenseCodeTypeFieldLabel);

        product3MatchedFields = List.of(productNameFieldLabel,
                modelNumberFieldLabel,
                licenseNumberFieldLabel);

        product4NewFields = List.of(licenseCountryRegionFieldLabel,
                licenseCodeTypeFieldLabel,
                licenseNumberFieldLabel);

        licenseCountryRegionField = List.of(licenseCountryRegionFieldLabel);
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-174560-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-174560-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-174560-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-174560-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174560")})
    @Description("Full IVP | FCCM | Matching Criteria | Product -> Device | Device are getting matched as per matching criteria rule")
    @Test(groups = {"ELEM-174560", "Formal", "Regression", "Sanity", "English", "V8.2"})
    public void ELEM_174560_VerifyDevicesAreGettingMatchedAsPerMatchingCriteriaRule() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), licenseCountryRegionField)).trigger();
        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), product1MatchedFields)).trigger();

        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), licenseCountryRegionField)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), product2UnmatchedFields)).trigger();
        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), product2MatchedFields)).trigger();

        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), licenseCountryRegionField)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), product3UnmatchedFields)).trigger();
        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), product3MatchedFields)).trigger();

        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName4, Section.PRODUCT.getValue(), product4NewFields)).trigger();
        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName4, Section.PRODUCT.getValue(), product2MatchedFields)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-174560", differenceReport.getName());

        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, licenseCountryRegionField, rowNumber1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeDifferenceReportFeature(differenceReport, product1MatchedFields, rowNumber1)).trigger();

        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, licenseCountryRegionField, rowNumber2)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, product2UnmatchedFields, rowNumber2)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeDifferenceReportFeature(differenceReport, product2MatchedFields, rowNumber2)).trigger();

        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, licenseCountryRegionField, rowNumber3)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, product3UnmatchedFields, rowNumber3)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeDifferenceReportFeature(differenceReport, product3MatchedFields, rowNumber3)).trigger();

        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, product4NewFields, rowNumber4)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeDifferenceReportFeature(differenceReport, product2MatchedFields, rowNumber4)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        add(new ChangeCaseOwnerFeature(getCaseModel().getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId())).trigger();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();

        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), licenseCountryRegionField)).trigger();
        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), product1MatchedFields)).trigger();

        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), licenseCountryRegionField)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), product2UnmatchedFields)).trigger();
        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), product2MatchedFields)).trigger();

        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), licenseCountryRegionField)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), product3UnmatchedFields)).trigger();
        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), product3MatchedFields)).trigger();

        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName4, Section.PRODUCT.getValue(), product4NewFields)).trigger();
        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName4, Section.PRODUCT.getValue(), product2MatchedFields)).trigger();

        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();

        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName1, licenseCountryRegionField)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName2, licenseCountryRegionField)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName2, product2UnmatchedFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName3, licenseCountryRegionField)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName3, product3UnmatchedFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName4, product4NewFields)).trigger();

        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();

        add(new VerifyProductAllFieldsFeature(List.of(product1ModelForCase))).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(product2ModelForCase))).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(product3ModelForCase))).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(product4ModelForCase))).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-174560", summaryReport.getName());

        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, licenseCountryRegionField, rowNumber1)).trigger();
        add(new VerifyMatchedFieldsGrayForCaseAndIntakeSummaryReportFeature(summaryReport, product1MatchedFields, rowNumber1)).trigger();

        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, licenseCountryRegionField, rowNumber2)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, product2UnmatchedFields, rowNumber2)).trigger();
        add(new VerifyMatchedFieldsGrayForCaseAndIntakeSummaryReportFeature(summaryReport, product2MatchedFields, rowNumber2)).trigger();

        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, licenseCountryRegionField, rowNumber3)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, product3UnmatchedFields, rowNumber3)).trigger();
        add(new VerifyMatchedFieldsGrayForCaseAndIntakeSummaryReportFeature(summaryReport, product3MatchedFields, rowNumber3)).trigger();

        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, product4NewFields, rowNumber4)).trigger();
        add(new VerifyMatchedFieldsGrayForCaseAndIntakeSummaryReportFeature(summaryReport, product2MatchedFields, rowNumber4)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product1ModelForCase.getLicenseCountryRegion(), licenseCountryRegionProduct1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2ModelForCase.getLicenseCountryRegion(), licenseCountryRegionProduct2)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product3ModelForCase.getLicenseCountryRegion(), licenseCountryRegionProduct3)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4ModelForCase.getLicenseCountryRegion(), licenseCountryRegionProduct4)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4ModelForCase.getLicenseCodeType(), licenseCodeTypeProduct4)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4ModelForCase.getLicenseNumber(), licenseNumberProduct4)).trigger();
    }
}