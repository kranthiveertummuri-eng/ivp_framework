package domain.web.pageobjects.components.caseintake;

import data.dto.RecordPageHeaderDto;
import data.enums.caseintake.ItemStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.page_objects_unified.overlays.*;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IHoldJustificationIntakeOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IIntakeCommentsOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IPrintOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ITaskOverlay;
import domain.web.pageobjects.overlays.caseprocessing.IArchiveCPUIOverlay;
import domain.web.pageobjects.overlays.caseprocessing.ICasePrintOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

import java.time.Duration;
import java.time.format.DateTimeFormatter;

public interface IRecordPageHeader<T> {
    IChangeOwnerOverlay changeOwner();

    IRecordPageHeader<T> verifyDocumentProcessingStatus(DocumentExtractionStatusCIIB status);

    IRecordPageHeader<T> verifyOwnerChanged(String owner);

    IInboxItemRecordPage inboxItemRecordPage();

    IJustificationWarningOverlay markRecordAsInvalid();

    IJustificationWarningOverlay markRecordAsValid();

    IIntakeCommentsOverlay addComment();

    ICreateNewCaseOverlay createNewCase();

    IJustificationWarningOverlay archive();

    IJustificationWarningOverlay onHold();

    IHoldJustificationIntakeOverlay releaseHold();

    IRecordPageHeader<T> verifyReleaseHoldBtnDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyOnHoldBtnDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyCommentButtonDisplayed(boolean isDisplayed);

    void verifyIsActionButtonExist(boolean state);

    IRecordPageHeader<T> verifyIsMarkAsInvalidButtonDisplayed(boolean state);

    IRecordPageHeader<T> verifyIsAssignToSelfButtonDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyIsQueryLettersButtonDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyInboxSummaryDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyIsChangeOwnerDisplayed(boolean isDisplayed);

    IMarkAsInvalidOverlay waitForStatusChanged(String status);

    IRecordPageHeader<T> verifyInboxName(String name);

    IRecordPageHeader<T> verifyInboxStatus(ItemStatus status);

    IRecordPageHeader<T> verifyIntakeStatus(ItemStatus status);
    IRecordPageHeader<T> verifyIntakeStatusNotChange(ItemStatus status);

    IRecordPageHeader<T> verifyCaseNumberFilled();

    IRecordPageHeader<T> verifyACKStatus(String status);

    IRecordPageHeader<T> verifyIntakeACKStatus(String status);

    IRecordPageHeader<T> verifyOwner(String name);

    String getOwner();

    IRecordPageHeader<T> verifyActionButtonExist(boolean isExist);

    DocumentExtractionStatusCIIB getDocumentProcessingStatus();

    String getDocumentProcessingStatusAsString();

    ItemStatus getIntakeStatus();

    ItemStatus getInboxStatus();

    IRecordPageHeader<T> verifyArchivedFormulaFieldDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyArchivedDateDisplayed(boolean isDisplayed);

    IIntakeItemRecordPage intakeItemRecordPage();

    IRecordPageHeader<T> verifyCreateNewCaseBtnDisplayed(boolean isDisplayed);

    IJustificationWarningOverlay unarchive();

    IRecordPageHeader<T> verifyArchiveBtnDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyUnarchiveBtnDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyEmailSubject(String subject);

    IRecordPageHeader<T> verifyNewTaskBtnDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyComment(String text);

    String getInboxName();

    IRecordPageHeader verifyArchiveMultifunctionalCPBtn();

    IArchiveCPUIOverlay clickCPArchiveMultifunctionalBtn();

    IRecordPageHeader verifyCPArchiveBtnVisible(boolean isVisible);

    IRecordPageHeader<T> verifyCaseCreationStatus();

    IPrintOverlay print();

    IRecordPageHeader<T> verifyPrintBtnDisplayed(boolean isDisplayed);

    ICasePrintOverlay clickCasePrintMultifunctionalBtn();

    ITaskOverlay task();

    IMarkAsInvalidOverlay waitForStatusChanged(String status, Duration time);

    IRecordPageHeader verifyIconStatus(String icon);

    IRecordPageHeader<T> clickACKStatus();

    void verifyACKStatusDisplayed(String status);

    RecordPageHeader<T> verifyMDNStatus(String mdnStatus);

    boolean verifyMDNStatusDisplayed(String mdnStatus);

    IRecordPageHeader verifyMDNDate(String date);

    IRecordPageHeader<T> verifyDateReceivedGMTLabelAndDateTimeFormat (DateTimeFormatter expectedDateTimeFormat);

    IRecordPageHeader<T> verifyMdnReceivedDateGMTLabelAndDateTimeFormat(DateTimeFormatter expectedDateTimeFormat);

    IRecordPageHeader<T> verifyACKImage(String ackStatus);

    IRecordPageHeader<T> expandActionButton();
    IRecordPageHeader<T> closeSection();
    IJustificationOverlay clickOnInboxStatus();
    IRecordPageHeader<T> verifyMarkAsValidBtnDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyDateReceivedFieldDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyDocumentProcessingFielsDisplayed(boolean isDisplayed);

    IRecordPageHeader<T> verifyInboxStatusFieldDisplayed(boolean isDisplayed);

    IRecordPageHeader verifyInboxRecordStatus(String status);

    IChangeBUOverlay changeBU();

    IRecordPageHeader verifyBusinessUnit(String expectedBusinessUnit);

    IRecordPageHeader verifyInbox(String expectedInbox);

    IRecordPageHeader verifyRecordPageHeaderFields(RecordPageHeaderDto recordPageHeaderDto);
    IRecordPageHeader clickCloseButton();

    IChangeBUOverlayCP changeBUCP();
}
