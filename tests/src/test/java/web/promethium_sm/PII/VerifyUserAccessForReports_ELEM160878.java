package web.promethium_sm.PII;

import data.constans.UIStrings;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.PassDataEntryStageFeature;
import domain.web.featuresimpl.caseprocessing.PassFinalizationStageFeature;
import domain.web.featuresimpl.caseprocessing.PassReviewStageFeature;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.caseprocessing.experditedReports.GenerateDraftReportAndVerifyRestrictionMessage;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndVerifyRestrictionMessage;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

import static data.enums.casesubmission.reportscheduler.Destination.SM_TEST_4;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;

public class VerifyUserAccessForReports_ELEM160878 extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-160878")})
    @Description("SM | PII | Non-E2B | To verify report access is restricted when report PII and User PII = False")
    @Test(groups = {"ELEM-160878", "SanityV8", "V8", "Promethium_SM_Sanity"})
    public void verifyUserAccessForReports_ELEM160878Test() {
        //Pre-conditions
        //Users PII Checkbox should be Checked in vigilance admin
        //      - DATA ENTRY USER 2 for DRAFT report
        //      - US SUBMISSION USER 2 for FINAL report
        //Report Protect Confidentiality checkbox should be unchecked
        Assert.assertTrue(APIPageFactory.getCaseQuery().isUserPIICheckboxSelected(AppUser.DATA_ENTRY_USER_2.getUsername(),
                        AppUser.SYSTEM_ADMIN_USER)
                , "User access is not set as per the test case requirement.");

        Assert.assertTrue(APIPageFactory.getCaseQuery().isUserPIICheckboxSelected(AppUser.SUBMISSION_USER_2.getUsername(),
                        AppUser.SYSTEM_ADMIN_USER)
                , "User access is not set as per the test case requirement.");


        AppUser cpSupervisorUser = AppUser.CASE_PROCESSING_SUPERVISOR;
        AppUser dataEntryUser2 = AppUser.DATA_ENTRY_USER_2;
        AppUser submissionUser2 = AppUser.SUBMISSION_USER_2;

        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-160878").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-160878").getCSR_ID().get(0)))
                .build();

        add(new LoginAnotherUserFeature(dataEntryUser2))
                //Add report with US Data Entry User2 and verify the restrictive message for Draft report
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId()))
                .add(new AddNewReportCP(getReportModel()))
                .add(new GenerateDraftReportAndVerifyRestrictionMessage(model.getCaseNumber(), getReportModel()))

                //Login with US CP Supervisor User and move case to SM Stage
                .add(new LoginAnotherUserFeature(cpSupervisorUser))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId()))
                .add(new PassDataEntryStageFeature(model, UIStrings.CORRECTED_DATA, cpSupervisorUser))
                .add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser))
                .add(new PassReviewStageFeature(UIStrings.CORRECTED_DATA))
                .add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser))
                .add(new PassFinalizationStageFeature(UIStrings.CORRECTED_DATA))

                //Login with Submission User 2 and verify the restrictive message for Final report
                .add(new LoginAnotherUserFeature(submissionUser2))
                .add(new ScheduleSubmissionsReportFeature(getSearchParameters(model.getCaseNumber())))
                .add(new GenerateFinalReportAndVerifyRestrictionMessage(model.getCaseNumber(), getReportModel()))
                .trigger();
    }

    private ReportModel getReportModel() {
        return new ReportModelBuilder()
                .destination(SM_TEST_4.getDestination())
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
