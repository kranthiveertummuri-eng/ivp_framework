package domain.web.pageobjects.overlays.recognizeform;

import domain.web.pageobjects.pages.caseintake.recognizeformpage.IRecognizeFormPage;

public interface IVerificationRecognizeFormOverlay {

    IVerificationRecognizeFormOverlay verifyPopupDisplayed();

    IRecognizeFormPage ok();

    IRecognizeFormPage cancel();
}
