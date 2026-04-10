package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.redactformpage.recognizeformpage.IRedactFormPage;

public interface IRedactOverlay {
    IRedactOverlay verifyWarningMessage();

    IRedactOverlay verifySaveBtnVisible();

    IRedactOverlay verifyCancelBtnVisible();

    IInboxItemRecordPage save();

    IRedactFormPage yes();

    IRedactOverlay verifyRedactionCanvas();
}
