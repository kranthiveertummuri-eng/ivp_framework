package domain.web.pageobjects.overlays.submissions.reportscheduler;


import domain.web.pageobjects.overlays.submissions.reportsubmission.IEmailSubmissionOverlay;

public interface IICSRAttachmentSelectionConfirmationOverlay {

    IEmailSubmissionOverlay clickYesButton();

    ICSRAttachmentSelectionOverlay clickYesForSchedulerTabButton();

    IEmailSubmissionOverlay clickNoButton();

    IEmailSubmissionOverlay clickNoForSchedulerTabButton();

    IEmailSubmissionOverlay verifyEmailSubmissionPromptMessageDoesNotAppeared();
}
