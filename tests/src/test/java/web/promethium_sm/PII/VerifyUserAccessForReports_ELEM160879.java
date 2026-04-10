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
import domain.web.featuresimpl.caseprocessing.experditedReports.GenerateDraftReportAndVerifyMedWatchDocument;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndVerifyMedWatchDocument;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

import java.util.List;

import static data.enums.casesubmission.reportscheduler.Destination.SM_TEST_4;
import static data.enums.casesubmission.reportscheduler.ReportForm.FDA_MEDWATCH_DRUG;

public class VerifyUserAccessForReports_ELEM160879 extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-160879")})
    @Description("SM | PII | Non-E2B | To verify report access when report PII=True and Running User PII = False")
    @Test(groups = {"ELEM-160879", "SanityV8", "V8", "Promethium_SM_Sanity"})
    public void verifyUserAccessForReports_ELEM160879Test() {
        //Pre-conditions
        //Users PII Checkbox should be Checked in vigilance admin
        //      - DATA ENTRY USER 2 for DRAFT report
        //      - US SUBMISSION USER 2 for FINAL report
        //Report Protect Confidentiality checkbox should be Checked
        Assert.assertTrue((APIPageFactory.getCaseQuery().isUserPIICheckboxSelected(AppUser.DATA_ENTRY_USER_2.getUsername(),
                        AppUser.SYSTEM_ADMIN_USER))
        ,"User access is not set as per the test case requirement.");

        Assert.assertTrue(APIPageFactory.getCaseQuery().isUserPIICheckboxSelected(AppUser.SUBMISSION_USER_2.getUsername(),
                        AppUser.SYSTEM_ADMIN_USER)
                ,"User access is not set as per the test case requirement.");

        AppUser cpSupervisorUser = AppUser.CASE_PROCESSING_SUPERVISOR;
        AppUser dataEntryUser2 = AppUser.DATA_ENTRY_USER_2;
        AppUser submissionUser2 = AppUser.SUBMISSION_USER_2;

        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-160879").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-160879").getCSR_ID().get(0)))
                .build();

        add(new LoginAnotherUserFeature(dataEntryUser2))
                //Add report with US Data Entry User2 and verify the restrictive message for Draft report
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId()))
                .add(new AddNewReportCP(getReportModel()))
                .add(new GenerateDraftReportAndVerifyMedWatchDocument(getReportModel(), getMedwatchTextToVerify()))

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
                .add(new GenerateFinalReportAndVerifyMedWatchDocument(model.getCaseNumber(), getReportModel(), getMedwatchTextToVerify()))
                .trigger();
    }

    private ReportModel getReportModel() {
        return new ReportModelBuilder().id(0)
                .destination(SM_TEST_4.getDestination())
                .reportForm(FDA_MEDWATCH_DRUG.getReportForm())
                .timeline("5")
                .protectConfidentiality(true)
                .build();
    }

    public List<String> getMedwatchTextToVerify(){
        return List.of("Patient Identifier PRIVACY In Confidence"
        ,"Date of Birth (e.g., 08 Feb 1925) PRIVACY");
    }

    public SubmissionsSearchParametersDto getSearchParameters(String caseNumber) {
        return SubmissionsSearchParametersDto
                .builder()
                .caseNumber(caseNumber)
                .build();
    }
}
