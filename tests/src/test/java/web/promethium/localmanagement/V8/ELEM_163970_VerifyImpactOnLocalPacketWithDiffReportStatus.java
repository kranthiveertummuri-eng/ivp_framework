package web.promethium.localmanagement.V8;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.*;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.caseintake.eventproductassessments.UpdateEventProductAssessments;
import domain.web.featuresimpl.caseintake.product.EncodeFirstFoundCPDProductViaManualFlow_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseprocessing.*;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.caseprocessing.localmanagement.ClickCaseInGridThatContainsCellOnLocalManagementPage;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.ScheduleSubmissionsReportFeature;
import domain.web.featuresimpl.submissions.reportScheduler.FinalPreviewReport;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveStatusToFinalPreview;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveStatusToGenerationError;
import domain.web.featuresimpl.submissions.reportScheduler.GenerateFinalReportAndMoveToNextStage;
import domain.web.featuresimpl.whole_test.promethium_sm.ELEM_163970_VerifyBackwardCaseRouting;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TestData;
import web.salesforce.NoLoginWebTest;


import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;
import static data.enums.casesubmission.reportscheduler.ReportForm.E2B_R2_FDA;

public class ELEM_163970_VerifyImpactOnLocalPacketWithDiffReportStatus extends NoLoginWebTest {
    private ReportModel reportModel_HealthCanada, reportModel_HaFrance, reportModel_fda;
    private ProductComponentModel productComponentModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_163970_CP() {
        reportModel_HealthCanada = new ReportModelBuilder()
                .destination(HEALTH_CANADA.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .build();

        reportModel_HaFrance = new ReportModelBuilder()
                .destination(HA_FRANCE.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .approvalRequired(true)
                .build();

        reportModel_fda = new ReportModelBuilder()
                .destination(FDA.getDestination())
                .reportForm(E2B_R2_FDA.getReportForm())
                .timeline("5")
                .build();

        productComponentModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .build();

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .country("United States")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-163970")})
    @Description("To verify the impact on packets for status READY_FOR_SUBMISSION , READY_FOR_REVIEW & GENERATION_ERROR for case correction")
    @Test(groups = {"ELEM-163970", "SanityV8", "V8", "Promethium_SM_Sanity"})
    public void verifyImpactOnLocalPacketWithDiffReportStatus_ELEM163970Test() {
        AppUser cpSupervisorUser = AppUser.CASE_PROCESSING_SUPERVISOR;
        AppUser euUser = AppUser.CI_CP_EU_GBL_USER;

        CaseComponentModel caseComponentModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-163970").getCSR_NUMBER().get(0)))
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-163970").getCSR_ID().get(0)))
                .build();
        TestContext.setCaseId(caseComponentModel.getCaseId());
        TestContext.setCaseNumber(caseComponentModel.getCaseNumber());

        add(new LoginAndSwitchApp_Impl(cpSupervisorUser, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseComponentModel.getCaseId())).trigger();
        add(new ChangeCaseOwnerFeature(caseComponentModel.getCaseId(), cpSupervisorUser)).trigger();

        //Add US, CA and FR Products in case
        add(new EncodeFirstFoundCPDProductViaManualFlow_Impl(productComponentModel.getProductNameAsReported(), cpdSearchFieldsForDto)).trigger();
        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.WONDER_DRUG_CA)).trigger();
        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.COVISHIELD)).trigger();
        //Update EPA
        add(new UpdateEventProductAssessments(caseComponentModel)).trigger();

        //Add all the required reports in case
        add(new AddNewReportCP(reportModel_HaFrance)).trigger();
        add(new AddNewReportCP(reportModel_HealthCanada)).trigger();
        add(new AddNewReportCP(reportModel_fda)).trigger();

        //Move case to SM Stage
        add(new PassDataEntryStageFeature(caseComponentModel.getCaseId(), UIStrings.CORRECTED_DATA, cpSupervisorUser))
                .add(new ChangeCaseOwnerFeature(caseComponentModel.getCaseId(), cpSupervisorUser))
                .add(new PassReviewStageFeature(UIStrings.CORRECTED_DATA))
                .add(new ChangeCaseOwnerFeature(caseComponentModel.getCaseId(), cpSupervisorUser))
                .add(new PassFinalizationStageFeature(UIStrings.CORRECTED_DATA))
                .trigger();

        //Open Local CA Case and Complete Local Data Entry Stage and Generate CA and US reports
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD, CountrySnowflake.CA.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new PassLocalDataEntryStageFeature(UIStrings.CORRECTED_DATA)).trigger();
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(caseComponentModel.getCaseNumber()))).trigger();
        add(new GenerateFinalReportAndMoveToNextStage(caseComponentModel.getCaseNumber(), reportModel_HealthCanada)).trigger();
        add(new GenerateFinalReportAndMoveStatusToGenerationError(caseComponentModel.getCaseNumber(), reportModel_fda)).trigger();

        //Open Local FR Case and Complete Local Data Entry Stage and Generate HA France Report
        add(new LoginAndSwitchApp_Impl(euUser, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseComponentModel.getCaseId())).trigger();
        add(new ClickLocalManagementInNavigationMenuFeature()).trigger();
        add(new ClickCaseInGridThatContainsCellOnLocalManagementPage(UIStrings.REST_OF_WORLD, CountrySnowflake.FR.getLabelLocalized())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new PassLocalDataEntryStageFeature(UIStrings.CORRECTED_DATA)).trigger();
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(caseComponentModel.getCaseNumber()))).trigger();
        add(new GenerateFinalReportAndMoveStatusToFinalPreview(caseComponentModel.getCaseNumber(), reportModel_HaFrance)).trigger();
        add(new ScheduleSubmissionsReportFeature(getSearchParameters(caseComponentModel.getCaseNumber()))).trigger();
        add(new FinalPreviewReport(caseComponentModel.getCaseNumber(), reportModel_HaFrance)).trigger();

        //Login with CP User and route case backward to Finalization stage
        add(new LoginAndSwitchApp_Impl(cpSupervisorUser, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(caseComponentModel.getCaseId())).trigger();
        add(new ChangeCaseOwnerFeature(caseComponentModel.getCaseId(), cpSupervisorUser)).trigger();
        add(new ELEM_163970_VerifyBackwardCaseRouting(caseComponentModel)).trigger();
    }

    public SubmissionsSearchParametersDto getSearchParameters(String caseNumber) {
        return SubmissionsSearchParametersDto
                .builder()
                .caseNumber(caseNumber)
                .build();
    }
}
