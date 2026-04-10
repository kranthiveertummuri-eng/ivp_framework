package web.Chromium.fccm;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import data.sobjectfields.ProductFields;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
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
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.io.File;

public class ELEM_175294_VerifyMatchingCriteriaOfEPAWithEmptyORDiffFieldsActiveCase extends NoLoginWebTest {

    private String productNameLabel;
    private String modelNumberLabel;
    private String licenseCountryLabel;
    private String licenseNumberLabel;
    private String licenseCodeTypeLabel;

    private final String eventName1 = "Event #1";
    private final String productName1 = "Product #1";
    private final String productName2 = "Product #2";
    private final String productName3 = "Product #3";
    private final String epaName1 = "Event - Product Assessment #1";
    private final String epaName2 = "Event - Product Assessment #2";
    private final String epaName3 = "Event - Product Assessment #3";
    private int record1 = 1;
    private int record2 = 2;
    private int record3 = 3;
    private int record4 = 4;
    private int record5 = 5;
    private int record6 = 6;
    private int columnIndex1 = 1;
    private int columnIndex2 = 2;
    private final String licenseCountry1 = "csr_product[0].license_country.text_en";
    private final String licenseCountry2 = "csr_product[1].license_country.text_en";
    private final String licenseCountry3 = "csr_product[2].license_country.text_en";
    private final String licenseNumberType = "csr_product[1].license_number_type.code";
    private final String licenseNumber = "csr_product[2].license_number";

    private final  static Character C = 'C';
    private final  static Character I = 'I';
    private final String caseProductLicenseNumber = "MKT DV_1";
    private final String caseProductLicenseCodeType = "PMA";
    private final ProductComponentModel product1 = ProductComponentModel.builder()
            .productName(ProductEncodingTerms.ALIROCUMAB_PREFILLED_PEN)
            .licenseCountryRegion(CountrySnowflake.US.getLabelLocalized())
            .licenseNumber("MKT DV")
            .licenseCodeType("NDA")
            .modelNumber("MOD WD-01")
            .build();

    private final ProductComponentModel product2 = ProductComponentModel.builder()
            .productName(ProductEncodingTerms.MENTHOL_METHYL_SALICYLATE)
            .licenseCountryRegion(UIStrings.WORLD)
            .licenseNumber("MKT DV")
            .licenseCodeType("NDA")
            .modelNumber("MOD WD-02")
            .build();

    private final ProductComponentModel product3 = ProductComponentModel.builder()
            .productName(ProductEncodingTerms.CABLIVI_VIAL_ADAPTER)
            .licenseCountryRegion(CountrySnowflake.US.getLabelLocalized())
            .licenseNumber("MKT DV")
            .licenseCodeType("NDA")
            .modelNumber("MOD WD-03")
            .build();

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-175294-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-175294-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-175294-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-175294-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_175294() {
        productNameLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DEVICE_COSMETICS__PRODUCT_DETAILS.getLocalizedLabel();
        modelNumberLabel = UiSheetLabelsFromSnowflake_M_Z.MODEL_NUMBER__DEVICE__DEVICE_DETAILS.getLocalizedLabel();
        licenseCountryLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_COUNTRY_REGION__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseNumberLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_NUMBER__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
        licenseCodeTypeLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_CODE_TYPE__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
    }

    @TmsLinks({@TmsLink("ELEM-175294")})
    @Description("Full IVP | FCCM | Active | Device | Verify the Matching criteria of EPA when License Country, Code, " +
            "Type is empty or different between the intake and case.")
    @Test(groups = {"ELEM-175294", "Formal", "V8.2", "English", "Chromium"})
    public void ELEM_175294_VerifyMatchingCriteriaOfEPAWithEmptyORDiffFields() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        //-----EVENT
        add(new VerifyMatchedGreySectionForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventName1)).trigger();

        // -----PRODUCTS
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseCountryLabel, product1.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, productNameLabel, product1.getProductName(), product1.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseNumberLabel, product1.getLicenseNumber(), product1.getLicenseNumber())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseCodeTypeLabel, product1.getLicenseCodeType(), product1.getLicenseCodeType())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, modelNumberLabel, product1.getModelNumber(), product1.getModelNumber())).trigger();

        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseCountryLabel, product2.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, productNameLabel, product2.getProductName(), product2.getProductName())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseNumberLabel, product2.getLicenseNumber(), columnIndex2)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseNumberLabel, caseProductLicenseNumber, columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseCodeTypeLabel, product2.getLicenseCodeType(), product2.getLicenseCodeType())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, modelNumberLabel, product2.getModelNumber(), product2.getModelNumber())).trigger();

        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCountryLabel, product3.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, productNameLabel, product3.getProductName(), product3.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseNumberLabel, product3.getLicenseNumber(), product3.getLicenseNumber())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCodeTypeLabel, product3.getLicenseCodeType(), columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCodeTypeLabel, caseProductLicenseCodeType, columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, modelNumberLabel, product3.getModelNumber(), product3.getModelNumber())).trigger();

        //-----EPA
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, licenseCountryLabel, product1.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, productNameLabel, product1.getProductName(), product1.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, licenseNumberLabel, product1.getLicenseNumber(), product1.getLicenseNumber())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, licenseCodeTypeLabel, product1.getLicenseCodeType(), product1.getLicenseCodeType())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, modelNumberLabel, product1.getModelNumber(), product1.getModelNumber())).trigger();

        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, licenseCountryLabel, product2.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, productNameLabel, product2.getProductName(), product2.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, licenseCodeTypeLabel, product2.getLicenseCodeType(), product2.getLicenseCodeType())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, licenseNumberLabel, product2.getLicenseNumber(), columnIndex2)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, licenseNumberLabel, caseProductLicenseNumber, columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, modelNumberLabel, product2.getModelNumber(), product2.getModelNumber())).trigger();

        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, licenseCountryLabel, product3.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, productNameLabel, product3.getProductName(), product3.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, licenseNumberLabel, product3.getLicenseNumber(), product2.getLicenseNumber())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, licenseCodeTypeLabel, product3.getLicenseCodeType(), columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, licenseCodeTypeLabel, caseProductLicenseCodeType, columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, modelNumberLabel, product3.getModelNumber(), product3.getModelNumber())).trigger();

        // DIFFERENCE Report
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-175294", differenceReport.getName());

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
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCodeTypeLabel, record2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCountryLabel, record2)).trigger();

        //product 3
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, record3)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, modelNumberLabel, record3)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseNumberLabel, record3)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCodeTypeLabel, record3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCountryLabel, record3)).trigger();

        //epa 1
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, record4)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, modelNumberLabel, record4)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseNumberLabel, record4)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCodeTypeLabel, record4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCountryLabel, record4)).trigger();

        //epa 2
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, record5)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, modelNumberLabel, record5)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseNumberLabel, record5)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCodeTypeLabel, record5)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCountryLabel, record5)).trigger();

        //epa 3
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, record6)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, modelNumberLabel, record6)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseNumberLabel, record6)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCodeTypeLabel, record6)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, licenseCountryLabel, record6)).trigger();


        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId())).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();

        //-----EVENT
        add(new VerifyMatchedGreySectionForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventName1)).trigger();

        // -----PRODUCTS
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseCountryLabel, product1.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, productNameLabel, product1.getProductName(), product1.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseNumberLabel, product1.getLicenseNumber(), product1.getLicenseNumber())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, licenseCodeTypeLabel, product1.getLicenseCodeType(), product1.getLicenseCodeType())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, modelNumberLabel, product1.getModelNumber(), product1.getModelNumber())).trigger();

        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseCountryLabel, product2.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, productNameLabel, product2.getProductName(), product2.getProductName())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseNumberLabel, product2.getLicenseNumber(), columnIndex2)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseNumberLabel, caseProductLicenseNumber, columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, licenseCodeTypeLabel, product2.getLicenseCodeType(), product2.getLicenseCodeType())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, modelNumberLabel, product2.getModelNumber(), product2.getModelNumber())).trigger();

        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCountryLabel, product3.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, productNameLabel, product3.getProductName(), product3.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseNumberLabel, product3.getLicenseNumber(), product3.getLicenseNumber())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCodeTypeLabel, product3.getLicenseCodeType(), columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, licenseCodeTypeLabel, caseProductLicenseCodeType, columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, modelNumberLabel, product3.getModelNumber(), product3.getModelNumber())).trigger();

        //-----EPA
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, licenseCountryLabel, product1.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, productNameLabel, product1.getProductName(), product1.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, licenseNumberLabel, product1.getLicenseNumber(), product1.getLicenseNumber())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, licenseCodeTypeLabel, product1.getLicenseCodeType(), product1.getLicenseCodeType())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName1, modelNumberLabel, product1.getModelNumber(), product1.getModelNumber())).trigger();

        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, licenseCountryLabel, product2.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, productNameLabel, product2.getProductName(), product2.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, licenseCodeTypeLabel, product2.getLicenseCodeType(), product2.getLicenseCodeType())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, licenseNumberLabel, product2.getLicenseNumber(), columnIndex2)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, licenseNumberLabel, caseProductLicenseNumber, columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName2, modelNumberLabel, product2.getModelNumber(), product2.getModelNumber())).trigger();

        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, licenseCountryLabel, StringUtils.EMPTY, columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, licenseCountryLabel, product3.getLicenseCountryRegion(), columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, productNameLabel, product3.getProductName(), product3.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, licenseNumberLabel, product3.getLicenseNumber(), product2.getLicenseNumber())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, licenseCodeTypeLabel, product3.getLicenseCodeType(), columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, licenseCodeTypeLabel, caseProductLicenseCodeType, columnIndex1)).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), epaName3, modelNumberLabel, product3.getModelNumber(), product3.getModelNumber())).trigger();

        // MERGE
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName2)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(ProductFields.LICENSE_NUMBER.getLabel())).trigger();
        add(new ClickOnToggleButtonForFieldFeature(ProductFields.LICENSE_NUMBER.getLabel())).trigger();

        add(new SelectRecordWithNameOnCaseCompareFeature(productName3)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(licenseCodeTypeLabel)).trigger();
        add(new ClickOnToggleButtonForFieldFeature(licenseCodeTypeLabel)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();

        //SUMMARY Report
        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();
        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-175294", summaryReport.getName());

        //product 1
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, record1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, modelNumberLabel, record1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseNumberLabel, record1)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCodeTypeLabel, record1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCountryLabel, I, record1)).trigger();

        //product 2
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, record2)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, modelNumberLabel, record2)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseNumberLabel, I, record2)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCodeTypeLabel, record2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCountryLabel, I, record2)).trigger();

        //product 3
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, record3)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, modelNumberLabel, record3)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseNumberLabel, record3)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCodeTypeLabel, I, record3)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCountryLabel, I, record3)).trigger();

        //epa 1
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, record4)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, modelNumberLabel, record4)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseNumberLabel, record4)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCodeTypeLabel, record4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCountryLabel, I, record4)).trigger();

        //epa 2
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, record5)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, modelNumberLabel, record5)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseNumberLabel, C, record5)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCodeTypeLabel, record5)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCountryLabel, I, record5)).trigger();

        //epa 3
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, record6)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, modelNumberLabel, record6)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseNumberLabel, record6)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCodeTypeLabel, C, record6)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, licenseCountryLabel, I, record6)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product1.getLicenseCountryRegion(), licenseCountry1)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2.getLicenseCountryRegion(), licenseCountry3)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product3.getLicenseCountryRegion(), licenseCountry2)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product3.getLicenseCodeType(), licenseNumberType)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2.getLicenseNumber(), licenseNumber)).trigger();
    }
}