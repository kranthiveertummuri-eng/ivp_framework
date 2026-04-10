package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface ICaseReferenceOverlay {
    ICaseReferenceOverlay verifyInputFieldsDisabled();

    ICaseReferenceOverlay verifyComboboxFieldsDisabled();

    ICaseReferenceOverlay verifyInputFieldsEnabled();

    ICaseReferenceOverlay verifyComboboxFieldsEnabled();

    IIntakeItemRecordPage cancel();
}
