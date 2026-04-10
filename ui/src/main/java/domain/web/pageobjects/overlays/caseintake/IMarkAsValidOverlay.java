package domain.web.pageobjects.overlays.caseintake;

import data.picklists.InboxValidReason;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.util.List;

public interface IMarkAsValidOverlay {

    IMarkAsValidOverlay selectReason(InboxValidReason reason);

    IInboxItemRecordPage cancel();

    void save();

    IMarkAsValidOverlay fillValidReasonCommentAndVerify(String comment);

    IMarkAsValidOverlay verifyValidReasons(List<InboxValidReason> validReasonList);
    IMarkAsValidOverlay verifyEmptyCommentErrorMessage();
}
