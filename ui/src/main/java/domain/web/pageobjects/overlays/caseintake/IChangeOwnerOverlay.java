package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.util.List;

public interface IChangeOwnerOverlay {

    IChangeOwnerOverlay searchOwner(String owner);

    IChangeOwnerOverlay selectOwner(String owner);

    IChangeOwnerOverlay selectOwnerType(String ownerType);

    IInboxItemRecordPage save();

    IInboxItemRecordPage cancel();

    IChangeOwnerOverlay verifyUsers(List<String> users);

    IChangeOwnerOverlay verifyAbilityToChangeOwner(boolean state);

    IChangeOwnerOverlay verifyWarningMessage(String message);

    IChangeOwnerOverlay verifyWarningMessageCp(String message);

    IChangeOwnerOverlay verifyChangeOwnerPopupDisplayed();

    IChangeOwnerOverlay verifyChangeOwnerPopupTitle(String expectedTitle);

    IChangeOwnerOverlay clickSave();

    IInboxItemRecordPage close();

    IChangeOwnerOverlay verifySendNotificationChecked(boolean isChecked);

    IChangeOwnerOverlay verifyCloseBtnDisplayed(boolean isDisplayed);

    IChangeOwnerOverlay verifyCancelBtnDisplayed(boolean isDisplayed);

    IChangeOwnerOverlay verifyChangeOwnerBtnDisplayed(boolean isDisplayed);

    IChangeOwnerOverlay verifySearchPeopleFieldDisplayed(boolean isDisplayed);

    IChangeOwnerOverlay verifySendNotificationCheckboxDisplayed(boolean isDisplayed);
    IChangeOwnerOverlay verifyNumberOfSelectedRecords(int count);
    void clickCloseButton();
    void clickCancelButton();
    IChangeOwnerOverlay verifyDVRErrorMessage(String message);
    IChangeOwnerOverlay clickSubmit();
}
