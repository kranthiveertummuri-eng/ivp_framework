package web.promethium_sm.actionSecurity;

import data.constans.UIStrings;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.PassDataEntryStageFeature;
import domain.web.featuresimpl.caseprocessing.PassFinalizationStageFeature;
import domain.web.featuresimpl.caseprocessing.PassReviewStageFeature;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.caseprocessing.experditedReports.VerifyEditAndDeleteButtonForDraftReport;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.VerifyEditAndDeleteButtonForFinalReport;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import static data.enums.casesubmission.reportscheduler.Destination.SM_TEST_4;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;

public class VerifyReportEditDeleteFunc_ELEM152495 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152495")})
    @Description("Action Security- CSR_REPORT_EDIT, CSR_REPORT_DELETE- Verify for report in Draft Preview, Final preview status")
    @Test(groups = {"ELEM-152495", "SmokeV8", "V8", "Promethium_SM_Smoke"})
    public void verifyReportEditDeleteFunc_ELEM152495Test() {
        AppUser cpSupervisorUser = AppUser.CASE_PROCESSING_SUPERVISOR;
        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152495").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-152495").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId())).trigger();
        add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser)).trigger();
        add(new AddNewReportCP(getReportModel())).trigger();
        add(new VerifyEditAndDeleteButtonForDraftReport(getReportModel())).trigger();

        //Move case to SM Stage
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId()))
                .add(new PassDataEntryStageFeature(model, UIStrings.CORRECTED_DATA, cpSupervisorUser))
                .add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser))
                .add(new PassReviewStageFeature(UIStrings.CORRECTED_DATA))
                .add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser))
                .add(new PassFinalizationStageFeature(UIStrings.CORRECTED_DATA))
                .trigger();

        //Search for case in SM App and verify edit and delete buttons
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(model.getCaseNumber())))
                .add(new VerifyEditAndDeleteButtonForFinalReport(model.getCaseNumber(), getReportModel()))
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