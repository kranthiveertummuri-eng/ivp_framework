package domain.web.pageobjects.overlays.caseintake;

import data.picklists.InboxInvalidReason;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.util.List;

public interface IMarkAsInvalidInboxOverlay {
    IMarkAsInvalidInboxOverlay verifyPopupOpen();

    IMarkAsInvalidInboxOverlay verifyInvalidReasonDisplayed();

    IMarkAsInvalidInboxOverlay verifyCancelBtnDisplayed();

    IMarkAsInvalidInboxOverlay verifySaveBtnDisplayed();
    IInboxItemRecordPage clickSave();
    IInboxItemRecordPage clickCancel();
    IMarkAsInvalidInboxOverlay verifyInvalidJustificationError(String error);
    IMarkAsInvalidInboxOverlay selectReason(InboxInvalidReason reason);
    IMarkAsInvalidInboxOverlay verifyInvalidReasons(List<InboxInvalidReason> reasons);

}
