package web.promethium_sm.actionSecurity;

import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.casesubmission.reportscheduler.Destination;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToGenerationError;
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToValidationError;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyGenerateFinalDisabled_ELEM152069Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyGenerateFinalEnabled_ELEM152071Impl;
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

public class VerifyGenerateFinalDisabled_ELEM152069 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152069")})
    @Description("SM Action Security- CSR_REPORT_GENERATE_FINAL is blocked when conditions are not satisfied")
    @Test(groups = {"ELEM-152069", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyGenerateFinalDisabled_ELEM152069Test() {
        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152069").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-152069").getCSR_ID().get(0)))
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
        add(new VerifyGenerateFinalDisabled_ELEM152069Impl(getSearchParameters(model.getCaseNumber()),
                List.of(getReportModel1(), getReportModel2(), getReportModel3()))).trigger();
    }

    private ReportModel getReportModel1() {
        return new ReportModelBuilder()
                .destination(SM_TEST_1.getDestination())
                .reportForm(E2B_R2_EMA.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }

    private ReportModel getReportModel2() {
        return new ReportModelBuilder()
                .destination(SM_EMA_R2.getDestination())
                .reportForm(E2B_R2_EMA.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }

    private ReportModel getReportModel3() {
        return new ReportModelBuilder()
                .destination(SM_EMA_R3.getDestination())
                .reportForm(E2B_R3_EMA.getReportForm())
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