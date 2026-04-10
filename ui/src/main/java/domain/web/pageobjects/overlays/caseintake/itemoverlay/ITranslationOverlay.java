package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface ITranslationOverlay {

    ITranslationOverlay selectLanguage(String language);

    ITranslationOverlay verifyPopupOpen();

    IInboxItemRecordPage clickProceedBtn();

}
