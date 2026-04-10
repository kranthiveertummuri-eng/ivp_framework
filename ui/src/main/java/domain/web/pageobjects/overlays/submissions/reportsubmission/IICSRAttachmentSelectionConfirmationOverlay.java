package domain.web.pageobjects.overlays.submissions.reportsubmission;

import domain.web.pageobjects.overlays.submissions.reportscheduler.ICSRAttachmentSelectionOverlay;

public interface IICSRAttachmentSelectionConfirmationOverlay {

    IEmailSubmissionOverlay clickYesButton();

    ICSRAttachmentSelectionOverlay clickYesForSchedulerTabButton();

    IEmailSubmissionOverlay clickNoButton();

    IEmailSubmissionOverlay clickNoForSchedulerTabButton();

    IEmailSubmissionOverlay verifyEmailSubmissionPromptMessageDoesNotAppeared();
}
