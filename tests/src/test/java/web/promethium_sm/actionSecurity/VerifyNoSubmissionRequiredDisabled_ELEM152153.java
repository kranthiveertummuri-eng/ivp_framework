package web.promethium_sm.actionSecurity;

import data.constans.UIStrings;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseintake.eventproductassessments.UpdateEventProductAssessments;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseprocessing.ClickLocalManagementInNavigationMenuFeature;
import domain.web.featuresimpl.caseprocessing.PassLocalDataEntryStageFeature;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDEtoSubmission;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToGenerationError;
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToValidationError;
import domain.web.featuresimpl.caseprocessing.localmanagement.ClickCaseInGridThatContainsCellOnLocalManagementPage;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.FinalPreviewReport;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveStatusToFinalPreview;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyAddReportPermissionsByCaseStatusCP_ELEM152499Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyNoSubmissionRequiredDisabled_ELEM152153Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.Destination.SM_EMA_R3;
import static data.enums.casesubmission.reportscheduler.ReportForm.*;

public class VerifyNoSubmissionRequiredDisabled_ELEM152153 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152153")})
    @Description("SM Action Security- Verify CSR_REPORT_NO_SUBMIT option is disabled when User BU and Report destination BU are different")
    @Test(groups = {"ELEM-152153", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyNoSubmissionRequiredDisabled_ELEM152153Test() {
        CaseComponentModel caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152153").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-152153").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        //Open Case by ID
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        //Encode EU product in case
        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.COVISHIELD)).trigger();
        //Update EPA
        add(new UpdateEventProductAssessments(caseModel)).trigger();

        //Add EU Reports in the case
        //1. For Approval Required Status
        add(new AddNewReportCP(getReportModel1())).trigger();

        //2. For Scheduled Status
        add(new AddNewReportCP(getReportModel2())).trigger();

        //3. For Validation Error Status
        add(new AddNewReportCP(getReportModel3())).trigger();

        //4. For Generation Error Status
        add(new AddNewReportCP(getReportModel4())).trigger();

        //Move case to SM Stage
        add(new RouteCaseFromDEtoSubmission(caseModel)).trigger();

        //Open Local BE Case and Complete Local Data Entry Stage and Generate EMA R2 Report
        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_GBL_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD, CountrySnowflake.BE.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new PassLocalDataEntryStageFeature(UIStrings.CORRECTED_DATA)).trigger();
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(caseModel.getCaseNumber()))).trigger();
        add(new GenerateFinalReportAndMoveStatusToFinalPreview(caseModel.getCaseNumber(), getReportModel1())).trigger();
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(caseModel.getCaseNumber()))).trigger();
        add(new FinalPreviewReport(caseModel.getCaseNumber(), getReportModel1())).trigger();
        add(new ChangeReportStatusToValidationError(caseModel.getCaseNumber(), getReportModel3())).trigger();
        add(new ChangeReportStatusToGenerationError(caseModel.getCaseNumber(), getReportModel4())).trigger();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new VerifyNoSubmissionRequiredDisabled_ELEM152153Impl(getSearchParameters(caseModel.getCaseNumber()),List.of(getReportModel1(), getReportModel2(),
                getReportModel3(), getReportModel4()))).trigger();


    }

    public ReportModel getReportModel1(){
        return new ReportModelBuilder()
                .destination(SM_EMA_R2.getDestination())
                .reportForm(E2B_R2_EMA.getReportForm())
                .timeline("5")
                .approvalRequired(true)
                .build();
    }

    public ReportModel getReportModel2(){
        return new ReportModelBuilder()
                .destination(SM_EMA_R3.getDestination())
                .reportForm(E2B_R3_EMA.getReportForm())
                .timeline("5")
                .build();
    }

    public ReportModel getReportModel3(){
        return new ReportModelBuilder()
                .destination(SM_TEST_1.getDestination())
                .reportForm(E2B_R2_EMA.getReportForm())
                .timeline("5")
                .build();
    }

    public ReportModel getReportModel4(){
        return new ReportModelBuilder()
                .destination(SM_TEST_2.getDestination())
                .reportForm(E2B_R3_EMA.getReportForm())
                .timeline("5")
                .build();
    }

    public SubmissionsSearchParametersDto getSearchParameters(String caseNumber) {
        return SubmissionsSearchParametersDto
                .builder()
                .caseNumber(caseNumber)
                .build();
    }
}