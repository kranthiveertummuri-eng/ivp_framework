package web.Chromium.Intake.case_merge;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.GenderIdentificationPicklist;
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

import static data.constans.UIStrings.CLINICAL_NAME;
import static data.constans.UIStrings.PRODUCT_NAME;

public class ELEM_166919_VerifyMatchedDrugWHODrugCodeNotPresenceInScreenAndReports extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private String whoDrugCodeLabel;
    List<String> productExpectedFields;
    private String clinicalNameFieldValue = "WF-50";
    private String productName = Section.PRODUCT.getValue() + " #1";
    private String productInformation = UIStrings.PRODUCT_INFORMATION+ " #1";
    private final String productKey = "csr_product[0].who_drug_code";
    private int rowNumber1 = 1;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166919() {

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-166919-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-166919-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-166919-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-166919-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        whoDrugCodeLabel = UiSheetLabelsFromSnowflake_M_Z.WHO_DRUG_CODE__DRUG_DEVICE_VACCINE_COSMETIC__ADDITIONAL_INFORMATION.getLocalizedLabel();

        productExpectedFields = List.of(whoDrugCodeLabel);
    }


    @TmsLinks({@TmsLink("ELEM-166919")})
    @Description("FCCM | CI Only | Inactive | Matched | Product Section | Verify the field is not available in Case Compare screen, Difference Report, Summary report and Delta JSON encoded via CPD browser")
    @Test(groups = {"ELEM-166919", "Regression", "Formal", "V8.1"})
    public void ELEM_166919() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyIfFieldsLabelsAreNotDisplayedFeature(Section.PRODUCT, productName, productExpectedFields)).trigger();
        add(new VerifyNewFieldValuesForCaseOrIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productName, CLINICAL_NAME, clinicalNameFieldValue, rowNumber1)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();
        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-166919", differenceReport.getName());
        add(new VerifyFieldLabelsNotDisplayedOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productInformation, productExpectedFields)).trigger();
        add(new VerifyNewFieldsGreenForCaseAndIntakeOnDifferenceReportFeature(differenceReport, CLINICAL_NAME, rowNumber1)).trigger();
        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ExpandSectionOnCaseCompareFeature(Section.PRODUCT.getValue())).trigger();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName)).trigger();
        add(new VerifyToggleButtonNotSelectedForFieldFeature(PRODUCT_NAME)).trigger();
        add(new VerifyToggleButtonSelectedForFieldFeature(CLINICAL_NAME)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());
        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, productKey)).trigger();
    }
}