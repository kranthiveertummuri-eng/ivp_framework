package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface IDeleteSourceGroupOverlay {
    IDeleteSourceGroupOverlay verifyPopupDisplayed();

    IDeleteSourceGroupOverlay verifyMessage();

    IDeleteSourceGroupOverlay verifySaveButtonDisplayed();

    IDeleteSourceGroupOverlay verifyCancelButtonDisplayed();

    IInboxItemRecordPage save();

    IInboxItemRecordPage cancel();
}
