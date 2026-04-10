package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface IIntakeCommentsOverlay {
    IIntakeCommentsOverlay fillComment(String comment);

    IIntakeCommentsOverlay verifyCancelBtnDisplayed();

    IIntakeCommentsOverlay verifySaveBtnDisplayed(boolean condition);

    IIntakeCommentsOverlay verifyErrorMessageDisplayed();

    IInboxItemRecordPage cancel();

    IInboxItemRecordPage save();

    IIntakeCommentsOverlay verifyPopupOpen();

    IIntakeCommentsOverlay verifyDisabledFld(String value);

}
