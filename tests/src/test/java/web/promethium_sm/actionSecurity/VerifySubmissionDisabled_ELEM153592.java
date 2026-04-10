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
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToTransmissionError;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveToNextStage;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyResubmitDisabled_ELEM153595Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifySubmissionDisabled_ELEM153592Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.ReportForm.*;

public class VerifySubmissionDisabled_ELEM153592 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-153592")})
    @Description("CSR_REPORT_SUBMIT- Verify when User BU is not equal to report destination BU")
    @Test(groups = {"ELEM-153592", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifySubmissionDisabled_ELEM153592Test() {
        CaseComponentModel caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-153592").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-153592").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        //Open Case by ID
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseModel.getCaseId())).trigger();
        //Encode EU product in case
        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.COVISHIELD)).trigger();
        //Update EPA
        add(new UpdateEventProductAssessments(caseModel, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();

        //Add US BU Reports in the case
        add(new AddNewReportCP(getReportModel1())).trigger();
   /*     add(new AddNewReportCP(getReportModel2())).trigger();
        add(new AddNewReportCP(getReportModel3())).trigger();*/
        add(new AddNewReportCP(getReportModel4())).trigger();

        //Move case to SM Stage
        add(new RouteCaseFromDEtoSubmission(caseModel)).trigger();

        //Generate Report with US BU and move it to Ready for Review stage
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(caseModel.getCaseNumber()))).trigger();
        add(new GenerateFinalReportAndMoveToNextStage(caseModel.getCaseNumber(), getReportModel1())).trigger();
    /*    add(new GenerateFinalReportAndMoveToNextStage(caseModel.getCaseNumber(), getReportModel2())).trigger();
        add(new GenerateFinalReportAndMoveToNextStage(caseModel.getCaseNumber(), getReportModel3())).trigger();*/

        //Open Local BE Case and Complete Local Data Entry Stage and Generate EMA R2 Report
        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_GBL_USER, SfAppName.SUBMISSIONS)).trigger();
        add(new VerifySubmissionDisabled_ELEM153592Impl(getSearchParameters(caseModel.getCaseNumber()), getReportModel1())).trigger();
    }

    public ReportModel getReportModel1(){
        return new ReportModelBuilder()
                .destination(CLIENT_REVIEW.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .build();
    }

    public ReportModel getReportModel2(){
        return new ReportModelBuilder()
                .destination(SM_TEST_4.getDestination())
                .reportForm(FDA_MEDWATCH_DRUG.getReportForm())
                .timeline("5")
                .build();
    }

    public ReportModel getReportModel3(){
        return new ReportModelBuilder()
                .destination(SM_TEST_4.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .build();
    }

    public ReportModel getReportModel4(){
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