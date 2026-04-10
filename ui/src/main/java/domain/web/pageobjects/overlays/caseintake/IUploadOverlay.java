package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.io.File;

public interface IUploadOverlay {
    IUploadOverlay upload(File file);

    IInboxItemRecordPage clickUpload();

    IUploadOverlay verifyUploadButtonEnabled(boolean isEnabled);

    IUploadOverlay clickOnCancelButton();

    IUploadOverlay clickOnCancelThisUploadButton();

    IUploadOverlay clickOnCloseButton();

    IUploadOverlay verifyPopupOpen();

    IUploadOverlay verifyIsFileDisplayed(String filename, boolean isDisplayed);
}
