package domain.web.featuresimpl.caseprocessing.experditedReports;

import com.codeborne.selenide.Selenide;
import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelWithoutStatusNew;

public class GenerateDraftReportAndVerifyRestrictionMessage implements Feature {

    private final ReportModel reportModel;
    private final String caseNumber;
    private ICaseGrid caseGrid;

    public GenerateDraftReportAndVerifyRestrictionMessage(String caseNumber, ReportModel reportModel) {
        this.reportModel = reportModel;
        this.caseNumber = caseNumber;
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

        var draftOverlay = caseGrid.waitForButtonChanged(getReportModelWithoutStatusNew(reportModel), "Draft Preview")
                .draftPreviewReport(getReportModelNew(reportModel));

        draftOverlay.getReportPageBoxPreviewLayoutFrame()
                .verifyUserIsRestrictedToPreviewReport();

        draftOverlay.closeDraftOverlay();
    }
}
