package domain.web.pageobjects.overlays.submissions.submissiontracking;

public interface IReportViewerOverlay<T> {

    T clickCancelButton();

    IReportViewerOverlay<T> verifyCaseNumber(String idNumber);

    IReportViewerOverlay<T> verifyReportForm(String idNumber);
}
