package web.promethium_sm.actionSecurity;

import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToGenerationError;
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToValidationError;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyBulkReportGeneration_ELEM152491Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyGenerateFinalEnabled_ELEM152071Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;
import static data.enums.casesubmission.reportscheduler.ReportForm.E2B_R2_FDA;

public class VerifyBulkReportGeneration_ELEM152491 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152491")})
    @Description("SM Action Security- CSR_REPORT_GENERATE_FINAL- Verify bulk report generation")
    @Test(groups = {"ELEM-152491", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyBulkReportGeneration_ELEM152491Test() {
        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152491").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-152491").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();

        //Add 1st Report - Scheduled Status
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(model.getCaseNumber()), getReportModel1())).trigger();

        //Add 2nd Report - Validation Error Status
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(model.getCaseNumber()), getReportModel2())).trigger();
        add(new ChangeReportStatusToValidationError(model.getCaseNumber(), getReportModel2())).trigger();

        //Add 3rd Report - Generation Error Status
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(model.getCaseNumber()), getReportModel3())).trigger();
        add(new ChangeReportStatusToGenerationError(model.getCaseNumber(), getReportModel3()));

        //Open Case and Generate all 3 reports and verify status is changed to In Progress
        add(new VerifyBulkReportGeneration_ELEM152491Impl(getSearchParameters(model.getCaseNumber()),
                List.of(getReportModel1(), getReportModel2(), getReportModel3()))).trigger();
    }

    private ReportModel getReportModel1() {
        return new ReportModelBuilder()
                .destination(SM_TEST_4.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }

    private ReportModel getReportModel2() {
        return new ReportModelBuilder()
                .destination(CLIENT_REVIEW.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }

    private ReportModel getReportModel3() {
        return new ReportModelBuilder()
                .destination(SDEA.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }

    public SubmissionsSearchParametersDto getSearchParameters(String caseNumber) {
        return SubmissionsSearchParametersDto
                .builder()
                .caseNumber(caseNumber)
                .build();
    }
}