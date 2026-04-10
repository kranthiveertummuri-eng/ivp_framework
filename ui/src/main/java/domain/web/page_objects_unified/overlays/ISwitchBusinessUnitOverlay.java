package domain.web.page_objects_unified.overlays;

public interface ISwitchBusinessUnitOverlay {
    ISwitchBusinessUnitOverlay verifyWarningMessage(String value);

    ISwitchBusinessUnitOverlay verifyOKAndCancelButtonsPresent();

    IUtilityBarFooter clickCancel();

    void clickOk();
}
