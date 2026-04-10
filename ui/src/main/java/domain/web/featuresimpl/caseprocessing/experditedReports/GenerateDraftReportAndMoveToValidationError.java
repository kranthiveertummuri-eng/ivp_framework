package domain.web.featuresimpl.caseprocessing.experditedReports;

import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelWithoutStatusNew;

public class GenerateDraftReportAndMoveToValidationError implements Feature {

    private final ReportModel reportModel;
    private ICaseGrid caseGrid;

    public GenerateDraftReportAndMoveToValidationError(ReportModel reportModel) {
        this.reportModel = reportModel;
    }

    @Override
    public void init() {
        caseGrid = SubmissionsPageFactory
                .getNavigationPanel()
                .openRegulatoryReports()
                .caseGrid();
    }

    @Override
    public void execute() {
        caseGrid.draftReport(getReportModelNew(reportModel));

        caseGrid
                .waitForStatusChanged(getReportModelWithoutStatusNew(reportModel), "Validation Error");

        new GlobalHeader().closeActiveSubtabForCI();
    }
}
