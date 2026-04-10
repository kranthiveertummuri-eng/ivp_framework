package domain.web.featuresimpl.whole_test.promethium_sm;

import data.models.caseSubmission.ReportModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.SubmissionsPageFactory;

import java.util.List;

import static data.enums.casesubmission.Status.*;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;

public class VerifyGenerateDraftDisabled_ELEM152068Impl implements Feature {

    private ReportModel reportModel1, reportModel2, reportModel3;
    private ICaseGrid caseGrid;

    public VerifyGenerateDraftDisabled_ELEM152068Impl(List<ReportModel> reportModelList) {
        this.reportModel1 = reportModelList.get(0);
        this.reportModel2 = reportModelList.get(1);
        this.reportModel3 = reportModelList.get(2);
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
        //Verify Draft button in the EU BU report with Scheduled status is disabled
        var caseGrid1 = caseGrid.verifyRow(getReportModelNew(reportModel1));
        caseGrid1.verifyDraftButtonIsPresentAndDisabled(getReportModelNew(reportModel1));

        //Verify Draft button in the EU BU report with Validation Error status is disabled
        caseGrid1.verifyDraftButtonIsPresentAndDisabled(getReportModelNew(reportModel2));

        //Verify Regenerate button in the EU BU report with Generation Error status is blocked
        caseGrid1.verifyDraftButtonIsPresentAndDisabled(getReportModelNew(reportModel3));
    }
}
