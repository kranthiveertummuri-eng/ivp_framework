package domain.web.page_objects_unified.overlays;

public interface IChangeBUOverlayCP {

    IChangeBUOverlayCP clickOnChangeBusinessUnitButton();

    IChangeBUOverlayCP verifyApplyButtonEnabled(boolean isEnabled);

    IChangeBUOverlayCP selectTargetBU(String targetBU);

    IChangeBUOverlayCP verifyJustificationErrorMessage(String message);
    IChangeBUOverlayCP setJustificationMessage(String message);

    IChangeBUOverlayCP verifyApplyButtonAlertMsg(String message);

    IChangeBUOverlayCP clickApply();
    void clickContinue();

}
