package domain.web.pageobjects.overlays.caseintake;

public interface IUploadDuplicateFileOverlay {
    IUploadDuplicateFileOverlay verifyReplaceBtnDisplayed(boolean isDisplayed);

    IUploadDuplicateFileOverlay verifyCreateNewBtnDisplayed(boolean isDisplayed);

    IUploadDuplicateFileOverlay verifyWarningDisplayed(boolean isDisplayed);

    IUploadDuplicateFileOverlay verifyWarningMessage(String  message);

    void createNew();

    void replace();
}
