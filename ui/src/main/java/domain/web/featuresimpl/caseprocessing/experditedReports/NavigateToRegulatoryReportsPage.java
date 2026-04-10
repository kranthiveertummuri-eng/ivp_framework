package domain.web.featuresimpl.caseprocessing.experditedReports;

import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.salesforce.GlobalHeader;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import domain.web.pageobjects.pages.caseprocessing.regulatoryReports.IReportListPage;
import utils.JavaScriptFunction;

public class NavigateToRegulatoryReportsPage implements Feature {
    IReportListPage reportListPage;
    public NavigateToRegulatoryReportsPage(){
    }
    @Override
    public void init() {
    }

    @Override
    public void execute() {
        reportListPage = SubmissionsPageFactory
                .getNavigationPanel()
                .openRegulatoryReports();
        JavaScriptFunction.waitForHTML();
    }
}
