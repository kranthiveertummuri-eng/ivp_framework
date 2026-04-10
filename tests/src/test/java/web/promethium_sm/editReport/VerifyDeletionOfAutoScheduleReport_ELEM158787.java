package web.promethium_sm.editReport;

import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.MoveiScheduleStatusToComplete;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyDeletionOfAutoScheduleReport_ELEM158787Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyEditAutoScheduleReportForm_ELEM158784Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class VerifyDeletionOfAutoScheduleReport_ELEM158787 extends NoLoginWebTest {

    private SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158787_CP() {
        caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158787").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158787").getCSR_ID().get(0)))
                .build();

        submissionsSearchParametersDto = SubmissionsSearchParametersDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158787")})
    @Description("Submissions | Ischedule Re-evaluation| Deletion of report")
    @Test(groups = {"ELEM-158787", "Formal", "V8", "Promethium"})
    public void verifyDeletionOfAutoScheduleReport_ELEM158787Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto)).trigger();
        add(new MoveiScheduleStatusToComplete(caseModel.getCaseNumber())).trigger();
        add(new VerifyDeletionOfAutoScheduleReport_ELEM158787Impl(submissionsSearchParametersDto)).trigger();

    }
}
