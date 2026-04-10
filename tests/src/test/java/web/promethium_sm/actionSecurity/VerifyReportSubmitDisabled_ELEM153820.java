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
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyGenerateFinalDisabled_ELEM152069Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyReportSubmitDisabled_ELEM153820Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.ReportForm.*;

public class VerifyReportSubmitDisabled_ELEM153820 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-153820")})
    @Description("CSR_REPORT_SUBMIT - Verify for reports in statuses other than Ready for Submission")
    @Test(groups = {"ELEM-153820", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyReportSubmitDisabled_ELEM153820Test() {
        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-153820").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-153820").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();

        //Add Report in SM
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(model.getCaseNumber()), getReportModel1())).trigger();

        //Verify report submit options are disable for different report status(es)
        add(new VerifyReportSubmitDisabled_ELEM153820Impl(getSearchParameters(model.getCaseNumber()),
                getReportModel1())).trigger();
    }

    private ReportModel getReportModel1() {
        return new ReportModelBuilder()
                .destination(CLIENT_REVIEW.getDestination())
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