package web.Chromium.fccm;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import data.sobjectfields.ProductFields;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import io.restassured.response.Response;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.io.File;

public class ELEM_175495_VerifyMatchingCriteriaOfEPAWithSameORDiffFieldsInCIOnly extends NoLoginWebTest {

    private String productNameLabel;
    private String modelNumberLabel;
    private String licenseCountryLabel;
    private String licenseNumberLabel;
    private String licenseCodeTypeLabel;
    private final String productName1 = "Product #1";
    private final String productName2 = "Product #2";
    private final String productName3 = "Product #3";
    private final String productName4 = "Product #4";
    private int record1 = 1;
    private int record2 = 2;
    private int record3 = 3;
    private int record4 = 4;
    private int columnIndex1 = 1;
    private final String licenseCountry1 = "csr_product[0].license_country.text_en";
    private final String licenseNumber1 = "csr_product[0].license_number";
    private final String licenseCodeType1 = "csr_product[0].license_number_type.code";
    private final String licenseCountry2 = "csr_product[1].license_country.text_en";
    private final String licenseCountry3 = "csr_product[2].license_country.text_en";
    private final String licenseCodeType3 = "csr_product[2].license_number_type.code";
    private final String licenseCountry4 = "csr_product[3].license_country.text_en";
    private final String licenseNumber4 = "csr_product[3].license_number";
    private final String licenseCodeType4 = "csr_product[3].license_number_type.code";
    private ProductComponentModel product1;
    private ProductComponentModel product2;
    private ProductComponentModel product3;
    private ProductComponentModel product4;
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private RefProductHierarchyModel refProductHierarchyModel01;
    private RefProductHierarchyModel refProductHierarchyModel02;
    private RefProductHierarchyModel refProductHierarchyModel03;
    private RefProductHierarchyModel refProductHierarchyModel04;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_175495() {
        productNameLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DEVICE_COSMETICS__PRODUCT_DETAILS.getLocalizedLabel();
        modelNumberLabel = UiSheetLabelsFromSnowflake_M_Z.MODEL_NUMBER__DEVICE__DEVICE_DETAILS.getLocalizedLabel();
        licenseCountryLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_COUNTRY_REGION__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseNumberLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_NUMBER__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseCodeTypeLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_CODE_TYPE__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();

        refProductHierarchyModel01 = RefProductSnowflake.WONDER_FLOSSER_PV_017LIC_0918.getProduct();
        product1 = ProductComponentModel.builder()
                .productName(refProductHierarchyModel01.getProductNameLocalized())
                .licenseCountryRegion(refProductHierarchyModel01.getCountryRegionResultsLocalized())
                .licenseNumber(refProductHierarchyModel01.getLicenseNumber())
                .licenseCodeType(refProductHierarchyModel01.getLicenseCodeTypeLocalized())
                .modelNumber("MD1234")
                .build();


        refProductHierarchyModel02 = RefProductSnowflake.WONDER_FLOSSER_PV_017LIC_002D_FR6.getProduct();
        product2 = ProductComponentModel.builder()
                .productName(refProductHierarchyModel02.getProductNameLocalized())
                .licenseCountryRegion(refProductHierarchyModel02.getCountryRegionResultsLocalized())
                .licenseNumber(refProductHierarchyModel02.getLicenseNumber())
                .licenseCodeType(refProductHierarchyModel02.getLicenseCodeTypeLocalized())
                .modelNumber("MD1234")
                .build();


        refProductHierarchyModel03 = RefProductSnowflake.PREFILLED_SYRINGE_PV_019LIC_SYRINGE1_EU6.getProduct();
        product3 = ProductComponentModel.builder()
                .productName(refProductHierarchyModel03.getProductNameLocalized())
                .licenseCountryRegion(refProductHierarchyModel03.getCountryRegionResultsLocalized())
                .licenseNumber(refProductHierarchyModel03.getLicenseNumber())
                .licenseCodeType(refProductHierarchyModel03.getLicenseCodeTypeLocalized())
                .modelNumber("ABC-1234567")
                .build();

        refProductHierarchyModel04 = RefProductSnowflake.PREFILLED_SYRINGE_PV_020LIC_SYRINGE26.getProduct();
        product4 = ProductComponentModel.builder()
                .productName(refProductHierarchyModel04.getProductNameLocalized())
                .licenseCountryRegion(refProductHierarchyModel04.getCountryRegionResultsLocalized())
                .licenseNumber(refProductHierarchyModel04.getLicenseNumber())
                .licenseCodeType(refProductHierarchyModel04.getLicenseCodeTypeLocalized())
                .modelNumber("ABC-1234567")
                .build();


        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-175495-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-175495-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-175495-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-175495-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        }

    @TmsLinks({@TmsLink("ELEM-175495")})
    @Description("CI Only | FCCM | Matching Criteria | Product -> Device | Device are getting matched as per matching criteria rule")
    @Test(groups = {"ELEM-175495","Sanity","Formal", "Regression", "V8.2", "English", "Chromium"})
    public void ELEM_175495_VerifyMatchingCriteriaOfEPAWithEmptyORDiffFields() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();

        // -----PRODUCTS
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, productNameLabel, product1.getProductName(), product1.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, modelNumberLabel, product1.getModelNumber(), product1.getModelNumber())).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseCountryLabel, product1.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseNumberLabel, product1.getLicenseNumber(), product1.getLicenseNumber())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseCodeTypeLabel, product1.getLicenseCodeType(), product1.getLicenseCodeType())).trigger();

        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, productNameLabel, product2.getProductName(), product2.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, modelNumberLabel, product2.getModelNumber(), product2.getModelNumber())).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseCountryLabel, product2.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseNumberLabel, product2.getLicenseNumber(), columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseNumberLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseCodeTypeLabel, product2.getLicenseCodeType(), columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseCodeTypeLabel, StringUtils.EMPTY, columnIndex1)).trigger();

        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, productNameLabel, product3.getProductName(), product3.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, modelNumberLabel, product3.getModelNumber(), product3.getModelNumber())).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCountryLabel, product3.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseNumberLabel, product3.getLicenseNumber(), product3.getLicenseNumber())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCodeTypeLabel, product3.getLicenseCodeType(), columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCodeTypeLabel, StringUtils.EMPTY, columnIndex1)).trigger();

        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, productNameLabel, product4.getProductName(), product4.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, modelNumberLabel, product4.getModelNumber(), product4.getModelNumber())).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, licenseCountryLabel, product4.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, licenseNumberLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, licenseNumberLabel, product4.getLicenseNumber(), columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, licenseCodeTypeLabel, product4.getLicenseCodeType(), columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, licenseCodeTypeLabel, StringUtils.EMPTY, columnIndex1)).trigger();

        //DIFFERENCE Report
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-175495", differenceReport.getName());

        //product 1
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, record1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, modelNumberLabel, record1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseNumberLabel, record1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCodeTypeLabel, record1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCountryLabel, record1)).trigger();

        //product 2
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, record2)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, modelNumberLabel, record2)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseNumberLabel, record2)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCodeTypeLabel, record2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCountryLabel, record2)).trigger();

        //product 3
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, record3)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, modelNumberLabel, record3)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseNumberLabel, record3)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCodeTypeLabel, record3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCountryLabel, record3)).trigger();

        //product 4
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, record4)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, modelNumberLabel, record4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseNumberLabel, record4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCodeTypeLabel, record4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCountryLabel, record4)).trigger();

        // MERGE
        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName2)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(ProductFields.LICENSE_NUMBER.getLabel())).trigger();
        add(new ClickOnToggleButtonForFieldFeature(ProductFields.LICENSE_NUMBER.getLabel())).trigger();
        add(new VerifyToggleButtonSelectedForFieldFeature(ProductFields.LICENSE_NUMBER.getLabel())).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(licenseCodeTypeLabel)).trigger();
        add(new ClickOnToggleButtonForFieldFeature(licenseCodeTypeLabel)).trigger();
        add(new VerifyToggleButtonSelectedForFieldFeature(licenseCodeTypeLabel)).trigger();

        add(new SelectRecordWithNameOnCaseCompareFeature(productName3)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(licenseCodeTypeLabel)).trigger();
        add(new ClickOnToggleButtonForFieldFeature(licenseCodeTypeLabel)).trigger();
        add(new VerifyToggleButtonSelectedForFieldFeature(licenseCodeTypeLabel)).trigger();

        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4.getLicenseCountryRegion(), licenseCountry1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4.getLicenseNumber(), licenseNumber1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4.getLicenseCodeType(), licenseCodeType1)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product1.getLicenseCountryRegion(), licenseCountry2)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product3.getLicenseCountryRegion(), licenseCountry3)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, StringUtils.EMPTY, licenseCodeType3)).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2.getLicenseCountryRegion(), licenseCountry4)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, StringUtils.EMPTY, licenseNumber4)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, StringUtils.EMPTY, licenseCodeType4)).trigger();
    }
}