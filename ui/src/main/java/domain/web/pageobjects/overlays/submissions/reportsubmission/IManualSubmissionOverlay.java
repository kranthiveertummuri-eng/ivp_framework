package domain.web.pageobjects.overlays.submissions.reportsubmission;

import domain.web.pageobjects.components.caseSubmission.IDatePicker;
import domain.web.pageobjects.pages.submissions.reportsubmission.IReportSubmissionPage;

import java.io.File;
import java.time.LocalDate;
import java.util.List;

public interface IManualSubmissionOverlay {

    IDatePicker<IManualSubmissionOverlay> datePicker();

    IManualSubmissionOverlay setTransmittedDate(LocalDate transmittedDateValue);

    IManualSubmissionOverlay clearTransmittedDate();

    IManualSubmissionOverlay verifyMarkForSubmissionOverlayIsAppeared();

    IManualSubmissionOverlay verifyTransmittedDateRedBorder();

    IManualSubmissionOverlay verifyTransmittedDateError(String errorMessage);

    IManualSubmissionOverlay setSubmittedDate(LocalDate submittedDateValue);

    IManualSubmissionOverlay clearSubmittedDate();

    IManualSubmissionOverlay setTransmissionComment(String transmissionCommentValue);

    IManualSubmissionOverlay setTransmittedDateManually(LocalDate transmittedDateValue);

    IManualSubmissionOverlay setLateSubmissionJustification(String lateSubmissionJustification);

    Boolean isLateSubmissionJustificationExist();

    IManualSubmissionOverlay verifyLateSubmissionJustificationRequired();

    IManualSubmissionOverlay setSubmittedDateManually(LocalDate submittedDateValue);

    IManualSubmissionOverlay verifySubmittedDateError(String message);

    IManualSubmissionOverlay verifySubmittedDateDisabled();

    IManualSubmissionOverlay verifySubmittedDateVisible();

    IManualSubmissionOverlay verifySubmittedDateRedBorder();

    IReportSubmissionPage cancel();

    IReportSubmissionPage save();

    IManualSubmissionOverlay verifyAddAttachmentSectionExist();

    IManualSubmissionOverlay verifyUploadAttachmentSectionExist();

    IManualSubmissionOverlay verifyAttachmentTypeIsSelected(String attachmentType);

    IManualSubmissionOverlay selectAttachmentType(String attachmentType);

    IManualSubmissionOverlay verifyAttachmentTypeDropdownItems(List<String> attachmentTypes);

    IManualSubmissionOverlay fillDescription();

    IManualSubmissionOverlay clearDescription();

    IManualSubmissionOverlay verifyDescriptionFieldIsExist();

    IManualSubmissionOverlay verifyDescriptionIsEmpty();

    IManualSubmissionOverlay verifySubmittedDateIsEmpty();

    IManualSubmissionOverlay verifySubmittedDateIsExist();

    IManualSubmissionOverlay verifySaveButtonState(Boolean isSaveButtonEnable);

    IManualSubmissionOverlay verifyAttachmentMarkedAsRequired();

    IManualSubmissionOverlay verifySubmittedDateMarkedAsRequired();

    IManualSubmissionOverlay setAttachmentType(String attachmentType);

    IManualSubmissionOverlay uploadFile(File file);

    IManualSubmissionOverlay verifyDescriptionFieldNotExist();

    IManualSubmissionOverlay verifyUploadFieldIsExist();

    IManualSubmissionOverlay verifySuccessUploadFile(File file);

    IManualSubmissionOverlay verifyUploadFieldNotExist();

    IManualSubmissionOverlay verifyFileCantBeLoaded();
}
