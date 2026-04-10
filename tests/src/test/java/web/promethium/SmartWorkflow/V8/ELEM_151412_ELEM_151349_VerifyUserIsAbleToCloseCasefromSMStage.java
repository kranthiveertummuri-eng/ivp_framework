package web.promethium.SmartWorkflow.V8;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseprocessing.CaseStage;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.CaseStatus;
import data.picklists.CaseValidity;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseAllFieldsFeature_Impl;
import domain.web.featuresimpl.caseprocessing.*;
import domain.web.featuresimpl.caseprocessing.experditedReports.AddNewReportCP;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.submissions.DeleteAllReportsForCaseFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.casesubmission.reportscheduler.Destination.SM_TEST_4;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;

public class ELEM_151412_ELEM_151349_VerifyUserIsAbleToCloseCasefromSMStage extends NoLoginWebTest {

    @TmsLinks({@TmsLink("ELEM-151412"), @TmsLink("ELEM-151349")})
    @Description("To verify user should not be able to close case directly when it is invalid but reports are scheduled or submitted via FE stage")
    @Test(groups = {"ELEM-151412","ELEM-151349", "SanityV8", "V8", "Promethium_Sanity"})
    public void verifyUserIsAbleToCloseCasefromSMStage_ELEM151412_ELEM151349Test() {
        AppUser cpSupervisorUser = AppUser.CASE_PROCESSING_SUPERVISOR;
        InboxComponentModel model = InboxComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-151412").getCSR_NUMBER().get(0)))
                .id(String.valueOf(TestData.csvMap.get("ELEM-151412").getCSR_ID().get(0)))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId())).trigger();
        add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser)).trigger();
        add(new AddNewReportCP(getReportModel())).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId())).trigger();
        add(new EditCaseFillAllFieldsAndSaveFeature(CaseComponentModel.builder().caseValidity(CaseValidity.INVALID_CASE).build()));
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().caseValidity(CaseValidity.INVALID_CASE).build()));

        add(new PassDataEntryStageFeature(model, UIStrings.CORRECTED_DATA, cpSupervisorUser))
                .add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser))
                .add(new PassReviewStageAndVerifyAvailableTargetOptionsFeature(UIStrings.CORRECTED_DATA,
                        List.of(CaseStage.FINALIZATION.getName()),
                        List.of(CaseStage.CLOSED.getName())))
                .add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser))
                .add(new PassFinalizationStageAndVerifyAvailableTargetOptionsFeature(UIStrings.CORRECTED_DATA,
                        List.of(CaseStage.SUBMISSION.getName()),
                        List.of(CaseStage.CLOSED.getName())))
                .add(new DeleteAllReportsForCaseFeature(CaseComponentModel.builder()
                        .caseId(model.getId())
                        .caseNumber(model.getCaseNumber())
                        .build()))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(model.getId()))
                .add(new ChangeCaseOwnerFeature(model.getId(), cpSupervisorUser))
                .add(new PassSubmissionStageFeature(UIStrings.CORRECTED_DATA))
                .add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder().workflowState(CaseStatus.CLOSED).build()))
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
}
