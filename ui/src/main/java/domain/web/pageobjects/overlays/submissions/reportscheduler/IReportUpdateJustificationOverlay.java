package domain.web.pageobjects.overlays.submissions.reportscheduler;


import domain.web.pageobjects.pages.submissions.report.IReportPage;

public interface IReportUpdateJustificationOverlay {

    IReportUpdateJustificationOverlay setUpdateJustificationReason(String reason);

    IReportUpdateJustificationOverlay verifyUpdateJustificationReasonEditable();

    IReportPage cancel();

    IReportPage save();
}
