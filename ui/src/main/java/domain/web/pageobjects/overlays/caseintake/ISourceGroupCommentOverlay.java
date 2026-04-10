package domain.web.pageobjects.overlays.caseintake;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

public interface ISourceGroupCommentOverlay {
    ISourceGroupCommentOverlay verifySourceGroupCommentOverlayDisplayed(boolean isDisplayed);

    ISourceGroupCommentOverlay verifyCommentFieldDisplayed(boolean isDisplayed);

    ISourceGroupCommentOverlay verifySaveBtnDisplayed(boolean isDisplayed);

    ISourceGroupCommentOverlay verifyCancelBtnDisplayed(boolean isDisplayed);

    ISourceGroupCommentOverlay typeComment(String comment);

    IInboxItemRecordPage save();

    ISourceGroupCommentOverlay verifyComment(String expectedComment);

    IInboxItemRecordPage cancel();

    ISourceGroupCommentOverlay verifyCloseBtnDisplayed(boolean isDisplayed);

    IInboxItemRecordPage close();

    ISourceGroupCommentOverlay verifyCommentInReadOnlyMode(String expectedComment);
}
