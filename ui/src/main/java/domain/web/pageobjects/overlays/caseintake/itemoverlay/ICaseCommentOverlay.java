package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface ICaseCommentOverlay {
    ICaseCommentOverlay verifyTextareaFieldsDisabled();

    ICaseCommentOverlay verifyTextareaFieldsEnabled();

    ICaseCommentOverlay fillCaseNarrativeField(String value);

    IIntakeItemRecordPage cancel();

    IIntakeItemRecordPage save();

    ICaseCommentOverlay verifyPopUp(boolean isDisplayed);
}
