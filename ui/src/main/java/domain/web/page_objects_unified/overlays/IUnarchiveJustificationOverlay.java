package domain.web.page_objects_unified.overlays;

import data.picklists.ArchiveJustificationSnowflake;
import data.picklists.UnarchiveJustificationSnowflake;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import java.util.List;

public interface IUnarchiveJustificationOverlay {

    IUnarchiveJustificationOverlay selectJustification(UnarchiveJustificationSnowflake justification);

    IUnarchiveJustificationOverlay verifyYesBtnDisplayed();

    IUnarchiveJustificationOverlay verifyNoBtnDisplayed();

    IUnarchiveJustificationOverlay verifySaveBtnDisplayed();

    IUnarchiveJustificationOverlay verifyCancelBtnDisplayed();

    IUnarchiveJustificationOverlay verifyConfirmationMessageDisplayed();

    IUnarchiveJustificationOverlay verifyUnarchiveJustificationFieldDisplayed();

    IUnarchiveJustificationOverlay verifyArchivingReason(ArchiveJustificationSnowflake justification);

    IUnarchiveJustificationOverlay yes();

    IIntakeItemRecordPage save();

    IUnarchiveJustificationOverlay verifyUnarchiveJustificationMissedErrorDisplayed();

    IUnarchiveJustificationOverlay verifyArchiveJustificationOtherMissedErrorDisplayed();

    IUnarchiveJustificationOverlay verifyUnarchiveReasons(List<UnarchiveJustificationSnowflake> invalidReasonList);

    IIntakeItemRecordPage clickNoButton();
}
