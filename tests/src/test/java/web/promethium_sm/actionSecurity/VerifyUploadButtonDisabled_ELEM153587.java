package web.promethium_sm.actionSecurity;

import data.constans.UIStrings;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.caseintake.eventproductassessments.UpdateEventProductAssessments;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseprocessing.ClickLocalManagementInNavigationMenuFeature;
import domain.web.featuresimpl.caseprocessing.PassLocalDataEntryStageFeature;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDEtoSubmission;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.caseprocessing.localmanagement.ClickCaseInGridThatContainsCellOnLocalManagementPage;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveStatusToFinalPreview;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveToNextStage;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyApproveRejectDisabled_ELEM152155Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyReportSubmitDisabled_ELEM153820Impl;
import domain.web.featuresimpl.whole_test.promethium_sm.VerifyUploadButtonDisabled_ELEM153587Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import static data.enums.casesubmission.reportscheduler.Destination.CLIENT_REVIEW;
import static data.enums.casesubmission.reportscheduler.Destination.SM_EMA_R2;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;
import static data.enums.casesubmission.reportscheduler.ReportForm.E2B_R2_EMA;

public class VerifyUploadButtonDisabled_ELEM153587 extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-153587")})
    @Description("CSR_REP_DOC_MANAGE_CS- Verify when User BU is not equal to report destination BU")
    @Test(groups = {"ELEM-153587", "FormalV8", "V8", "Promethium_SM_Formal"})
    public void verifyUploadButtonDisabled_ELEM153587Test() {
        CaseComponentModel model = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-153587").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-153587").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        //Open Case by ID
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getCaseId())).trigger();
        //Encode EU product in case
        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.COVISHIELD)).trigger();
        //Update EPA
        add(new UpdateEventProductAssessments(model, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();

        //Add US BU and EU BU Reports in the case
        add(new AddNewReportCP(getReportModel1())).trigger();
        add(new AddNewReportCP(getReportModel2())).trigger();

        //Move case to SM Stage
        add(new RouteCaseFromDEtoSubmission(model)).trigger();

        //Opan case in CI CP EU User and Close Local Case and Generate EU Report
        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_GBL_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getCaseId())).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD, CountrySnowflake.BE.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new PassLocalDataEntryStageFeature(UIStrings.CORRECTED_DATA)).trigger();
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(model.getCaseNumber()))).trigger();
        add(new GenerateFinalReportAndMoveStatusToFinalPreview(model.getCaseNumber(), getReportModel2())).trigger();

        //Login with US CP Supervisor User and verify upload button is disabled for EU reports
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.SUBMISSIONS)).trigger();
        add(new VerifyUploadButtonDisabled_ELEM153587Impl(getSearchParameters(model.getCaseNumber()),getReportModel2())).trigger();
    }

    private ReportModel getReportModel1() {
        return new ReportModelBuilder()
                .destination(CLIENT_REVIEW.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .build();
    }

    private ReportModel getReportModel2() {
        return new ReportModelBuilder()
                .destination(SM_EMA_R2.getDestination())
                .reportForm(E2B_R2_EMA.getReportForm())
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