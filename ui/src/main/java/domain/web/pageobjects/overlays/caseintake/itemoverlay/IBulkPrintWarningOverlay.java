package domain.web.pageobjects.overlays.caseintake.itemoverlay;

public interface IBulkPrintWarningOverlay {

    IBulkPrintWarningOverlay okButton();

    IBulkPrintWarningOverlay verifyPopupOpen(boolean isDisplayed);

    IBulkPrintWarningOverlay verifySubHeaderDisplayed(String text);

    IBulkPrintWarningOverlay cancel();

    IBulkPrintWarningOverlay crossButton();

    IBulkPrintWarningOverlay verifySubHeaderSelectRecordDisplayed();

}
