package web.Chromium.fccm;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CountrySnowflake;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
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
import web.salesforce.NoLoginWebTest;

import java.io.File;

public class ELEM_175194_VerifyMatchingCriteriaOfEPAWithLicenceCountryAndCodeTypeDiffActiveCase extends NoLoginWebTest {

    private String productNameLabel;
    private String licenseCountryLabel;
    private int record1 = 1;
    private int record2 = 2;
    private int record3 = 3;
    private int record4 = 4;
    private final String eventName1 = "Event #1";

    private int columnIndex1 = 1;

    private final static Character C = 'C';
    private final static Character I = 'I';
    private final String productName1 = ProductEncodingTerms.WONDER_DRUG_US;
    private final String productNameAsReported1 = ProductEncodingTerms.IVP_TEST_PRODUCT_1__WITH_PERCENT;
    private final String productName2 = ProductEncodingTerms.COVISHIELD;
    private final String productNameAsReported2 = ProductEncodingTerms.VAXZEVRIA;
    private final String productName3 = ProductEncodingTerms.A_DIPINE;
    private final String productNameAsReported3 = ProductEncodingTerms.A_DIPINE_BR_DRUG_2;
    private final String productName4 = ProductEncodingTerms.WONDER_DEVICE_BE_TEST;
    private final String productNameAsReported4 = ProductEncodingTerms.SPUTNIK_LIGHT;
    private final String productName5 = ProductEncodingTerms.FRESH_AND_MINTY_TOOTHPASTE;
    private final String productName6 = ProductEncodingTerms.MR_VACCINE;
    private final String diffLicenseCountry = UIStrings.EUROPE;
    private final String sameLicenseCountry = CountrySnowflake.US.getLabelLocalized();

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-175194-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-175194-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-175194-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-175194-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_175194() {
        productNameLabel = UiSheetLabelsFromSnowflake_M_Z.PRODUCT_NAME__DEVICE_COSMETICS__PRODUCT_DETAILS.getLocalizedLabel();
        licenseCountryLabel = UiSheetLabelsFromSnowflake_D_L.LICENSE_COUNTRY_REGION__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();
    }

    @TmsLinks({@TmsLink("ELEM-175194")})
    @Description("Full IVP | FCCM | Active | Drug, Vaccine | Verify the Matching criteria of EPA when License Country, Code, Type is different between the intake and case.")
    @Test(groups = {"ELEM-175194", "Formal", "V8.2", "English", "Chromium"})
    public void ELEM_175194_VerifyMatchingCriteriaOfEPAWithEmptyORDiffFields() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(getIntakeModel().getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).trigger();

        //-----EVENT
        add(new VerifyMatchedGreySectionForCaseAndIntakeOnCaseCompareFeature(Section.EVENT.getValue(), eventName1)).trigger();

        // -----PRODUCTS
        new IntRange(1, 6).forEach(id -> {
            add(new VerifyUnmatchedRedSectionForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(id))).trigger();
        });

        new IntRange(7, 12).forEach(id -> {
            add(new VerifyNewGreenSectionForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(id))).trigger();
        });

        //---------
        //Case products
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(1), licenseCountryLabel, diffLicenseCountry, columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(2), licenseCountryLabel, diffLicenseCountry, columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(3), licenseCountryLabel, sameLicenseCountry, columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(4), licenseCountryLabel, sameLicenseCountry, columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(5), licenseCountryLabel, sameLicenseCountry, columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(6), licenseCountryLabel, sameLicenseCountry, columnIndex1)).trigger();

        //Intake products
        new IntRange(7, 12).forEach(id -> {
            add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(id), licenseCountryLabel, sameLicenseCountry, columnIndex1)).trigger();
        });

        //-----EPA
        new IntRange(1, 4).forEach(id -> {
            add(new VerifyUnmatchedRedSectionForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), getEPARecordItemByIndex(id))).trigger();
        });

        new IntRange(5, 8).forEach(id -> {
            add(new VerifyNewGreenSectionForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), getEPARecordItemByIndex(id))).trigger();
        });

        // DIFFERENCE Report
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-175194", differenceReport.getName());

        //products
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName1, record1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName2, record1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName3, record1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName4, record1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName5, record1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName6, record1)).trigger();

        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName1, record2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName2, record2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName3, record2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName4, record2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName5, record2)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName6, record2)).trigger();

        //epa

        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName1, record3)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName2, record3)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName3, record3)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName4, record3)).trigger();

        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName1, record4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName2, record4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName3, record4)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, productName4, record4)).trigger();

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
        new IntRange(1, 6).forEach(id -> {
            add(new VerifyUnmatchedRedSectionForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(id))).trigger();
        });

        new IntRange(7, 12).forEach(id -> {
            add(new VerifyNewGreenSectionForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(id))).trigger();
        });

        //---------
        //Case products
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(1), licenseCountryLabel, diffLicenseCountry, columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(2), licenseCountryLabel, diffLicenseCountry, columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(3), licenseCountryLabel, sameLicenseCountry, columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(4), licenseCountryLabel, sameLicenseCountry, columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(5), licenseCountryLabel, sameLicenseCountry, columnIndex1)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(6), licenseCountryLabel, sameLicenseCountry, columnIndex1)).trigger();

        //Intake products
        new IntRange(7, 12).forEach(id -> {
            add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), getProductRecordItemByIndex(id), licenseCountryLabel, sameLicenseCountry, columnIndex1)).trigger();
        });

        //-----EPA
        new IntRange(1, 4).forEach(id -> {
            add(new VerifyUnmatchedRedSectionForCaseAndIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), getEPARecordItemByIndex(id))).trigger();
        });

        new IntRange(5, 8).forEach(id -> {
            add(new VerifyNewGreenSectionForCaseOrIntakeOnCaseCompareFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue(), getEPARecordItemByIndex(id))).trigger();
        });
        // MERGE
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();

        //SUMMARY Report
        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();
        File summaryReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-175194", summaryReport.getName());

        //products
        new IntRange(1, 6).forEach(id -> {
            add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, C, id)).trigger();
        });
        new IntRange(7, 12).forEach(id -> {
            add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, I, id)).trigger();
        });

        //epa
        new IntRange(13, 16).forEach(id -> {
            add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, C, id)).trigger();
        });
        new IntRange(17, 20).forEach(id -> {
            add(new VerifyNewFieldsGreenForCaseAndIntakeOnSummaryReportFeature(summaryReport, productNameLabel, I, id)).trigger();
        });

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(getIntakeModel().getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + getIntakeModel().getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, productName1, getProductNamePathByIndex(5))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, productName2, getProductNamePathByIndex(1))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, productName3, getProductNamePathByIndex(0))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, productName4, getProductNamePathByIndex(3))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, productName5, getProductNamePathByIndex(4))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, productName6, getProductNamePathByIndex(2))).trigger();

        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, productNameAsReported1, getEPANamePathByIndex(3))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, productNameAsReported2, getEPANamePathByIndex(2))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, productNameAsReported3, getEPANamePathByIndex(1))).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, productNameAsReported4, getEPANamePathByIndex(0))).trigger();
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