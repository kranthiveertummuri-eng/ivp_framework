package web.Chromium.fccm.ELEM_174509;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.FormulationSnowflake;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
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
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.constans.UIStrings.*;
import static data.enums.caseintake.ProductEncodingTerms.*;
import static data.enums.casesubmission.reportscheduler.Country.UNITED_STATES;

public class ELEM_174509_VerifyDrugsAreGettingMatchedAsPerMatchingCriteriaRule extends NoLoginWebTest {

    private final int rowNumber1 = 1;
    private final int rowNumber2 = 2;
    private final int rowNumber3 = 3;
    private final int rowNumber4 = 4;
    private final int rowNumber5 = 5;
    private final int rowNumber6 = 6;
    private final int rowNumber7 = 7;
    private final int rowNumber8 = 8;
    private final int rowNumber9 = 9;
    private final int rowNumber10 = 10;
    private final String productName1 = Section.PRODUCT.getValue() + " #1";
    private final String productName2 = Section.PRODUCT.getValue() + " #2";
    private final String productName3 = Section.PRODUCT.getValue() + " #3";
    private final String productName4 = Section.PRODUCT.getValue() + " #4";
    private final String productName5 = Section.PRODUCT.getValue() + " #5";
    private final String productName6 = Section.PRODUCT.getValue() + " #6";
    private final String productName7 = Section.PRODUCT.getValue() + " #7";
    private final String productName8 = Section.PRODUCT.getValue() + " #8";
    private final String productName9 = Section.PRODUCT.getValue() + " #9";
    private final String productName10 = Section.PRODUCT.getValue() + " #10";
    private final String productNameProduct6 = "csr_product[4].product_name.text_en";
    private final String formulationProduct6 = "csr_product[4].formulation.name.text_en";
    private final String concentrationProduct6 = "csr_product[4].concentration_strength";
    private final String concentrationUnitProduct6 = "csr_product[4].concentration_strength_unit.name.text_en";
    private final String licenseCodeTypeProduct6 = "csr_product[4].license_number_type.name.text_en";
    private final String licenseNumberProduct6 = "csr_product[4].license_number";
    private final String licenseCountryRegionProduct6 = "csr_product[4].license_country.text_en";
    private final String productNameProduct7 = "csr_product[3].product_name.text_en";
    private final String formulationProduct7 = "csr_product[3].formulation.name.text_en";
    private final String concentrationProduct7 = "csr_product[3].concentration_strength";
    private final String concentrationUnitProduct7 = "csr_product[3].concentration_strength_unit.name.text_en";
    private final String licenseCodeTypeProduct7 = "csr_product[3].license_number_type.name.text_en";
    private final String licenseNumberProduct7 = "csr_product[3].license_number";
    private final String licenseCountryRegionProduct7 = "csr_product[3].license_country.text_en";
    private final String productNameProduct8 = "csr_product[1].product_name.text_en";
    private final String formulationProduct8 = "csr_product[1].formulation.name.text_en";
    private final String concentrationProduct8 = "csr_product[1].concentration_strength";
    private final String concentrationUnitProduct8 = "csr_product[1].concentration_strength_unit.name.text_en";
    private final String licenseCodeTypeProduct8 = "csr_product[1].license_number_type.name.text_en";
    private final String licenseNumberProduct8 = "csr_product[1].license_number";
    private final String licenseCountryRegionProduct8 = "csr_product[1].license_country.text_en";
    private final String productNameProduct9 = "csr_product[0].product_name.text_en";
    private final String formulationProduct9 = "csr_product[0].formulation.name.text_en";
    private final String concentrationProduct9 = "csr_product[0].concentration_strength";
    private final String concentrationUnitProduct9 = "csr_product[0].concentration_strength_unit.name.text_en";
    private final String licenseCodeTypeProduct9 = "csr_product[0].license_number_type.name.text_en";
    private final String licenseNumberProduct9 = "csr_product[0].license_number";
    private final String licenseCountryRegionProduct9 = "csr_product[0].license_country.text_en";
    private final String productNameProduct10 = "csr_product[2].product_name.text_en";
    private final String formulationProduct10 = "csr_product[2].formulation.name.text_en";
    private final String concentrationProduct10 = "csr_product[2].concentration_strength";
    private final String concentrationUnitProduct10 = "csr_product[2].concentration_strength_unit.name.text_en";
    private final String licenseCountryRegionProduct10 = "csr_product[2].license_country.text_en";

    private final ProductComponentModel product1ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_1)
            .productName(WONDER_DRUG_1)
            .formulation(FormulationSnowflake.COATED_TABLET.getLabelLocalized())
            .concentration("100")
            .concentrationUnit(MG)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .build();
    private final ProductComponentModel product2ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_2)
            .productName(WONDER_DRUG_2)
            .formulation(FormulationSnowflake.COATED_TABLET.getLabelLocalized())
            .concentration("75")
            .concentrationUnit(MG)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .build();
    private final ProductComponentModel product3ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_3)
            .productName(WONDER_DRUG_3)
            .formulation(TABLET)
            .concentration("75")
            .concentrationUnit(MG)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .build();
    private final ProductComponentModel product4ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_4)
            .productName(WONDER_DRUG_4)
            .formulation(TABLET)
            .concentration("75")
            .concentrationUnit(MG)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .build();
    private final ProductComponentModel product5ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_5)
            .productName(WONDER_DRUG_5)
            .formulation(TABLET)
            .concentration("75")
            .concentrationUnit(MG)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .build();
    private final ProductComponentModel product6ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_1)
            .productName(WONDER_DRUG_1)
            .formulation(FormulationSnowflake.COATED_TABLET.getLabelLocalized())
            .concentration("100")
            .concentrationUnit(ML)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .licenseCountryRegion(UNITED_STATES.getCountry())
            .build();
    private final ProductComponentModel product7ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_2)
            .productName(WONDER_DRUG_2)
            .formulation(FormulationSnowflake.COATED_TABLET.getLabelLocalized())
            .concentration("100")
            .concentrationUnit(MG)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .licenseCountryRegion(UNITED_STATES.getCountry())
            .build();
    private final ProductComponentModel product8ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_3)
            .productName(WONDER_DRUG_3)
            .formulation(FormulationSnowflake.COATED_TABLET.getLabelLocalized())
            .concentration("75")
            .concentrationUnit(MG)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .licenseCountryRegion(UNITED_STATES.getCountry())
            .build();

    private final ProductComponentModel product9ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_4)
            .productName(WONDER_DRUG_42)
            .formulation(TABLET)
            .concentration("75")
            .concentrationUnit(MG)
            .licenseCodeType(NDA)
            .licenseNumber(NDA_WD1274)
            .licenseCountryRegion(UNITED_STATES.getCountry())
            .build();

    private final ProductComponentModel product10ModelForCase = ProductComponentModel.builder()
            .productNameAsReported(WONDER_DRUG_5)
            .productName(WONDER_DRUG_52)
            .formulation(TABLET)
            .concentration("75")
            .concentrationUnit(MG)
            .licenseCountryRegion(UNITED_STATES.getCountry())
            .build();

    String productNameFieldLabel;
    String formulationFieldLabel;
    String concentrationFieldLabel;
    String concentrationUnitFieldLabel;
    String licenseCodeTypeFieldLabel;
    String licenseNumberFieldLabel;
    String licenseCountryRegionFieldLabel;
    List<String> productUnmatchedFields;
    List<String> productNewFields;
    List<String> product5NewFields;
    List<String> product5NewFieldsReport;
    List<String> licenseCountryRegionField;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174509_VerifyDrugsAreGettingMatchedAsPerMatchingCriteriaRule() {

        productNameFieldLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        formulationFieldLabel = UiSheetLabelsFromSnowflake_D_L.FORMULATION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        concentrationFieldLabel = UiSheetLabelsFromSnowflake_A_C.CONCENTRATION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        concentrationUnitFieldLabel = UiSheetLabelsFromSnowflake_A_C.CONCENTRATION_UNIT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel();
        licenseCodeTypeFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_CODE_TYPE__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseNumberFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_NUMBER__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseCountryRegionFieldLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_COUNTRY_REGION__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();

        productUnmatchedFields = List.of(productNameFieldLabel,
                formulationFieldLabel,
                concentrationFieldLabel,
                concentrationUnitFieldLabel,
                licenseCodeTypeFieldLabel,
                licenseNumberFieldLabel);

        productNewFields = List.of(productNameFieldLabel,
                formulationFieldLabel,
                concentrationFieldLabel,
                concentrationUnitFieldLabel,
                licenseCodeTypeFieldLabel,
                licenseNumberFieldLabel,
                licenseCountryRegionFieldLabel);

        product5NewFields = List.of(productNameFieldLabel,
                formulationFieldLabel,
                concentrationFieldLabel,
                concentrationUnitFieldLabel,
                licenseCountryRegionFieldLabel);

        product5NewFieldsReport = List.of(productNameFieldLabel,
                formulationFieldLabel,
                concentrationFieldLabel,
                concentrationUnitFieldLabel);

        licenseCountryRegionField = List.of(licenseCountryRegionFieldLabel);
    }

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-174509-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-174509-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-174509-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-174509-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174509")})
    @Description("Full IVP | FCCM | Active Merge | Un-Matching Criteria | Product -> Drug | Drugs are getting matched as per matching criteria rule")
    @Test(groups = {"ELEM-174509", "Formal", "Regression", "English", "V8.2"})
    public void ELEM_174509_VerifyDrugsAreGettingMatchedAsPerMatchingCriteriaRule() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName1, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName2, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName4, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName5, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName6, Section.PRODUCT.getValue(), productNewFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName7, Section.PRODUCT.getValue(), productNewFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName8, Section.PRODUCT.getValue(), productNewFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName9, Section.PRODUCT.getValue(), productNewFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName10, Section.PRODUCT.getValue(), product5NewFields)).trigger();

        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-174509", differenceReport.getName());

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber2)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber3)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber4)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber5)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber6)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber7)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber8)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, productUnmatchedFields, rowNumber9)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, licenseCountryRegionField, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, licenseCountryRegionField, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, licenseCountryRegionField, rowNumber3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, licenseCountryRegionField, rowNumber4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, licenseCountryRegionField, rowNumber5)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeDifferenceReportFeature(differenceReport, product5NewFieldsReport, rowNumber10)).trigger();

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
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName3, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName4, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyUnmatchedFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName5, Section.PRODUCT.getValue(), productUnmatchedFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName6, Section.PRODUCT.getValue(), productNewFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName7, Section.PRODUCT.getValue(), productNewFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName8, Section.PRODUCT.getValue(), productNewFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName9, Section.PRODUCT.getValue(), productNewFields)).trigger();
        add(new VerifyNewFieldsLabelsAreDisplayedFeature(Section.PRODUCT, productName10, Section.PRODUCT.getValue(), product5NewFields)).trigger();

        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();

        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName1, productUnmatchedFields)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName2, productUnmatchedFields)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName3, productUnmatchedFields)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName4, productUnmatchedFields)).trigger();
        add(new VerifyToggleIsDisabledForFieldsFeature(Section.PRODUCT, productName5, productUnmatchedFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName6, productNewFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName7, productNewFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName8, productNewFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName9, productNewFields)).trigger();
        add(new VerifyToggleIsEnabledForFieldsFeature(Section.PRODUCT, productName10, product5NewFields)).trigger();

        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();

        add(new ClickOnViewAllFeature(Section.PRODUCTS.getValue())).trigger();

        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product1ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameFieldLabel, product1ModelForCase.getProductName())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product1ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, formulationFieldLabel, product1ModelForCase.getFormulation())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product1ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, concentrationFieldLabel, product1ModelForCase.getConcentration())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product1ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, concentrationUnitFieldLabel, product1ModelForCase.getConcentrationUnit())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product1ModelForCase.getProductNameAsReported(), rowNumber1, ADDITIONAL_INFORMATION, licenseCodeTypeFieldLabel, product1ModelForCase.getLicenseCodeType())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product1ModelForCase.getProductNameAsReported(), rowNumber1, ADDITIONAL_INFORMATION, licenseNumberFieldLabel, product1ModelForCase.getLicenseNumber())).trigger();

        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product2ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameFieldLabel, product2ModelForCase.getProductName())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product2ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, formulationFieldLabel, product2ModelForCase.getFormulation())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product2ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, concentrationFieldLabel, product2ModelForCase.getConcentration())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product2ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, concentrationUnitFieldLabel, product2ModelForCase.getConcentrationUnit())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product2ModelForCase.getProductNameAsReported(), rowNumber1, ADDITIONAL_INFORMATION, licenseCodeTypeFieldLabel, product2ModelForCase.getLicenseCodeType())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product2ModelForCase.getProductNameAsReported(), rowNumber1, ADDITIONAL_INFORMATION, licenseNumberFieldLabel, product2ModelForCase.getLicenseNumber())).trigger();

        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product3ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameFieldLabel, product3ModelForCase.getProductName())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product3ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, formulationFieldLabel, product3ModelForCase.getFormulation())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product3ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, concentrationFieldLabel, product3ModelForCase.getConcentration())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product3ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, concentrationUnitFieldLabel, product3ModelForCase.getConcentrationUnit())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product3ModelForCase.getProductNameAsReported(), rowNumber1, ADDITIONAL_INFORMATION, licenseCodeTypeFieldLabel, product3ModelForCase.getLicenseCodeType())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product3ModelForCase.getProductNameAsReported(), rowNumber1, ADDITIONAL_INFORMATION, licenseNumberFieldLabel, product3ModelForCase.getLicenseNumber())).trigger();

        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product4ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameFieldLabel, product4ModelForCase.getProductName())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product4ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, formulationFieldLabel, product4ModelForCase.getFormulation())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product4ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, concentrationFieldLabel, product4ModelForCase.getConcentration())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product4ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, concentrationUnitFieldLabel, product4ModelForCase.getConcentrationUnit())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product4ModelForCase.getProductNameAsReported(), rowNumber1, ADDITIONAL_INFORMATION, licenseCodeTypeFieldLabel, product4ModelForCase.getLicenseCodeType())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product4ModelForCase.getProductNameAsReported(), rowNumber1, ADDITIONAL_INFORMATION, licenseNumberFieldLabel, product4ModelForCase.getLicenseNumber())).trigger();

        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product5ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, productNameFieldLabel, product5ModelForCase.getProductName())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product5ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, formulationFieldLabel, product5ModelForCase.getFormulation())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product5ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, concentrationFieldLabel, product5ModelForCase.getConcentration())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product5ModelForCase.getProductNameAsReported(), rowNumber1, PRODUCT_INFORMATION, concentrationUnitFieldLabel, product5ModelForCase.getConcentrationUnit())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product5ModelForCase.getProductNameAsReported(), rowNumber1, ADDITIONAL_INFORMATION, licenseCodeTypeFieldLabel, product5ModelForCase.getLicenseCodeType())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product5ModelForCase.getProductNameAsReported(), rowNumber1, ADDITIONAL_INFORMATION, licenseNumberFieldLabel, product5ModelForCase.getLicenseNumber())).trigger();

        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product6ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, productNameFieldLabel, product6ModelForCase.getProductName())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product6ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, formulationFieldLabel, product6ModelForCase.getFormulation())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product6ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, concentrationFieldLabel, product6ModelForCase.getConcentration())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product6ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, concentrationUnitFieldLabel, product6ModelForCase.getConcentrationUnit())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product6ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseCodeTypeFieldLabel, product6ModelForCase.getLicenseCodeType())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product6ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseNumberFieldLabel, product6ModelForCase.getLicenseNumber())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product6ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseCountryRegionFieldLabel, product6ModelForCase.getLicenseCountryRegion())).trigger();

        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product7ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, productNameFieldLabel, product7ModelForCase.getProductName())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product7ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, formulationFieldLabel, product7ModelForCase.getFormulation())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product7ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, concentrationFieldLabel, product7ModelForCase.getConcentration())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product7ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, concentrationUnitFieldLabel, product7ModelForCase.getConcentrationUnit())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product7ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseCodeTypeFieldLabel, product7ModelForCase.getLicenseCodeType())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product7ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseNumberFieldLabel, product7ModelForCase.getLicenseNumber())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product7ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseCountryRegionFieldLabel, product7ModelForCase.getLicenseCountryRegion())).trigger();

        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product8ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, productNameFieldLabel, product8ModelForCase.getProductName())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product8ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, formulationFieldLabel, product8ModelForCase.getFormulation())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product8ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, concentrationFieldLabel, product8ModelForCase.getConcentration())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product8ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, concentrationUnitFieldLabel, product8ModelForCase.getConcentrationUnit())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product8ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseCodeTypeFieldLabel, product8ModelForCase.getLicenseCodeType())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product8ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseNumberFieldLabel, product8ModelForCase.getLicenseNumber())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product8ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseCountryRegionFieldLabel, product8ModelForCase.getLicenseCountryRegion())).trigger();

        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product9ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, productNameFieldLabel, product9ModelForCase.getProductName())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product9ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, formulationFieldLabel, product9ModelForCase.getFormulation())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product9ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, concentrationFieldLabel, product9ModelForCase.getConcentration())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product9ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, concentrationUnitFieldLabel, product9ModelForCase.getConcentrationUnit())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product9ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseCodeTypeFieldLabel, product9ModelForCase.getLicenseCodeType())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product9ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseNumberFieldLabel, product9ModelForCase.getLicenseNumber())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product9ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseCountryRegionFieldLabel, product9ModelForCase.getLicenseCountryRegion())).trigger();

        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product10ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, productNameFieldLabel, product10ModelForCase.getProductName())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product10ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, formulationFieldLabel, product10ModelForCase.getFormulation())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product10ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, concentrationFieldLabel, product10ModelForCase.getConcentration())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product10ModelForCase.getProductNameAsReported(), rowNumber2, PRODUCT_INFORMATION, concentrationUnitFieldLabel, product10ModelForCase.getConcentrationUnit())).trigger();
        add(new VerifyProductFieldDisplayedOnUIWithTextUnderSectionFeature(product10ModelForCase.getProductNameAsReported(), rowNumber2, ADDITIONAL_INFORMATION, licenseCountryRegionFieldLabel, product10ModelForCase.getLicenseCountryRegion())).trigger();

        add(new CloseActiveSubtabInCPFeature()).trigger();

        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();

        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-174509", summaryReport.getName());

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber2)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber3)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber4)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber5)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber6)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber7)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber8)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, productUnmatchedFields, rowNumber9)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, licenseCountryRegionField, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, licenseCountryRegionField, rowNumber2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, licenseCountryRegionField, rowNumber3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, licenseCountryRegionField, rowNumber4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, licenseCountryRegionField, rowNumber5)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeSummaryReportFeature(summaryReport, product5NewFieldsReport, rowNumber10)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product6ModelForCase.getProductName(), productNameProduct6)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product6ModelForCase.getFormulation(), formulationProduct6)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, product6ModelForCase.getConcentration(), concentrationProduct6)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product6ModelForCase.getConcentrationUnit(), concentrationUnitProduct6)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product6ModelForCase.getLicenseCodeType(), licenseCodeTypeProduct6)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product6ModelForCase.getLicenseNumber(), licenseNumberProduct6)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product6ModelForCase.getLicenseCountryRegion(), licenseCountryRegionProduct6)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product7ModelForCase.getProductName(), productNameProduct7)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product7ModelForCase.getFormulation(), formulationProduct7)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, product7ModelForCase.getConcentration(), concentrationProduct7)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product7ModelForCase.getConcentrationUnit(), concentrationUnitProduct7)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product7ModelForCase.getLicenseCodeType(), licenseCodeTypeProduct7)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product7ModelForCase.getLicenseNumber(), licenseNumberProduct7)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product7ModelForCase.getLicenseCountryRegion(), licenseCountryRegionProduct7)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product8ModelForCase.getProductName(), productNameProduct8)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product8ModelForCase.getFormulation(), formulationProduct8)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, product8ModelForCase.getConcentration(), concentrationProduct8)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product8ModelForCase.getConcentrationUnit(), concentrationUnitProduct8)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product8ModelForCase.getLicenseCodeType(), licenseCodeTypeProduct8)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product8ModelForCase.getLicenseNumber(), licenseNumberProduct8)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product8ModelForCase.getLicenseCountryRegion(), licenseCountryRegionProduct8)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product9ModelForCase.getProductName(), productNameProduct9)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product9ModelForCase.getFormulation(), formulationProduct9)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, product9ModelForCase.getConcentration(), concentrationProduct9)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product9ModelForCase.getConcentrationUnit(), concentrationUnitProduct9)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product9ModelForCase.getLicenseCodeType(), licenseCodeTypeProduct9)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product9ModelForCase.getLicenseNumber(), licenseNumberProduct9)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product9ModelForCase.getLicenseCountryRegion(), licenseCountryRegionProduct9)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product10ModelForCase.getProductName(), productNameProduct10)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product10ModelForCase.getFormulation(), formulationProduct10)).trigger();
        add(new VerifyDeltaJSONContainsIntegerFieldValueFeature(deltaJsonResponse, product10ModelForCase.getConcentration(), concentrationProduct10)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product10ModelForCase.getConcentrationUnit(), concentrationUnitProduct10)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product10ModelForCase.getLicenseCountryRegion(), licenseCountryRegionProduct10)).trigger();
    }
}