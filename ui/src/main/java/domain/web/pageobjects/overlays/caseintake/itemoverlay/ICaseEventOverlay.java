package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface ICaseEventOverlay {
    ICaseEventOverlay verifyInputFieldsDisabled();

    ICaseEventOverlay verifyTextareaFieldsDisabled();

    ICaseEventOverlay verifyComboboxFieldsDisabled();

    ICaseEventOverlay verifyCheckboxFieldsDisabled();

    ICaseEventOverlay verifyInputFieldsEnabled();

    ICaseEventOverlay verifyComboboxFieldsEnabled();

    ICaseEventOverlay verifyTextareaFieldsEnabled();

    ICaseEventOverlay verifyCheckboxFieldsEnabled();

    ICaseEventOverlay verifyAllFieldsDisabled();

    ICaseEventOverlay verifyAllFieldsEnabled();

    ICaseEventOverlay fillStartDate(String startDate);

    ICaseEventOverlay fillEndDate(String endDate);

    ICaseEventOverlay fillEventAsReported(String eventAsReported);

    IIntakeItemRecordPage cancel();

    IIntakeItemRecordPage save();

    void initiateUserAutoCoding();

    ICaseEventOverlay verifyEventAsReportedEndDate(String expectedValue);

    ICaseEventOverlay verifyMedDraSOC(String expectedValue);

    ICaseEventOverlay verifyMedDraHLGT(String expectedValue);

    ICaseEventOverlay verifyMedDraHLT(String expectedValue);

    ICaseEventOverlay verifyMedDraPT(String expectedValue);

    ICaseEventOverlay verifyMedDraLLT(String expectedValue);

    ICaseEventOverlay verifyEventWarningDisplayed(String warningText, boolean isDisplayed);

    ICaseEventOverlay verifyCheckboxSelected(CaseEventOverlay.CaseEventOverlayFields checkbox, boolean isSelected);

    ICaseEventOverlay isCheckboxExist(CaseEventOverlay.CaseEventOverlayFields checkbox, boolean isExist);

    ICaseEventOverlay isCheckboxEnabled(CaseEventOverlay.CaseEventOverlayFields checkbox, boolean isEnabled);

    ICaseEventOverlay clickCheckbox(CaseEventOverlay.CaseEventOverlayFields checkbox);

    ICaseEventOverlay fillOutcome(String outcomeValue);

    ICaseEventOverlay verifyPopupOpen();

    IMedDRABrowserOverlay openMedDRABrowser();

    ICaseEventOverlay verifyEventMedDRALLT(String encodedValue);

    ICaseEventOverlay verifyWarningMessage(String field, String errorMessage, boolean isDisplayed);

    CaseEventOverlay waitUntilModalWindowDisappeared();

    ICaseEventOverlay selectDiagnosis(String value);

    ICaseEventOverlay isWarningMessageDisplayed(boolean isDisplayed);

    ICaseEventOverlay verifyStartDate(String startDate);

    ICaseEventOverlay setAesiEvent(Boolean value);
    ICaseEventOverlay setAesiEventOverrideJustification(String value);
    ICaseEventOverlay setDMEOverrideJustification(String value);
    ICaseEventOverlay setDME(Boolean value);
    ICaseEventOverlay setIarAndIrr(Boolean value);
}
