package web.Chromium.fccm;

import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.PathInJSON;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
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

public class ELEM_158630_VerifyProductPIIFieldsInCCScreensAndReportsForNonPIIUser extends NoLoginWebTest {
    IntakeComponentModel intakeModel;
    CaseComponentModel caseModel;
    String productSubsectionName = PRODUCT + " #2";
    String dosageInformationName = DOSAGE_INFORMATION + " #1";
    String vaccinationSiteLabel;
    String vaccinationSiteValue = PROTECTED;
    int rowNumber = 1;
    String deltaJsonKey = PathInJSON.CSR_DRUG_DOSAGE.getPath();
    ReportFieldsDto vaccinationSiteDto;
    DosageComponentModel vaccinationSiteComponentModel;
    List<String> sectionsToScroll;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158630() {

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158630-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158630-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-158630-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-158630-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        vaccinationSiteLabel = UiSheetLabelsFromSnowflake_M_Z.VACCINATION_SITE__VACCINE__DOSAGE_INFORMATION.getLocalizedLabel();

        vaccinationSiteDto = ReportFieldsDto.builder()
                .section(Section.PRODUCT.getValue())
                .subsection(dosageInformationName)
                .fieldLabel(vaccinationSiteLabel)
                .caseValue(vaccinationSiteValue)
                .intakeValue(vaccinationSiteValue)
                .build();

        vaccinationSiteComponentModel = DosageComponentModel.builder()
                .vaccinationSite(vaccinationSiteValue)
                .build();
        sectionsToScroll = List.of(Section.CASE_OVERVIEW.getValue(),
                Section.PATIENT.getValue(),
                Section.PARENT.getValue(),
                Section.PRODUCT.getValue(),
                Section.DOSAGE_INFORMATION.getValue());
    }

    @TmsLinks({@TmsLink("ELEM-158630")})
    @Description("CI Only | Non PII User | Product | Verify whether the PII protected fields display as PROTECTED in the CC screen and Difference report.")
    @Test(groups = {"ELEM-158630", "Regression", "Formal", "CIOnly", "V8"})
    public void ELEM_158630_VerifyProductPIIFieldsInCCScreensAndReportsForNonPIIUser() {
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyMatchedFieldValuesForCaseAndIntakeOnCaseCompareFeature(Section.PRODUCT.getValue(), productSubsectionName, vaccinationSiteLabel, vaccinationSiteValue, vaccinationSiteValue)).trigger();
        add(new SwitchToDifferenceReportAndVerifyItOpenedFeature()).trigger();

        File differenceReport = CaseProcessingPageFactory.getCaseProcessingComponents().downloadSummaryReport();
        TestArtifactsCollection.addingArtifact("ELEM-158630", differenceReport.getName());

        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(vaccinationSiteDto)).trigger();
        add(new VerifyMatchedFieldsGreyForCaseAndIntakeOnDifferenceReportFeature(differenceReport, vaccinationSiteLabel, rowNumber)).trigger();

        add(new SwitchToCaseComparisonTabFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(intakeModel.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(intakeModel.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + intakeModel.getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONNotContainsFieldFeature(deltaJsonResponse, deltaJsonKey)).trigger();
    }
}