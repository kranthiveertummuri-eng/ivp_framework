package domain.web.pageobjects.pages.caseintake.recognizeformpage;

import domain.web.pageobjects.frames.caseintake.IRecognizeFormFrame;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface IRecognizeFormPage {

    IRecognizeFormPage verifyRecognizeFormOpened();

    IRecognizeFormFrame openRecognizeFormFrame();

    IInboxItemRecordPage closeRecognizeForm();
}
