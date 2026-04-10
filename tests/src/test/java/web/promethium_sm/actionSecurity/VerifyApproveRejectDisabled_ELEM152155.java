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
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveToNextStage;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyApproveRejectDisabled_ELEM152155Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyNoSubmissionRequiredDisabled_ELEM152153Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.ReportForm.*;

public class VerifyApproveRejectDisabled_ELEM152155 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152155")})
    @Description("SM Action Security- Verify CSR_REPORT_APPROVE_REJECT option is disabled when User BU is not equal to Report destination BU")
    @Test(groups = {"ELEM-152155", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyApproveRejectDisabled_ELEM152155Test() {
        CaseComponentModel caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152155").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-152155").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        //Open Case by ID
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        //Encode EU product in case
        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.COVISHIELD)).trigger();
        //Update EPA
        add(new UpdateEventProductAssessments(caseModel)).trigger();

        //Add US BU Reports in the case
        //1. For Approval Required Status
        add(new AddNewReportCP(getReportModel())).trigger();
        add(new AddNewReportCP(getReportModel2())).trigger();

        //Move case to SM Stage
        add(new RouteCaseFromDEtoSubmission(caseModel)).trigger();

        //Generate Report with US BU and move it to Ready for Review stage
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(caseModel.getCaseNumber()))).trigger();
        add(new GenerateFinalReportAndMoveToNextStage(caseModel.getCaseNumber(), getReportModel())).trigger();

        //Open Local BE Case and Complete Local Data Entry Stage and Generate EMA R2 Report
        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_GBL_USER, SfAppName.SUBMISSIONS)).trigger();
        add(new VerifyApproveRejectDisabled_ELEM152155Impl(getSearchParameters(caseModel.getCaseNumber()),getReportModel())).trigger();
    }

    public ReportModel getReportModel(){
        return new ReportModelBuilder()
                .destination(CLIENT_REVIEW.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .approvalRequired(true)
                .build();
    }

    public ReportModel getReportModel2(){
        return new ReportModelBuilder()
                .destination(SM_EMA_R2.getDestination())
                .reportForm(E2B_R2_EMA.getReportForm())
                .timeline("5")
                .approvalRequired(true)
                .build();
    }

    public SubmissionsSearchParametersDto getSearchParameters(String caseNumber) {
        return SubmissionsSearchParametersDto
                .builder()
                .caseNumber(caseNumber)
                .build();
    }
}