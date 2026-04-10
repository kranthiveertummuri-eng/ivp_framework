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
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyReportGenerationFromReportDetails_ELEM151127Impl;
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

public class VerifyReportGenerationFromReportDetails_ELEM151127 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-151127")})
    @Description("Submission | Report generation from report detail page")
    @Test(groups = {"ELEM-151127", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyReportGenerationFromReportDetails_ELEM151127Test() {
        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-151127").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-151127").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();

        //Add New Report
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(model.getCaseNumber()), getReportModel1())).trigger();

        //Generate report from report details page
        add(new VerifyReportGenerationFromReportDetails_ELEM151127Impl(getSearchParameters(model.getCaseNumber()), getReportModel1())).trigger();
    }

    private ReportModel getReportModel1() {
        return new ReportModelBuilder()
                .destination(SM_FDA_R2.getDestination())
                .reportForm(E2B_R2_FDA.getReportForm())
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