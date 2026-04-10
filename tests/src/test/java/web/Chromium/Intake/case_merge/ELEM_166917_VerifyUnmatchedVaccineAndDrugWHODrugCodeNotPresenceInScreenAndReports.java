package web.Chromium.Intake.case_merge;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.differencereport.VerifyFieldLabelsNotDisplayedOnDifferenceOrSummaryReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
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
import static data.enums.caseintake.MarketedDevice.WONDER_FLOSSER;
import static data.enums.caseintake.ProductEncodingTerms.*;

public class ELEM_166917_VerifyUnmatchedVaccineAndDrugWHODrugCodeNotPresenceInScreenAndReports extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private String whoDrugCodeLabel;
    List<String> productExpectedFields;
    private String clinicalNameFieldValue = "WF-50";
    private String productName1 = Section.PRODUCT.getValue() + " #1";
    private String productName2 = Section.PRODUCT.getValue() + " #2";
    private String productName3 = Section.PRODUCT.getValue() + " #3";
    private String productName4 = Section.PRODUCT.getValue() + " #4";
    private String productInformation1 = UIStrings.PRODUCT_INFORMATION+ " #1";
    private String productInformation2 = UIStrings.PRODUCT_INFORMATION+ " #2";
    private String productInformation3 = UIStrings.PRODUCT_INFORMATION+ " #3";
    private String productInformation4 = UIStrings.PRODUCT_INFORMATION+ " #4";
    private final String product3Line1 = "13 valent pneumococcal polysaccharide ";
    private final String product0WHOCode = "csr_product[0].who_drug_code";
    private final String product1WHOCode = "csr_product[1].who_drug_code";
    private final String whoDrugCode = "004966.06.006";
    private int rowNumber1 = 1;
    private int rowNumber2 = 2;
    private int rowNumber3 = 3;
    private int rowNumber4 = 4;
    private List<String> sectionsToScroll;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166917() {

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-166917-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-166917-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-166917-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-166917-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        whoDrugCodeLabel = UiSheetLabelsFromSnowflake_M_Z.WHO_DRUG_CODE__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();

        productExpectedFields = List.of(whoDrugCodeLabel);

        sectionsToScroll = List.of(Section.PRODUCT.getValue());
}


    @TmsLinks({@TmsLink("ELEM-166917")})
    @Description("FCCM | CI Only | Inactive | Unmatched | Product Section | Verify the field is not available in Case Compare screen, Difference Report and Summary report but available in Delta JSON encoded via CPD browser.")
    @Test(groups = {"ELEM-166917", "Regression", "Formal", "V8.1"})
    public void ELEM_166917() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName1, PRODUCT_NAME, WONDER_VACCINE_WORLDWIDE, rowNumber1)).trigger();
        add(new VerifyIfFieldsLabelsAreNotDisplayedFeature(Section.PRODUCT, productName1, productExpectedFields)).trigger();
        add(new VerifyUnmatchedFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName2, PRODUCT_NAME, WONDER_DRUG, rowNumber1)).trigger();
        add(new VerifyIfFieldsLabelsAreNotDisplayedFeature(Section.PRODUCT, productName2, productExpectedFields)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName3, PRODUCT_NAME, VALENT_PNEUMOCOCCAL_POLYSACCHARIDE_CONJUGATE_VACCINE, rowNumber1)).trigger();
        add(new VerifyIfFieldsLabelsAreNotDisplayedFeature(Section.PRODUCT, productName3, productExpectedFields)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName4, PRODUCT_NAME, ARM, rowNumber1)).trigger();
        add(new VerifyIfFieldsLabelsAreNotDisplayedFeature(Section.PRODUCT, productName4, productExpectedFields)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-166917", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformation1, PRODUCT_NAME, WONDER_VACCINE_WORLDWIDE, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, PRODUCT_NAME, rowNumber1)).trigger();
        add(new VerifyFieldLabelsNotDisplayedOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productName1, productExpectedFields)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformation2, PRODUCT_NAME, WONDER_DRUG, rowNumber1)).trigger();
        add(new VerifyUnmatchedFieldsRedForCaseAndIntakeOnDifferenceReportFeature(differenceReport, PRODUCT_NAME, rowNumber2)).trigger();
        add(new VerifyFieldLabelsNotDisplayedOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productName2, productExpectedFields)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformation3, PRODUCT_NAME, product3Line1, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, PRODUCT_NAME, rowNumber3)).trigger();
        add(new VerifyFieldLabelsNotDisplayedOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productName3, productExpectedFields)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformation4, PRODUCT_NAME, ARM, rowNumber1)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, PRODUCT_NAME, rowNumber4)).trigger();
        add(new VerifyFieldLabelsNotDisplayedOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productName4, productExpectedFields)).trigger();
        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new VerifyIfFieldsLabelsAreNotDisplayedFeature(Section.PRODUCT, productName1, productExpectedFields)).trigger();
        add(new VerifyIfFieldsLabelsAreNotDisplayedFeature(Section.PRODUCT, productName2, productExpectedFields)).trigger();
        add(new VerifyIfFieldsLabelsAreNotDisplayedFeature(Section.PRODUCT, productName3, productExpectedFields)).trigger();
        add(new VerifyIfFieldsLabelsAreNotDisplayedFeature(Section.PRODUCT, productName4, productExpectedFields)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, whoDrugCode, product0WHOCode)).trigger();
        add(new VerifyDeltaJSONContainsFieldValueFeature(deltaJsonResponse, whoDrugCode, product1WHOCode)).trigger();
    }
}