package domain.web.featuresimpl.caseprocessing.experditedReports;

import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.caseprocessing.regulatoryReports.IReportListPage;

public class AddNewReportCP implements Feature {
    IReportListPage reportListPage;
    ReportModel reportModel;
    public AddNewReportCP(ReportModel reportModel){
        this.reportModel= reportModel;
    }
    @Override
    public void init() {
        reportListPage = SubmissionsPageFactory
                .getNavigationPanel()
                .openRegulatoryReports();
    }

    @Override
    public void execute() {
        reportListPage
                .addNewReport()
                .fillReportDetails(reportModel)
                .save();

        new GlobalHeader().closeActiveSubtabForCI();
    }
}
