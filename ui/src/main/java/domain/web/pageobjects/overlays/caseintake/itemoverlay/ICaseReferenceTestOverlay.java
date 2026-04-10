package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface ICaseReferenceTestOverlay {

    IIntakeItemRecordPage cancel();

    IIntakeItemRecordPage save();

    ICaseReferenceTestOverlay verifyPopUp(boolean isDisplayed);

    ICaseReferenceTestOverlay selectValueFromDropdown(String option);

    ICaseReferenceTestOverlay fillReferenceId(String value);

    ICaseReferenceTestOverlay fillNote(String value);

    ICaseReferenceTestOverlay fillType(String value);

    ICaseReferenceTestOverlay verifyReference(String value);
    ICaseReferenceTestOverlay verifyReferenceIDToolTip();
    ICaseReferenceTestOverlay verifyNotesToolTip();
}
