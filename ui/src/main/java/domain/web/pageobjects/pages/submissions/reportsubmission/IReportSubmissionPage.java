package domain.web.pageobjects.pages.submissions.reportsubmission;


import domain.web.pageobjects.components.caseSubmission.ISearch;
import domain.web.pageobjects.overlays.submissions.reportsubmission.IICSRAttachmentSelectionConfirmationOverlay;
import domain.web.pageobjects.overlays.submissions.reportsubmission.IManualSubmissionOverlay;
import domain.web.pageobjects.overlays.submissions.reportsubmission.INoSubmissionOverlay;
import domain.web.pageobjects.overlays.submissions.reportsubmission.ISubmitJustificationOverlay;
import domain.web.pageobjects.pages.submissions.repostscheduler.IReportSchedulerTableCases;

import java.util.List;


public interface IReportSubmissionPage {

    ISearch<IReportSubmissionPage> search();

    IReportSubmissionPage verifyNoSubmitButtonState(boolean isButtonDisabled);

    IReportSubmissionPage verifyManualSubmissionButtonState(boolean isButtonDisabled);

    IReportSubmissionPage verifyElectronicSubmitButtonState(boolean isButtonDisabled);

    IReportSubmissionPage verifyEmailSubmissionButtonState(boolean isButtonDisabled);

    IReportSubmissionPage verifyButtonMissed(String buttonsName);

    IReportSubmissionPage verifyButtonExist(String buttonName);

    IManualSubmissionOverlay openSettingsButton();

    IReportSubmissionPage openSettingsButtonNew();

    IManualSubmissionOverlay manualSubmit();

    IReportSubmissionPage resubmitReport();

    IICSRAttachmentSelectionConfirmationOverlay emailSubmission();

    ISubmitJustificationOverlay submit();

    INoSubmissionOverlay noSubmit();

    IReportSubmissionPage verifySubmitButtonDisabled();

    IReportSchedulerTableCases<IReportSubmissionPage> reportSubmissionTableCases();

    INoSubmissionOverlay getNoSubmissionOverlay();

    INoSubmissionOverlay verifyAlertMessage(String message);

    List<String> getCases();
}
