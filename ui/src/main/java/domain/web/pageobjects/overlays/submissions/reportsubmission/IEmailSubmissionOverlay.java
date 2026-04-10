package domain.web.pageobjects.overlays.submissions.reportsubmission;

import java.util.List;

public interface IEmailSubmissionOverlay {

    IEmailSubmissionOverlay verifyDocumentsNames(List<String> documentsName);

    IEmailSubmissionOverlay verifyDocumentsTableIsEmpty();

    IEmailSubmissionOverlay verifyFinalReportExist();

    IEmailSubmissionOverlay verifyFinalPreviewReportExist();

    IEmailSubmissionOverlay verifyToSectionExist();

    IEmailSubmissionOverlay verifySubjectSectionExist();

    IEmailSubmissionOverlay verifyEmailSubmissionSubject(String caseNumber, String reportName);

    IEmailSubmissionOverlay verifyEmailSubmissionSubjectEditable();

    IEmailSubmissionOverlay verifyEmailSubmissionToSectionValue(String email);

    IEmailSubmissionOverlay verifyEmailSubmissionToSectionDisabled();

    IEmailSubmissionOverlay verifyReportPreviewButtonDisplayedForDocuments(List<String> documentsName);

    IEmailSubmissionOverlay verifySelectCheckboxDisplayedForDocuments(List<String> documentsName);

    IEmailSubmissionOverlay selectCheckboxDisplayedForDocuments(List<String> documentsName);

    IEmailSubmissionOverlay verifyEmailSubmissionBodyContainsTexts(List<String> emailBodyTexts);

    IEmailSubmissionOverlay verifyEmailSubmissionBodyContainsText(String emailBodyText);

    void clickSendButton();
}
