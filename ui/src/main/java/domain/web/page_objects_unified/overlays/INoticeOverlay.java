package domain.web.page_objects_unified.overlays;

import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IIntakeManualCreationPage;

public interface INoticeOverlay {
    INoticeOverlay verifyBlankLocalANDCentralErrors();

    INoticeOverlay verifyBlankLocalErrors();

    INoticeOverlay verifyCRDEarlierError();

    INoticeOverlay verifyCRDFutureError();

    IIntakeManualCreationPage close();

    INoticeOverlay verifyBlankCentralErrors();

    INoticeOverlay verifyLRDFutureError();

    INoticeOverlay verifyStudyRecordError();

    INoticeOverlay verifyProductRecordError();

    INoticeOverlay verifyReporterDeleteError();

    INoticeOverlay verifyNoResultsFoundError();

    ICaseDetails ok();

    INoticeOverlay verifyNoRecordsFoundError();

    INoticeOverlay verifySeriosnessCriteriaWarning();

    INoticeOverlay verifyNoticePopupDisplayed();

    INoticeOverlay verifyNoticePopupMessage(String message);
}
