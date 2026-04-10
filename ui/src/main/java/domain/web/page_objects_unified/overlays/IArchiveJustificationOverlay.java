package domain.web.page_objects_unified.overlays;

import data.picklists.ArchiveJustificationSnowflake;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import java.util.List;

public interface IArchiveJustificationOverlay {
    IArchiveJustificationOverlay selectArchiveJustification(ArchiveJustificationSnowflake reasonToSelect);

    IArchiveJustificationOverlay verifyArchiveJustificationFieldDisplayed();

    IArchiveJustificationOverlay verifyCancelBtnDisplayed();

    IArchiveJustificationOverlay verifySaveBtnDisplayed();

    IArchiveJustificationOverlay verifyArchiveJustificationMissedErrorDisplayed();

    IArchiveJustificationOverlay verifyArchiveJustificationOtherMissedErrorDisplayed();

    IIntakeItemRecordPage clickSaveButton();

    IIntakeItemRecordPage clickCancelButton();

    IArchiveJustificationOverlay verifyArchiveReasons(List<ArchiveJustificationSnowflake> invalidReasonList);
    IArchiveJustificationOverlay clickYesButton();

    IArchiveJustificationOverlay verifyPopupOpen();

}
