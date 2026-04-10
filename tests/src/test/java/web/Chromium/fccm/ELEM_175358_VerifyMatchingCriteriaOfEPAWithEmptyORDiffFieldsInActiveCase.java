package web.Chromium.fccm;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import groovy.lang.IntRange;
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

public class ELEM_175358_VerifyMatchingCriteriaOfEPAWithEmptyORDiffFieldsInActiveCase extends NoLoginWebTest {

    private String productNameLabel;
    private String licenseCountryLabel;
    private final String eventName1 = "Event #1";
    private int columnIndex1 = 1;

    private final ProductComponentModel product1 = ProductComponentModel.builder()
            .productName(ProductEncodingTerms.PARACETAMOL)
            .productNameAsReported(ProductEncodingTerms.PARACETAMOL)
            .licenseCountryRegion(CountrySnowflake.CA.getLabelLocalized())
            .build();

    private final ProductComponentModel product2 = ProductComponentModel.builder()
            .productName(ProductEncodingTerms.WONDER_VACC)
            .productNameAsReported(ProductEncodingTerms.WONDER_VACCINE)
            .licenseCountryRegion(CountrySnowflake.US.getLabelLocalized())
            .build();

    private final ProductComponentModel product3Case = ProductComponentModel.builder()
            .productName(ProductEncodingTerms.WONDER_DRUG_TEST)
            .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_TEST)
            .build();
    private final ProductComponentModel product3Intake = ProductComponentModel.builder()
            .productName(ProductEncodingTerms.WONDER_DRUG)
            .productNameAsReported(ProductEncodingTerms.WONDER_DRUG)
            .licenseCountryRegion(UIStrings.WORLD)
            .build();
    private final ProductComponentModel product4 = ProductComponentModel.builder()
            .productName(ProductEncodingTerms.PREFILLED_SYRINGE)
            .productNameAsReported(ProductEncodingTerms.PREFILLED_SYRINGE)
            .licenseCountryRegion(CountrySnowflake.US.getLabelLocalized())
            .build();

    private final ProductComponentModel product5 = ProductComponentModel.builder()
            .productName(ProductEncodingTerms.ALCOHOL_PAD)
            .productNameAsReported(ProductEncodingTerms.ALCOHOL_PAD)
            .licenseCountryRegion(CountrySnowflake.US.getLabelLocalized())
            .build();

    private final ProductComponentModel product6 = ProductComponentModel.builder()
            .productName(ProductEncodingTerms.CREAM)
            .productNameAsReported(ProductEncodingTerms.CREAM)
            .licenseCountryRegion(CountrySnowflake.US.getLabelLocalized())
            .build();

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-175358-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-175358-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-175358-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-175358-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_175358() {
        productNameLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DEVICE_COSMETICS__PRODUCT_DETAILS.getLocalizedLabel();
        licenseCountryLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_COUNTRY_REGION__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
    }

    @TmsLinks({@TmsLink("ELEM-175358")})
    @Description("Full IVP | FCCM | In-Active | Combination | Verify the Matching criteria of EPA when License Country, Code, Type is empty and Different between the intake and case.")
    @Test(groups = {"ELEM-175358", "Formal", "V8.2", "English", "Chromium"})
    public void ELEM_175358_VerifyMatchingCriteriaOfEPAWithEmptyORDiffFields1() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        //-----EVENT
        add(new VerifyMatchedGreySectionForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventName1)).trigger();

        // -----PRODUCTS
        new IntRange(1, 3).forEach(id -> {
            add(new VerifyUnmatchedRedSectionForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(id))).trigger();
        });

        new IntRange(4, 6).forEach(id -> {
            add(new VerifyNewGreenSectionForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(id))).trigger();
        });

        //Case products
        verifyUnmatchedProductOnCaseCompare(Section.PRODUCT, getProductRecordItemByIndex(1), product1);
        verifyUnmatchedProductOnCaseCompare(Section.PRODUCT, getProductRecordItemByIndex(2), product2);
        verifyUnmatchedProductOnCaseCompare(Section.PRODUCT, getProductRecordItemByIndex(3), product3Case);

        //Intake products

        verifyNewProductOnCaseCompare(Section.PRODUCT, getProductRecordItemByIndex(4), product1);
        verifyNewProductOnCaseCompare(Section.PRODUCT, getProductRecordItemByIndex(5), product2);
        verifyNewProductOnCaseCompare(Section.PRODUCT, getProductRecordItemByIndex(6), product3Intake);

        // -----EPA
        new IntRange(1, 3).forEach(id -> {
            add(new VerifyMatchedGreySectionForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), getEPARecordItemByIndex(id))).trigger();
        });

        new IntRange(4, 6).forEach(id -> {
            add(new VerifyUnmatchedRedSectionForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), getEPARecordItemByIndex(id))).trigger();
        });

        new IntRange(7, 9).forEach(id -> {
            add(new VerifyNewGreenSectionForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), getEPARecordItemByIndex(id))).trigger();
        });

//        Child products

        verifyMatchedProductOnCaseCompare(Section.EVENT_PRODUCT_ASSESSMENT, getEPARecordItemByIndex(1), product4);
        verifyMatchedProductOnCaseCompare(Section.EVENT_PRODUCT_ASSESSMENT, getEPARecordItemByIndex(2), product5);
        verifyMatchedProductOnCaseCompare(Section.EVENT_PRODUCT_ASSESSMENT, getEPARecordItemByIndex(3), product6);

//        Case products
        verifyUnmatchedProductOnCaseCompare(Section.EVENT_PRODUCT_ASSESSMENT, getEPARecordItemByIndex(4), product1);
        verifyUnmatchedProductOnCaseCompare(Section.EVENT_PRODUCT_ASSESSMENT, getEPARecordItemByIndex(5), product2);
        verifyUnmatchedProductOnCaseCompare(Section.EVENT_PRODUCT_ASSESSMENT, getEPARecordItemByIndex(6), product3Case);

//        Intake products
        verifyNewProductOnCaseCompare(Section.EVENT_PRODUCT_ASSESSMENT, getEPARecordItemByIndex(7), product1);
        verifyNewProductOnCaseCompare(Section.EVENT_PRODUCT_ASSESSMENT, getEPARecordItemByIndex(8), product2);
        verifyNewProductOnCaseCompare(Section.EVENT_PRODUCT_ASSESSMENT, getEPARecordItemByIndex(9), product3Intake);

        //DIFFERENCE Report
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-175358", differenceReport.getName());


        //products

        //case products and constituents
        new IntRange(1, 6).forEach(id -> {
            add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, id)).trigger();
        });
        //intake products and constituents
        new IntRange(7, 12).forEach(id -> {
            add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, id)).trigger();
        });

        //EPA

        //child products
        new IntRange(13, 15).forEach(id -> {
            add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, id)).trigger();
        });
        //case products
        new IntRange(16, 18).forEach(id -> {
            add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, id)).trigger();
        });
        //intake products
        new IntRange(19, 21).forEach(id -> {
            add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productNameLabel, id)).trigger();
        });

        // MERGE
        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();

        //SUMMARY Report
        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();
        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-175358", summaryReport.getName());

        //products
        new IntRange(1, 6).forEach(id -> {
            add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, UIStrings.C, id)).trigger();
        });
        new IntRange(7, 12).forEach(id -> {
            add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, UIStrings.I, id)).trigger();
        });

        //epa
        new IntRange(13, 15).forEach(id -> {
            add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, id)).trigger();
        });
        new IntRange(16, 18).forEach(id -> {
            add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, UIStrings.C, id)).trigger();
        });
        new IntRange(19, 21).forEach(id -> {
            add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, UIStrings.I, id)).trigger();
        });

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2.getProductName(), getProductNamePathByIndex(0))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product1.getProductName(), getProductNamePathByIndex(1))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product3Intake.getProductName(), getProductNamePathByIndex(2))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product5.getProductName(), getProductNamePathByIndex(3))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product4.getProductName(), getProductNamePathByIndex(4))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product6.getProductName(), getProductNamePathByIndex(5))).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product1.getProductNameAsReported(), getEPANamePathByIndex(2))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product2.getProductNameAsReported(), getEPANamePathByIndex(1))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, product3Intake.getProductNameAsReported(), getEPANamePathByIndex(0))).trigger();
    }

    private void verifyMatchedProductOnCaseCompare(Section section, String recordNumber, ProductComponentModel product) {
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(section.getValue(), recordNumber, productNameLabel, product.getProductName())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(section.getValue(), recordNumber, licenseCountryLabel, product.getLicenseCountryRegion())).trigger();
    }

    private void verifyUnmatchedProductOnCaseCompare(Section section, String recordNumber, ProductComponentModel product) {
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(section.getValue(), recordNumber, productNameLabel, product.getProductName(), columnIndex1)).trigger();
    }

    private void verifyNewProductOnCaseCompare(Section section, String recordNumber, ProductComponentModel product) {
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(section.getValue(), recordNumber, productNameLabel, product.getProductName(), columnIndex1)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(section.getValue(), recordNumber, licenseCountryLabel, product.getLicenseCountryRegion(), columnIndex1)).trigger();
    }

    private String getProductNamePathByIndex(int index) {
        return "csr_product[" + index + "].product_name.text_en";
    }

    private String getEPANamePathByIndex(int index) {
        return "csr_prod_reaction[" + index + "].product_name_as_reported.text_en";
    }

    private String getProductRecordItemByIndex(int index) {
        return "Product #" + index;
    }

    private String getEPARecordItemByIndex(int index) {
        return "Event - Product Assessment #" + index;
    }
}