package domain.web.pageobjects.overlays.caseintake;

import data.enums.caseintake.InvalidJustificationReasonRemoved;
import data.picklists.InboxInvalidReason;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.util.List;

public interface IMarkAsInvalidOverlay {
    IMarkAsInvalidOverlay selectReason(InboxInvalidReason reason);

    IMarkAsInvalidOverlay selectReason(String reason);

    IMarkAsInvalidOverlay verifyInvalidReasonDisplayed();

    IMarkAsInvalidOverlay verifyCancelBtnDisplayed();

    IMarkAsInvalidOverlay verifySaveBtnDisplayed();

    IMarkAsInvalidOverlay verifyEmptyReasonErrorMessage();

    IInboxItemRecordPage cancel();

    void save();

    IMarkAsInvalidOverlay verifyPopupOpen();

    IMarkAsInvalidOverlay verifyInvalidReasons(List<InboxInvalidReason> invalidReasonList);

    IMarkAsInvalidOverlay verifyEmptyCommentErrorMessage();

    IMarkAsInvalidOverlay fillInInvalidReasonComment(String comment);

    IMarkAsInvalidOverlay fillInvalidInboxComment(String comment);

    IMarkAsInvalidOverlay verifyInvalidJustificationText(String inboxInvalidReason);

    IMarkAsInvalidOverlay clickOnOKButton();

    IMarkAsInvalidOverlay verifyInvalidReasonsNotExist(List<InvalidJustificationReasonRemoved> invalidReasonListRemoved);
}
