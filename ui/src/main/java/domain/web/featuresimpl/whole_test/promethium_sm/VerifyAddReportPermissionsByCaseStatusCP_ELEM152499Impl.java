package domain.web.featuresimpl.whole_test.promethium_sm;

import data.constans.UIStrings;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseprocessing.PassDataEntryStageFeature;
import domain.web.featuresimpl.caseprocessing.PassFinalizationStageFeature;
import domain.web.featuresimpl.caseprocessing.PassReviewStageFeature;
import domain.web.featuresimpl.caseprocessing.PassSubmissionStageFeature;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.OpenCaseProcessingAppAndOpenCaseByIdFeature;
import domain.web.featuresimpl.submissions.DeleteAllReportsForCaseFeature;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.components.salesforce.IGlobalHeader;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.caseprocessing.regulatoryReports.IReportListPage;
import domain.web.pageobjects.pages.submissions.SubmissionsBaseFeature;
import domain.web.pageobjects.pages.submissions.submissionsworklist.ISubmissionsWorklistPage;

import static data.enums.casesubmission.ReportType.EXPEDITED;
import static data.enums.casesubmission.reportscheduler.Destination.*;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifyAddReportPermissionsByCaseStatusCP_ELEM152499Impl extends SubmissionsBaseFeature implements Feature {

    IReportListPage reportListPage;
    CaseComponentModel caseModel;

    public VerifyAddReportPermissionsByCaseStatusCP_ELEM152499Impl(CaseComponentModel caseModel) {
        this.caseModel = caseModel;
    }

    @Override
    public void init() {
        reportListPage = SubmissionsPageFactory
                .getNavigationPanel()
                .openRegulatoryReports();
    }

    @Override
    public void execute() {
        //Add new report when case is in Data Entry Stage
        reportListPage
                .addNewReport()
                .fillReportDetails(getReportModel1())
                .save();

        reportListPage.caseGrid().verifyRow(getReportModelNew(getReportModel1()));

        new GlobalHeader().closeActiveSubtabForCI();

        //Move Case to Medical Review stage
        new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR).execute();
        new PassDataEntryStageFeature(caseModel.getCaseId(),
                UIStrings.CORRECTED_DATA, AppUser.CASE_PROCESSING_SUPERVISOR).execute();

        //Verify User is able to add report when case is in Review stage
        SubmissionsPageFactory
                .getNavigationPanel()
                .openRegulatoryReports();
        reportListPage
                .addNewReport()
                .fillReportDetails(getReportModel2())
                .save();

        reportListPage.caseGrid().verifyRow(getReportModelNew(getReportModel2()));

        new GlobalHeader().closeActiveSubtabForCI();

        //Move Case to Finalization stage
        new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR).execute();
        new PassReviewStageFeature(UIStrings.CORRECTED_DATA).execute();

        //Verify User is able to add report when case is in finalization stage
        SubmissionsPageFactory
                .getNavigationPanel()
                .openRegulatoryReports();

        reportListPage
                .addNewReport()
                .fillReportDetails(getReportModel3())
                .save();

        reportListPage.caseGrid().verifyRow(getReportModelNew(getReportModel3()));

        new GlobalHeader().closeActiveSubtabForCI();

        //Move Case to Submissions stage
        new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR).execute();
        new PassFinalizationStageFeature(UIStrings.CORRECTED_DATA).execute();

        //Verify Add New Button is disabled when case is in Submission Stage
        SubmissionsPageFactory
                .getNavigationPanel()
                .openRegulatoryReports();

        reportListPage
                .verifyAddNewButtonDisabled();

        new GlobalHeader().closeActiveSubtabForCI();

        //Move Case to Closed stage
        new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR).execute();
        //Delete All the reports created via iSchedule/Manual flow
        new DeleteAllReportsForCaseFeature(caseModel).execute();
        new GlobalHeader().closeActiveSubtabForCI();

        PassSubmissionStageFeature passSubmissionStage = new PassSubmissionStageFeature(UIStrings.CORRECTED_DATA);
        passSubmissionStage.init();
        passSubmissionStage.execute();

        //Verify Add New Button is disabled when case is in Submission Stage
        SubmissionsPageFactory
                .getNavigationPanel()
                .openRegulatoryReports();

        reportListPage
                .verifyAddNewButtonDisabled();
    }

    public ReportModel getReportModel1(){
        return new ReportModelBuilder()
                .destination(SM_TEST_4.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .build();
    }

    public ReportModel getReportModel2(){
        return new ReportModelBuilder()
                .destination(CLIENT_REVIEW.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .build();
    }

    public ReportModel getReportModel3(){
        return new ReportModelBuilder()
                .destination(SDEA.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .build();
    }
}
