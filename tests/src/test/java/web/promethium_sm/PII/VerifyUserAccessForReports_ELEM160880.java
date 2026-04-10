package web.promethium_sm.PII;

import data.constans.UIStrings;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.models.caseSubmission.CaseModel;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.CaseModelBuilder;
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

public class VerifyUserAccessForReports_ELEM160880 extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-160880")})
    @Description("SM | PII | Non-E2B | To verify report access when report PII=False and User PII = True")
    @Test
    public void verifyUserAccessForReports_ELEM160880Test() {
        //Pre-Condition
        //Users PII Checkbox should be Unchecked
        //Report Protect Confidentiality checkbox should be unchecked.
        Assert.assertFalse(APIPageFactory.getCaseQuery().isUserPIICheckboxSelected(AppUser.CASE_PROCESSING_SUPERVISOR.getUsername(),
                        AppUser.SYSTEM_ADMIN_USER)
                , "User access is not set as per the test case requirement.");

        AppUser cpSupervisorUser = AppUser.CASE_PROCESSING_SUPERVISOR;

        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-160880").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-160880").getCSR_ID().get(0)))
                .build();

        //Add report with US CP Supervisor user and verify User is able to preview the report
        add(new LoginAnotherUserFeature(cpSupervisorUser))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId()))
                .add(new AddNewReportCP(getReportModel()))
                .add(new GenerateDraftReportAndVerifyMedWatchDocument(getReportModel(), getMedwatchTextToVerify()))

                //Move case to submission Stage
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId()))
                .add(new PassDataEntryStageFeature(model, UIStrings.CORRECTED_DATA, cpSupervisorUser))
                .add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser))
                .add(new PassReviewStageFeature(UIStrings.CORRECTED_DATA))
                .add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser))
                .add(new PassFinalizationStageFeature(UIStrings.CORRECTED_DATA))

                //Generate final report and verify US CP Supervisor user is able to preview the report
                .add(new ScheduleSubmissionsReportFeature(getSearchParameters(model.getCaseNumber())))
                .add(new GenerateFinalReportAndVerifyMedWatchDocument(model.getCaseNumber(),getReportModel(), getMedwatchTextToVerify()))
                .trigger();
    }

    private CaseModel getCaseModel(InboxComponentModel model) {
        return new CaseModelBuilder()
                .caseNumber(model.getCaseNumber())
                .caseID(model.getId())
                .build();
    }

    private ReportModel getReportModel() {
        return new ReportModelBuilder().id(0)
                .destination(SM_TEST_4.getDestination())
                .reportForm(FDA_MEDWATCH_DRUG.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }

    public List<String> getMedwatchTextToVerify() {
        return List.of("Patient Identifier JP");
    }

    public SubmissionsSearchParametersDto getSearchParameters(String caseNumber) {
        return SubmissionsSearchParametersDto
                .builder()
                .caseNumber(caseNumber)
                .build();
    }
}
