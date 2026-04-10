package web.promethium_sm.reportSubmission;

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
import domain.web.featuresimpl.submissions.reportSubmission.VerifyManualReportSubmission;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.time.LocalDate;

public class VerifyManualReportSubmission_ELEM153591 extends NoLoginWebTest {

    private SubmissionsSearchParametersDto submissionsSearchParametersDto;
    private SubmissionsReportFormDto submissionsReportFormDto;
    private CaseComponentModel caseModel;
    private ReportModel reportModel;
    private File submissionAttachment;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159000_CP() {
        caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-153591").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-153591").getCSR_ID().get(0)))
                .build();


        submissionsSearchParametersDto = SubmissionsSearchParametersDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .build();

        submissionsReportFormDto = SubmissionsReportFormDto.builder()
                .reportingDestination(Destination.CLIENT_REVIEW.getDestination())
                .reportForm(ReportForm.CIOMS_I.getReportForm())
                .reportTimeline("3")
                .build();

        reportModel = new ReportModelBuilder()
                .destination(Destination.CLIENT_REVIEW.getDestination())
                .reportForm(ReportForm.CIOMS_I.getReportForm())
                .timeline("3")
                .build();

        submissionAttachment = new File(SystemProperties.RESOURCES_FOLDER_PATH + StorageFileName.CIOMS.getName());
    }

    @TmsLinks({@TmsLink("ELEM-153591")})
    @Description("CSR_REPORT_SUBMIT- Verify Manual Submission when User BU is equal to report destination BU")
    @Test
    public void verifyManualReportSubmission_ELEM153591Test() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(submissionsSearchParametersDto, submissionsReportFormDto)).trigger();
        add(new GenerateFinalReportAndMoveToNextStage(caseModel.getCaseNumber(), reportModel)).trigger();
        add(new VerifyManualReportSubmission(caseModel, reportModel, AttachmentType.ACKNOWLEDGEMENT,
                submissionAttachment, LocalDate.now())).trigger();
    }
}
