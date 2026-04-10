package domain.web.pageobjects.overlays.submissions.reportsubmission;


import domain.web.pageobjects.pages.submissions.reportsubmission.IReportSubmissionPage;

public interface ISubmitJustificationOverlay {

    ISubmitJustificationOverlay selectSubmitReason(String submitReason);

    IReportSubmissionPage cancel();

    IReportSubmissionPage save();

    ISubmitJustificationOverlay verifySubmitNotesIsEmpty();

    ISubmitJustificationOverlay verifyInputSubmitNotesErrorMessage();
}
