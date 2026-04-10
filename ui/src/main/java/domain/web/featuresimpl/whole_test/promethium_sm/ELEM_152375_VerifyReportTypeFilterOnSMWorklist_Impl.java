package domain.web.featuresimpl.whole_test.promethium_sm;

import data.dto.SubmissionsSearchParametersDto;
import data.enums.casesubmission.ReportType;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.submissions.SubmissionsBaseFeature;
import domain.web.pageobjects.pages.submissions.submissionsworklist.ISubmissionsWorklistPage;
import utils.DateUtil;
import utils.TestContext;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Map;

import static data.enums.casesubmission.ReportColumns.REPORT_NAME;
import static data.enums.casesubmission.ReportType.*;
import static data.enums.casesubmission.SignificantForIcsrReporting.NON_SIGNIFICANT;
import static data.enums.casesubmission.SignificantForIcsrReporting.SIGNIFICANT;
import static data.enums.casesubmission.SubmissionsWorklistColumns.*;
import static data.enums.casesubmission.reportscheduler.CaseInitialFU.FU1;
import static data.enums.casesubmission.reportscheduler.Destination.CLIENT_REVIEW;
import static data.enums.casesubmission.reportscheduler.Destination.SM_TEST_4;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;

public class ELEM_152375_VerifyReportTypeFilterOnSMWorklist_Impl extends SubmissionsBaseFeature implements Feature {

    private CaseComponentModel caseModel;
    private ISubmissionsWorklistPage worklistPage;

    public ELEM_152375_VerifyReportTypeFilterOnSMWorklist_Impl(CaseComponentModel caseModel) {
        this.caseModel = caseModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        openReportSchedulerPage();

        //Add Client Review Destination Report in Case 1
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .caseNumber(caseModel.getCaseNumber())
                        .build())
                .clickSearchButton();

        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .getCaseGrid(caseModel.getCaseNumber())
                .clickAddNew()
                .fillReportDetails(reportModel_ClientReview_Expedited())
                .save();

        //Add SM Test 4 PDF Destination Report in Case 2
        SubmissionsPageFactory
                .getSubmissionsPage()
                .expandSearchParameters()
                .fillSearchFields(SubmissionsSearchParametersDto
                        .builder()
                        .caseNumber(caseModel.getCaseNumber())
                        .build())
                .clickSearchButton();

        SubmissionsPageFactory
                .getReportSchedulerCaseList()
                .reportSchedulerTableCases()
                .getCaseGrid(caseModel.getCaseNumber())
                .clickAddNew()
                .fillReportDetails(reportModel_SMTest4_NonExpedited())
                .save();

        //Step -5
//        Put Report Filter as EXPEDITED
//        Verify the results
//        Verify the column present on grid named as Report Type
        worklistPage = openSubmissionsWorklistPage();

        worklistPage.clickOnFilterButton()
                .verifyReportTypeValue(EXPEDITED.getReportType() + ", " + NON_EXPEDITED.getReportType())
                .clear();

        worklistPage
                .getWorkListSearch()
                .selectReportTypeFilter(Map.of(EXPEDITED.getReportType(), true, NON_EXPEDITED.getReportType(), false))
                        .setCaseId(caseModel.getCaseNumber())
                                .search();

        Map<String, String> reportToVerify = Map.of(REPORTING_DESTINATION.getColumn(), reportModel_ClientReview_Expedited().getDestination(),
                REPORT_FORM.getColumn(), reportModel_ClientReview_Expedited().getReportForm(),
                REPORT_TYPE.getColumn(), EXPEDITED.getReportType().toUpperCase());

        Map<String, String> reportMissing = Map.of(REPORTING_DESTINATION.getColumn(), reportModel_SMTest4_NonExpedited().getDestination(),
                REPORT_FORM.getColumn(), reportModel_SMTest4_NonExpedited().getReportForm());

        worklistPage.verifyRow(reportToVerify);
        worklistPage.verifyRowMissing(reportMissing);

        //Step_6
//        Again , Put Report Filter as NON- EXPEDITED
//        Verify the results
        worklistPage
                .getWorkListSearch()
                .clear();

        worklistPage
                .getWorkListSearch()
                .selectReportTypeFilter(Map.of(EXPEDITED.getReportType(), false, NON_EXPEDITED.getReportType(), true))
                .setCaseId(caseModel.getCaseNumber())
                .search();

        reportToVerify = Map.of(REPORTING_DESTINATION.getColumn(), reportModel_SMTest4_NonExpedited().getDestination(),
                REPORT_FORM.getColumn(), reportModel_SMTest4_NonExpedited().getReportForm(),
                REPORT_TYPE.getColumn(), NON__EXPEDITED.getReportType().toUpperCase());

        reportMissing = Map.of(REPORTING_DESTINATION.getColumn(), reportModel_ClientReview_Expedited().getDestination(),
                REPORT_FORM.getColumn(), reportModel_ClientReview_Expedited().getReportForm());

        worklistPage.verifyRow(reportToVerify);
        worklistPage.verifyRowMissing(reportMissing);

        //Step-7
//        Add more filters in conjunction to Report type filter
//        destination Or Report status
        worklistPage
                .getWorkListSearch()
                .clear();

        worklistPage
                .getWorkListSearch()
                .selectReportTypeFilter(Map.of(EXPEDITED.getReportType(), true, NON_EXPEDITED.getReportType(), false))
                .openReportDestinationOverlayWorklist()
                .selectValue(reportModel_ClientReview_Expedited().getDestination());

        worklistPage
                .getWorkListSearch()
                .setCaseId(caseModel.getCaseNumber())
                .search();

       reportToVerify = Map.of(REPORTING_DESTINATION.getColumn(), reportModel_ClientReview_Expedited().getDestination(),
                REPORT_FORM.getColumn(), reportModel_ClientReview_Expedited().getReportForm(),
                REPORT_TYPE.getColumn(), EXPEDITED.getReportType().toUpperCase());

       reportMissing = Map.of(REPORTING_DESTINATION.getColumn(), reportModel_SMTest4_NonExpedited().getDestination(),
                REPORT_FORM.getColumn(), reportModel_SMTest4_NonExpedited().getReportForm());

        worklistPage.verifyRow(reportToVerify);
        worklistPage.verifyRowMissing(reportMissing);
    }

    public ReportModel reportModel_SMTest4_NonExpedited() {
        return new ReportModelBuilder()
                .destination(SM_TEST_4.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .reportType(ReportType.NON_EXPEDITED.getReportType())
                .build();
    }

    public ReportModel reportModel_ClientReview_Expedited() {
        return new ReportModelBuilder()
                .destination(CLIENT_REVIEW.getDestination())
                .reportForm(CIOMS_I.getReportForm())
                .timeline("5")
                .protectConfidentiality(false)
                .reportType(EXPEDITED.getReportType())
                .build();
    }
}
