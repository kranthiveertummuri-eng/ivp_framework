package domain.web.pageobjects.overlays.submissions.reportscheduler;



import domain.web.pageobjects.overlays.submissions.reportsubmission.IEmailSubmissionOverlay;

import java.util.List;

public interface ICSRAttachmentSelectionOverlay {

    ICSRAttachmentSelectionOverlay selectCheckboxDisplayedForDocuments(List<String> documentsName);

    IEmailSubmissionOverlay verifyDocumentsNames(List<String> documentsName);

    void clickSendButton();
}
