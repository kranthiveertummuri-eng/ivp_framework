package web.promethium_sm.actionSecurity;

import data.constans.UIStrings;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseintake.eventproductassessments.UpdateEventProductAssessments;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseprocessing.ClickLocalManagementInNavigationMenuFeature;
import domain.web.featuresimpl.caseprocessing.PassLocalDataEntryStageFeature;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDEtoSubmission;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToGenerationError;
import domain.web.featuresimpl.caseprocessing.experditedReports.ChangeReportStatusToValidationError;
import domain.web.featuresimpl.caseprocessing.localmanagement.ClickCaseInGridThatContainsCellOnLocalManagementPage;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.FinalPreviewReport;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveStatusToFinalPreview;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveToNextStage;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyApproveRejectEnabled_ELEM152154Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyNoSubmissionRequiredDisabled_ELEM152153Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.ReportForm.*;

public class VerifyApproveRejectEnabled_ELEM152154 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-152154")})
    @Description("SM Action Security- CSR_REPORT_APPROVE_REJECT option is enabled when conditions are satisfied")
    @Test(groups = {"ELEM-152154", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyApproveRejectEnabled_ELEM152154Test() {
        CaseComponentModel caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152154").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-152154").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(caseModel.getCaseNumber()), getReportModel1())).trigger();
        add(new GenerateFinalReportAndMoveToNextStage(caseModel.getCaseNumber(), getReportModel1())).trigger();
        add(new VerifyApproveRejectEnabled_ELEM152154Impl(caseModel.getCaseNumber(), getReportModel1())).trigger();
    }

    public ReportModel getReportModel1(){
        return new ReportModelBuilder()
                .destination(SM_TEST_4.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .approvalRequired(true)
                .build();
    }

    public SubmissionsSearchParametersDto getSearchParameters(String caseNumber) {
        return SubmissionsSearchParametersDto
                .builder()
                .caseNumber(caseNumber)
                .build();
    }
}