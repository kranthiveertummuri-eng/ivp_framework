package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface IMarkAsInvalidSDOverlay {
    IInboxItemRecordPage save();

    IInboxItemRecordPage cancel();

    IMarkAsInvalidSDOverlay verifySaveBtnVisible();

    IMarkAsInvalidSDOverlay verifyCancelBtnVisible();

    IMarkAsInvalidSDOverlay selectInvalidReason(String text);

    IMarkAsInvalidSDOverlay verifyWarningOtherMessage();

    IMarkAsInvalidSDOverlay verifyPopupOpen();

    IMarkAsInvalidSDOverlay populateComment(String comment);

    IMarkAsInvalidSDOverlay verifyDropdown();

    IMarkAsInvalidSDOverlay verifyWarningDropdownMessage();

    IMarkAsInvalidSDOverlay verifyWarningValidMessage();

    IMarkAsInvalidSDOverlay verifyInboxErrorMessage();
}
