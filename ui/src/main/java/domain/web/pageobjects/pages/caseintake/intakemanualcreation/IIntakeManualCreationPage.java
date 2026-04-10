package domain.web.pageobjects.pages.caseintake.intakemanualcreation;

import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IInitialFollowUpOverlay;
import domain.web.page_objects_unified.overlays.INoticeOverlay;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface IIntakeManualCreationPage {
    ICaseOverviewComponent<IntakeManualCreationPage> getCaseOverviewComponent();

    IInitialFollowUpOverlay getInitialFollowUp();

    IIntakeItemRecordPage save();

    IIntakeManualCreationPage cancel();

    IIntakeManualCreationPage verifyCancelDisplayed();

    IIntakeManualCreationPage verifyInitialFollowUpBorderRed();

    INoticeOverlay openNoticeOverlay();

    IIntakeManualCreationPage verifyFieldErrorMessage(String field, String errorMessage);

    IIntakeManualCreationPage verifyFutureDateFieldErrorMessage(String field, String errorMessage);
}
