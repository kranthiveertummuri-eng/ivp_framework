package domain.web.pageobjects.overlays.submissions.reportscheduler;


import domain.web.pageobjects.pages.submissions.report.IReportPageBoxPreviewLayoutFrame;

public interface IReportPreviewOverlay {

    IReportPageBoxPreviewLayoutFrame isReportPageBoxPreviewLayoutFrameDisplayed();

    IReportPageBoxPreviewLayoutFrame getReportPageBoxPreviewLayoutFrame();

    IReportPageBoxPreviewLayoutFrame close();
}
