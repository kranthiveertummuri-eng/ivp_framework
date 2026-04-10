package domain.web.pageobjects.overlays.caseintake.itemoverlay;

public interface IMarkAsValidWarningOverlay {

    IMarkAsValidWarningOverlay okButton();
    IMarkAsValidWarningOverlay clickNoButton();
    IMarkAsValidWarningOverlay clickYesButton();

    IMarkAsValidWarningOverlay verifyPopupOpen(boolean isDisplayed);

    IMarkAsValidWarningOverlay verifyWarningMessage(String text);

    IMarkAsValidWarningOverlay crossButton();

}
