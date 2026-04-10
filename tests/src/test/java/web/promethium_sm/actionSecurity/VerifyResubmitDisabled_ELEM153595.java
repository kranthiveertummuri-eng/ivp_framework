package web.promethium_sm.actionSecurity;

import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.caseintake.eventproductassessments.UpdateEventProductAssessments;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDEtoSubmission;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToGenerationError;
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToTransmissionError;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveToNextStage;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyResubmitDisabled_ELEM153595Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import static data.enums.casesubmission.reportscheduler.Destination.CLIENT_REVIEW;
import static data.enums.casesubmission.reportscheduler.Destination.SM_EMA_R2;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;
import static data.enums.casesubmission.reportscheduler.ReportForm.E2B_R2_EMA;

public class VerifyResubmitDisabled_ELEM153595 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-153595")})
    @Description("SM Action Security- Verify CSR_REPORT_APPROVE_REJECT option is disabled when User BU is not equal to Report destination BU")
    @Test(groups = {"ELEM-153595", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyResubmitDisabled_ELEM153595Test() {
        CaseComponentModel caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-153595").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-153595").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        //Open Case by ID
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        //Encode EU product in case
        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.COVISHIELD)).trigger();
        //Update EPA
        add(new UpdateEventProductAssessments(caseModel, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();

        //Add US BU Reports in the case
        add(new AddNewReportCP(getReportModel())).trigger();
        add(new AddNewReportCP(getReportModel2())).trigger();

        //Move case to SM Stage
        add(new RouteCaseFromDEtoSubmission(caseModel)).trigger();

        //Generate Report with US BU and move it to Ready for Review stage
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(caseModel.getCaseNumber()))).trigger();
        add(new ChangeReportStatusToTransmissionError(caseModel.getCaseNumber(), getReportModel())).trigger();

        //Open Local BE Case and Complete Local Data Entry Stage and Generate EMA R2 Report
        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_GBL_USER, SfAppName.SUBMISSIONS)).trigger();
        add(new VerifyResubmitDisabled_ELEM153595Impl(getSearchParameters(caseModel.getCaseNumber()), getReportModel())).trigger();

    }

    public ReportModel getReportModel(){
        return new ReportModelBuilder()
                .destination(CLIENT_REVIEW.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .build();
    }

    public ReportModel getReportModel2(){
        return new ReportModelBuilder()
                .destination(SM_EMA_R2.getDestination())
                .reportForm(E2B_R2_EMA.getReportForm())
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