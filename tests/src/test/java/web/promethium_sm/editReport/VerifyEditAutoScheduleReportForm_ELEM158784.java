package web.promethium_sm.editReport;

import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.MoveiScheduleStatusToComplete;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyEditAutoScheduleReportDestination_ELEM158786Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyEditAutoScheduleReportForm_ELEM158784Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class VerifyEditAutoScheduleReportForm_ELEM158784 extends NoLoginWebTest {

    private SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158784_CP() {
        caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158784").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158784").getCSR_ID().get(0)))
                .build();

        submissionsSearchParametersDto = SubmissionsSearchParametersDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158784")})
    @Description("Submissions | Ischedule Re-evaluation| Change report form on edit")
    @Test(groups = {"ELEM-158784", "Formal", "V8", "Promethium"})
    public void verifyEditAutoScheduleReportForm_ELEM158784Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto)).trigger();
        add(new MoveiScheduleStatusToComplete(caseModel.getCaseNumber())).trigger();
        add(new VerifyEditAutoScheduleReportForm_ELEM158784Impl(submissionsSearchParametersDto)).trigger();

    }
}
