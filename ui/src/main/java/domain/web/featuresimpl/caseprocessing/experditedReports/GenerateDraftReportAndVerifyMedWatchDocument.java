package domain.web.featuresimpl.caseprocessing.experditedReports;

import com.codeborne.selenide.Selenide;
import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.overlays.submissions.reportscheduler.IDraftReportPreviewOverlay;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import java.util.List;

import static data.enums.casesubmission.Status.SCHEDULER;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelWithoutStatusNew;


public class GenerateDraftReportAndVerifyMedWatchDocument implements Feature {

    private final ReportModel reportModel;
    private final List<String> medWatchText;
    private ICaseGrid caseGrid;

    public GenerateDraftReportAndVerifyMedWatchDocument(ReportModel reportModel, List<String> medWatchText) {
        this.reportModel = reportModel;
        this.medWatchText = medWatchText;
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
        WaitUtils.waitForSpinnerToDisappear();
        var caseGrid1 = caseGrid.verifyRow(getReportModelNew(reportModel, SCHEDULER));
        caseGrid1.draftReport(getReportModelNew(reportModel));

        IDraftReportPreviewOverlay draftOverlay = caseGrid1.waitForButtonChanged(getReportModelWithoutStatusNew(reportModel), "Draft Preview")
                .draftPreviewReport(getReportModelNew(reportModel));
        draftOverlay.getReportPageBoxPreviewLayoutFrame().verifyMedWatchReportContainText(medWatchText);
        draftOverlay.closeDraftOverlay();

        WaitUtils.waitForSpinnerToDisappear();
        Selenide.sleep(5000);
    }
}