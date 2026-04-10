package web.promethium_sm.editReport;

import data.SystemProperties;
import data.dto.SubmissionsReportFormDto;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.casesubmission.AttachmentType;
import data.enums.casesubmission.reportscheduler.Destination;
import data.enums.casesubmission.reportscheduler.ReportForm;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveToNextStage;
import domain.web.featuresimpl.submissions.reportScheduler.MoveiScheduleStatusToComplete;
import domain.web.featuresimpl.submissions.reportSubmission.VerifyManualReportSubmission;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyEditAutoScheduleReportDestination_ELEM158786Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.time.LocalDate;

public class VerifyEditAutoScheduleReportDestination_ELEM158786 extends NoLoginWebTest {

    private SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158786_CP() {
        caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158786").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158786").getCSR_ID().get(0)))
                .build();

        submissionsSearchParametersDto = SubmissionsSearchParametersDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158786")})
    @Description("Submissions | Ischedule Re-evaluation| Edit Destination of report")
    @Test(groups = {"ELEM-158786", "Formal", "V8", "Promethium"})
    public void verifyEditAutoScheduleReportDestination_ELEM158786Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto)).trigger();
        add(new MoveiScheduleStatusToComplete(caseModel.getCaseNumber())).trigger();
        add(new VerifyEditAutoScheduleReportDestination_ELEM158786Impl(submissionsSearchParametersDto)).trigger();

    }
}
