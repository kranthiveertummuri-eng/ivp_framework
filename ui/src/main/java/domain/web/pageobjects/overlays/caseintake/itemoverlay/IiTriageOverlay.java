package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import domain.web.page_objects_unified.pages.IDocumentViewerPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface IiTriageOverlay {
    IInboxItemRecordPage save();
    IInboxItemRecordPage cancel();
    IiTriageOverlay verifyCancelBtnVisible();
    IiTriageOverlay selectReason(String text);
    IiTriageOverlay verifyPopupOpen();
    IiTriageOverlay acceptJustificationComment(String comment);
    IiTriageOverlay rejectJustificationComment(String comment);
    IiTriageOverlay verifyWarningMessage();
    IiTriageOverlay clickYesButton();
    IiTriageOverlay verifyActionIsRestricted(boolean isAllowed);
    IDocumentViewerPage closeDialog();
}
