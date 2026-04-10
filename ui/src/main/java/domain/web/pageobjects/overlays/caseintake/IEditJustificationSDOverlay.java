package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface IEditJustificationSDOverlay {
    IInboxItemRecordPage save();

    IInboxItemRecordPage cancel();

    IEditJustificationSDOverlay verifyPopupOpen();

    IEditJustificationSDOverlay verifyInvalidReasonVisible();

    IEditJustificationSDOverlay typeInvalidReason(String text);

    IEditJustificationSDOverlay verifyCancelBtnVisible();

    IEditJustificationSDOverlay verifySaveBtnNotVisible();

    IEditJustificationSDOverlay verifyDropdownValue(String value);

    IEditJustificationSDOverlay verifyOtherJustificationValue(String value, String intakeId, String fileName);

    IEditJustificationSDOverlay verifyInputFldDisabled();

}
