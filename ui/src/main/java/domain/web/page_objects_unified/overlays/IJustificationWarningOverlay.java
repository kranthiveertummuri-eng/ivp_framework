package domain.web.page_objects_unified.overlays;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface IJustificationWarningOverlay {

    IJustificationWarningOverlay verifyThatJustificationWarningOverlayIsDisplayed();

    IJustificationWarningOverlay verifyYesButtonDisplayed();

    IJustificationWarningOverlay verifyNoButtonDisplayed();

    IJustificationWarningOverlay verifyWarningMessage(final String value);

    IJustificationWarningOverlay verifyJustificationValue(final String value);

    void clickYesButton();

    IIntakeItemRecordPage clickNoButton();
    IIntakeItemRecordPage closeDialog();
}
