package domain.web.pageobjects.overlays.submissions.reportsubmission;

public interface INoSubmissionOverlay<T> {

    INoSubmissionOverlay setNonSubmissionReason(String reason);

    INoSubmissionOverlay verifyErrorMessage();

    INoSubmissionOverlay verifyIsReasonEmpty();

    T cancel();

    T save();

    INoSubmissionOverlay verifySaveButtonDisabled();

    INoSubmissionOverlay setNotes(String notes);
}
