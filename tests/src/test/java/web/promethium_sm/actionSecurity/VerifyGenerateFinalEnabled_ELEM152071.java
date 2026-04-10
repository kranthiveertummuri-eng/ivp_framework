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
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyGenerateFinalEnabled_ELEM152071Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.Destination.FDA;
import static data.enums.casesubmission.reportscheduler.ReportForm.*;

public class VerifyGenerateFinalEnabled_ELEM152071 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152071")})
    @Description("SM Action Security- CSR_REPORT_GENERATE_FINAL is enabled when conditions are satisfied")
    @Test(groups = {"ELEM-152070", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyGenerateFinalEnabled_ELEM152071Test() {
        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152071").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-152071").getCSR_ID().get(0)))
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
        add(new VerifyGenerateFinalEnabled_ELEM152071Impl(getSearchParameters(model.getCaseNumber()),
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