package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface IAddToAllGroupsOverlay {

    IAddToAllGroupsOverlay verifyPopupDisplayed();

    IAddToAllGroupsOverlay verifyMessage(String message);

    IAddToAllGroupsOverlay verifyYesButtonDisplayed();

    IAddToAllGroupsOverlay verifyNoButtonDisplayed();

    IAddToAllGroupsOverlay yes();

    IInboxItemRecordPage no();
}
