package domain.web.pageobjects.overlays.submissions.reportscheduler;

import domain.web.pageobjects.pages.submissions.report.IReportPageBoxPreviewLayoutFrame;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerCaseList;

public interface IDraftReportPreviewOverlay {

    IReportPageBoxPreviewLayoutFrame getReportPageBoxPreviewLayoutFrame();

    IReportSchedulerCaseList regenerateReportAfterCaseUpdates();

    IReportSchedulerCaseList closeDraftOverlay();
}
