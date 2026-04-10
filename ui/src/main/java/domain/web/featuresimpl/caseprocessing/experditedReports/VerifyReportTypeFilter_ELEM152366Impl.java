package domain.web.featuresimpl.caseprocessing.experditedReports;

import com.codeborne.selenide.Selenide;
import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.caseprocessing.regulatoryReports.IReportListPage;

import java.util.Map;

import static data.enums.casesubmission.ReportType.EXPEDITED;
import static data.enums.casesubmission.ReportType.NON_EXPEDITED;
import static data.enums.casesubmission.Status.SCHEDULER;
import static data.enums.casesubmission.reportscheduler.Destination.FDA;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static utils.JavaScriptFunction.waitForHTML;

public class VerifyReportTypeFilter_ELEM152366Impl implements Feature {
    ReportModel expeditedReportModel, nonExpeditedReportModel;
    IReportListPage reportListPage;

    public VerifyReportTypeFilter_ELEM152366Impl(ReportModel expeditedReportModel, ReportModel nonExpeditedReportModel) {
        this.expeditedReportModel = expeditedReportModel;
        this.nonExpeditedReportModel = nonExpeditedReportModel;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        //Put filter for Expedited report type and verify non-expedited report is not visible
       reportListPage= SubmissionsPageFactory
                .getReportListPage()
                .selectReportTypeFilter(Map.of(EXPEDITED.getReportType(), true, NON_EXPEDITED.getReportType(), false))
                .clickSearch();

       reportListPage
               .caseGrid()
               .verifyRow(getReportModelNew(expeditedReportModel, SCHEDULER))
               .verifyRowMissing(getReportModelNew(nonExpeditedReportModel, SCHEDULER));

        //Put filter for Non-Expedited report type and verify Expedited report is not visible
        reportListPage= SubmissionsPageFactory
                .getReportListPage()
                .selectReportTypeFilter(Map.of(EXPEDITED.getReportType(), false, NON_EXPEDITED.getReportType(), true))
                .clickSearch();

        reportListPage
                .caseGrid()
                .verifyRow(getReportModelNew(nonExpeditedReportModel, SCHEDULER))
                .verifyRowMissing(getReportModelNew(expeditedReportModel, SCHEDULER));

        //Put filter on Reporting Destination with report type filter
        reportListPage= SubmissionsPageFactory
                .getReportListPage()
                .selectReportTypeFilter(Map.of(EXPEDITED.getReportType(), false, NON_EXPEDITED.getReportType(), true))
                .selectReportingDestinationFilter(nonExpeditedReportModel.getDestination())
                .clickSearch();

        reportListPage
                .caseGrid()
                .verifyRow(getReportModelNew(nonExpeditedReportModel, SCHEDULER))
                .verifyRowMissing(getReportModelNew(expeditedReportModel, SCHEDULER));

        Selenide.refresh();
        waitForHTML();

        //Put such a filter which returns no results.
        reportListPage= SubmissionsPageFactory
                .getReportListPage()
                .selectReportTypeFilter(Map.of(EXPEDITED.getReportType(), false, NON_EXPEDITED.getReportType(), true))
                .selectReportingDestinationFilter(FDA.getDestination())
                .clickSearch();

        reportListPage
                .caseGrid()
                .verifyNoReportsForSubmissionMessage();


    }
}
