package web.promethium_sm.actionSecurity;

import data.constans.UIStrings;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.casesubmission.reportscheduler.Destination;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseprocessing.PassDataEntryStageFeature;
import domain.web.featuresimpl.caseprocessing.PassFinalizationStageFeature;
import domain.web.featuresimpl.caseprocessing.PassReviewStageFeature;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToGenerationError;
import domain.web.featuresimpl.caseprocessing.experditedReports.GenerateDraftReportAndMoveToValidationError;
import domain.web.featuresimpl.caseprocessing.experditedReports.VerifyEditAndDeleteButtonForDraftReport;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.VerifyEditAndDeleteButtonForFinalReport;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyGenerateDraftEnabled_ELEM152070Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.Destination.FDA;
import static data.enums.casesubmission.reportscheduler.Destination.SM_EMA_R3;
import static data.enums.casesubmission.reportscheduler.ReportForm.*;

public class VerifyGenerateDraftEnabled_ELEM152070 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152070")})
    @Description("SM Action Security- CSR_REPORT_GENERATE_DRAFT is enabled when conditions are satisfied")
    @Test(groups = {"ELEM-152070", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyGenerateDraftEnabled_ELEM152070Test() {
        AppUser cpSupervisorUser = AppUser.CASE_PROCESSING_SUPERVISOR;
        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152070").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-152070").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser)).trigger();

        //Add 1st Report - Scheduled Status
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId())).trigger();
        add(new AddNewReportCP(getReportModel1())).trigger();

        //Add 2nd Report - Validation Error Status
        add(new AddNewReportCP(getReportModel2())).trigger();
        add(new GenerateDraftReportAndMoveToValidationError(getReportModel2())).trigger();

        //Add 3rd Report - Generation Error Status
        add(new AddNewReportCP(getReportModel3())).trigger();
        add(new ChangeReportStatusToGenerationError(model.getCaseNumber(), getReportModel3()));

        //Open Case and Generate all 3 reports and verify status is changed to In Progress
        add(new VerifyGenerateDraftEnabled_ELEM152070Impl(List.of(getReportModel1(), getReportModel2(), getReportModel3()))).trigger();
    }

    private ReportModel getReportModel1() {
        return new ReportModelBuilder()
                .destination(FDA_PERIODIC.getDestination())
                .reportForm(E2B_R2_FDA.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }

    private ReportModel getReportModel2() {
        return new ReportModelBuilder()
                .destination(CANADA_TEST_CENTER.getDestination())
                .reportForm(E2B_R2_CANADA.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }

    private ReportModel getReportModel3() {
        return new ReportModelBuilder()
                .destination(SM_TEST_3.getDestination())
                .reportForm(E2B_R2_FDA.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }
}