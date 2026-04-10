package domain.web.featuresimpl.whole_test.promethium_sm;

import data.dto.SubmissionsSearchParametersDto;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseSubmission.ICaseGrid;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import utils.DateUtil;
import utils.TestContext;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import static data.enums.casesubmission.CPReportColumns.REPORT_STATUS;
import static data.enums.casesubmission.SignificantForIcsrReporting.NON_SIGNIFICANT;
import static data.enums.casesubmission.SignificantForIcsrReporting.SIGNIFICANT;
import static data.enums.casesubmission.Status.*;
import static data.enums.casesubmission.reportscheduler.Destination.CLIENT_REVIEW;
import static data.enums.casesubmission.reportscheduler.Destination.SM_TEST_4;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelNew;
import static domain.web.helpers.utils.CaseModelUtil.getReportModelWithoutStatusNew;

public class VerifyGenerateDraftEnabled_ELEM152070Impl implements Feature {

    private ReportModel reportModel1, reportModel2, reportModel3;
    private ICaseGrid caseGrid;

    public VerifyGenerateDraftEnabled_ELEM152070Impl(List<ReportModel> reportModelList) {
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
        //Generate Draft Report for 1st report and verify status is changed to In Progress
        var caseGrid1 = caseGrid.verifyRow(getReportModelNew(reportModel1));
        caseGrid1.draftReport(getReportModelNew(reportModel1));
        caseGrid1.verifyReportStatusChanged(getReportModelNew(reportModel1), IN_PROGRESS.getStatus());

        //Regenerate report with validation error status and verify status is changed to In Progress
        caseGrid1
                .waitForStatusChanged(getReportModelNew(reportModel2), VALIDATION_ERROR.getStatus())
                .openValidationModalOverlay(getReportModelNew(reportModel2))
                .ClickButtonInValidationWindow();
        caseGrid1.verifyReportStatusChanged(getReportModelNew(reportModel2), IN_PROGRESS.getStatus());

        //Regenerate report with generation error status and verify status is changed to In Progress
        caseGrid1
                .waitForStatusChanged(getReportModelNew(reportModel3), GENERATION_ERROR.getStatus())
                .openGenerationErrorModalOverlay(getReportModelNew(reportModel3))
                .regenerateReport();
        caseGrid1.verifyReportStatusChanged(getReportModelNew(reportModel3), IN_PROGRESS.getStatus());
    }
}
