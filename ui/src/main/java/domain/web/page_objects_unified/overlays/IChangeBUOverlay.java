package domain.web.page_objects_unified.overlays;

import domain.web.page_objects_unified.pages.ICaseDetails;

import java.util.List;

public interface IChangeBUOverlay {

    IChangeBUOverlay clickOnChangeBusinessUnitButton();

    IChangeBUOverlay verifyApplyButtonEnabled(boolean isEnabled);

    IChangeBUOverlay selectTargetBU(String targetBU);

    IChangeBUOverlay verifyJustificationErrorMessage(String message);

    IChangeBUOverlay verifyDialogWarningMessage(String message);

    IChangeBUOverlay setJustificationMessage(String message);

    IChangeBUOverlay verifyApplyButtonAlertMsg(String message);

    IChangeBUOverlay clickApply();

    void clickContinue();

    IChangeBUOverlay verifyCurrentBU(String expectedBU);

    IChangeBUOverlay verifyIfCurrentBUFieldIsEnabled(boolean shouldBeEnabled);

    IChangeBUOverlay verifyThatSelectTargetBusinessUnitFromTheListIsPresent();

    IChangeBUOverlay verifyThatEnterJustificationTextAreaIsEnabled();

    IChangeBUOverlay verifyThatButtonsArePresent(List<String> buttonNames);

    IChangeBUOverlay verifyIfSelectOptionModalIsOpened(boolean shouldBePresent);

    IChangeBUOverlay clickOnAssignBackToTheCurrentBU();

    IChangeBUOverlay clickOnAssignBackToQueue();

    IChangeBUOverlay verifyIfAssignBackToTheCurrentBUIsEnabled(boolean shouldBeEnabled);

    IChangeBUOverlay clickAutoCalculateTargetBU();

    IChangeBUOverlay verifyAutoCalculateButtonAlertMsg(String message);

    IChangeBUOverlay clickCancel();

    IChangeBUOverlay verifyJustificationMessage(String message);
}
