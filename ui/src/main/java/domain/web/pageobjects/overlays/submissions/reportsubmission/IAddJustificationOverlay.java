package domain.web.pageobjects.overlays.submissions.reportsubmission;

import domain.web.pageobjects.pages.submissions.report.IReportPage;

public interface IAddJustificationOverlay {
    abstract IAddJustificationOverlay setDeleteJustification(String reason);

    IAddJustificationOverlay setDeleteJustificationText();

    IAddJustificationOverlay verifyDeleteJustificationEnabled();

    IAddJustificationOverlay addJustification(String justification);

    IReportPage cancel();

    IReportPage save();

    IAddJustificationOverlay verifySaveButtonDisablet();
}
