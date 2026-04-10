package web.Chromium.fccm.ELEM_174341;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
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
import utils.wsc.api_query.CaseQuery;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.constans.UIStrings.*;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_DRUG_1;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_VACCINE_1;
import static data.enums.casesubmission.reportscheduler.Country.UNITED_STATES;

public class ELEM_174341_VerifyIfLicenseCountryRegionPresentInCaseThenSystemShouldIgnoreAllLicenseFields extends NoLoginWebTest {

    private final int rowNumber1 = 1;
    private final int rowNumber2 = 2;
    private final String productName1 = Section.PRODUCT.getValue() + " #1";
    private final String productName2 = Section.PRODUCT.getValue() + " #2";
    private final String productNameProduct1 = "csr_product[0].product_name.text_en";
    private final String formulationProduct1 = "csr_product[0].formulation.name.text_en";
    private final String concentrationProduct1 = "csr_product[0].concentration_strength";
    private final String concentrationUnitProduct1 = "csr_product[0].concentration_strength_unit.name.text_en";
    private final String licenseCodeTypeProduct1 = "csr_product[0].license_number_type.name.text_en";
    private final String licenseNumberProduct1 = "csr_product[0].license_number";
    private final String licenseCountryRegionProduct1 = "csr_product[0].license_country.text_en";
    private final String productNameProduct2 = "csr_product[1].product_name.text_en";
    private final String formulationProduct2 = "csr_product[1].formulation.name.text_en";
    private final String concentrationProduct2 = "csr_product[1].concentration_strength";
    private final String concentrationUnitProduct2 = "csr_product[1].concentration_strength_unit.name.text_en";
    private final String licenseCodeTypeProduct2 = "csr_product[1].license_number_type.name.text_en";
    private final String licenseNumberProduct2 = "csr_product[1].license_number";
    private final String licenseCountryRegionProduct2 = "csr_product[1].license_country.text_en";

    private final ProductComponentModel product1ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_1)
            .productName(WONDER_DRUG_1)
            .formulation(FormulationSnowflake.COATED_TABLET.getLabelLocalized())
            .concentration("100")
            .concentrationUnit(MG)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .licenseCountryRegion(UNITED_STATES.getCountry())
            .build();
    private final ProductComponentModel product2ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_VACCINE_1)
            .productName(WONDER_VACCINE_1)
            .formulation(INJECTION_PFT)
            .concentration("75")
            .concentrationUnit(MG)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .licenseCountryRegion(UNITED_STATES.getCountry())
            .build();

    String productNameFieldLabel;
    String formulationFieldLabel;
    String concentrationFieldLabel;
    String concentrationUnitFieldLabel;
    String licenseCodeTypeFieldLabel;
    String licenseNumberFieldLabel;
    String licenseCountryRegionFieldLabel;
    List<String> productMatchedFields;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174341_VerifyIfLicenseCountryRegionPresentInCaseThenSystemShouldIgnoreAllLicenseFields() {

        productNameFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        formulationFieldLabel = UiSheetLabelsFromSnowflake_D_L.FORMULATION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        concentrationFieldLabel = UiSheetLabelsFromSnowflake_A_C.CONCENTRATION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        concentrationUnitFieldLabel = UiSheetLabelsFromSnowflake_A_C.CONCENTRATION_UNIT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        licenseCodeTypeFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_CODE_TYPE__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseNumberFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_NUMBER__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseCountryRegionFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_COUNTRY_REGION__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();

        productMatchedFields = List.of(productNameFieldLabel,
                formulationFieldLabel,
                concentrationFieldLabel,
                concentrationUnitFieldLabel,
                licenseCodeTypeFieldLabel,
                licenseNumberFieldLabel,
                licenseCountryRegionFieldLabel);
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-174341-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-174341-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-174341-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-174341-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174341")})
    @Description("FCCM | Full IVP | in-Active | Matched | Product Section(DRUG) | Verify If License Country / Region is present in a case then System should not ignore all 3 license fields from Product Matching Criteria")
    @Test(groups = {"ELEM-174341", "Formal", "Regression", "English", "V8.2"})
    public void ELEM_174341_VerifyIfLicenseCountryRegionPresentInCaseThenSystemShouldIgnoreAllLicenseFields() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), productMatchedFields)).trigger();
        add(new VerifyMatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), productMatchedFields)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-174341", differenceReport.getName());

        add(new VerifyMatchedFieldsGreyForCaseAndIntakeDifferenceReportFeature(differenceReport, productMatchedFields, rowNumber1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeDifferenceReportFeature(differenceReport, productMatchedFields, rowNumber2)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();

        add(new VerifyToggleIsDisabledAndCheckedForFieldsFeature(Section.PRODUCT, productName1, productMatchedFields)).trigger();
        add(new VerifyToggleIsDisabledAndCheckedForFieldsFeature(Section.PRODUCT, productName2, productMatchedFields)).trigger();

        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();

        add(new VerifyProductAllFieldsFeature(List.of(product1ModelForCase))).trigger();
        add(new VerifyProductAllFieldsFeature(List.of(product2ModelForCase))).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-174341", summaryReport.getName());

        add(new VerifyMatchedFieldsGrayForCaseAndIntakeSummaryReportFeature(summaryReport, productMatchedFields, rowNumber1)).trigger();
        add(new VerifyMatchedFieldsGrayForCaseAndIntakeSummaryReportFeature(summaryReport, productMatchedFields, rowNumber2)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, productNameProduct1)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, formulationProduct1)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, concentrationProduct1)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, concentrationUnitProduct1)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, licenseCodeTypeProduct1)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, licenseNumberProduct1)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, licenseCountryRegionProduct1)).trigger();

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, productNameProduct2)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, formulationProduct2)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, concentrationProduct2)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, concentrationUnitProduct2)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, licenseCodeTypeProduct2)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, licenseNumberProduct2)).trigger();
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, licenseCountryRegionProduct2)).trigger();
    }
}