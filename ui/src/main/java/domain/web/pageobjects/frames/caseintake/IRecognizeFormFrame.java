package domain.web.pageobjects.frames.caseintake;

import domain.web.pageobjects.overlays.recognizeform.IVerificationRecognizeFormOverlay;

public interface IRecognizeFormFrame {

    IVerificationRecognizeFormOverlay validate();

    IRecognizeFormFrame selectDocumentType(String formType);

    IVerificationRecognizeFormOverlay validateAllFields();

    IVerificationRecognizeFormOverlay clickReview();
}
