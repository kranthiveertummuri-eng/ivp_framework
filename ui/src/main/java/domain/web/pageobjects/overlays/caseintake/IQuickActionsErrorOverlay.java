package domain.web.pageobjects.overlays.caseintake;

public interface IQuickActionsErrorOverlay {
    void verifyDialogIsNotShown();

    IQuickActionsErrorOverlay verifyDialogIsShown();

    IQuickActionsErrorOverlay verifyRecordErrorMessage(String record, String errorMessage);

    IQuickActionsErrorOverlay clickOnClose();

    IQuickActionsErrorOverlay clickOnSelectAll();
    IQuickActionsErrorOverlay verifyDismissDisabled();
    IQuickActionsErrorOverlay clickOnDismissAndCloseButton();
    IQuickActionsErrorOverlay verifyTableSize(int size);
}