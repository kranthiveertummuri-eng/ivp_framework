package domain.web.pageobjects.overlays.caseintake.itemoverlay;

import data.picklists.HoldJustificationSnowflake;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.util.List;

public interface IHoldJustificationIntakeOverlay {
    IHoldJustificationIntakeOverlay selectReason(HoldJustificationSnowflake reason);

    IHoldJustificationIntakeOverlay verifyJustificationReasonDisplayed();

    IHoldJustificationIntakeOverlay verifyCancelBtnDisplayed();

    IHoldJustificationIntakeOverlay verifySaveBtnDisplayed();

    IHoldJustificationIntakeOverlay verifyErrorMessageDisplayed();

    IInboxItemRecordPage cancel();

    IInboxItemRecordPage save();

    IHoldJustificationIntakeOverlay verifyPopupOpen();

    IHoldJustificationIntakeOverlay verifyJustificationReasons(List<HoldJustificationSnowflake> invalidReasonList);

    IHoldJustificationIntakeOverlay verifyReleaseToasterMessage(String message);

    IHoldJustificationIntakeOverlay typeOtherJustification(String message);

    IHoldJustificationIntakeOverlay verifyOtherJustificationError();
}
