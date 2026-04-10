package domain.web.page_objects_unified.overlays;

import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;

public interface ICreateNewCaseOverlay {
    ICreateNewCaseOverlay isNoBtnDisplayed();

    ICreateNewCaseOverlay verifyYesBtnDisplayed();

    IIntakeItemRecordPage clickNo();

    void clickYes();

    ICreateNewCaseOverlay isPopupOpen();

    ICreateNewCaseOverlay verifyProceedBtnDisplayed();

    ICreateNewCaseOverlay verifyGoBackBtnDisplayed();

    IIntakeItemRecordPage proceedAnyway();

    IIntakeItemRecordPage goBack();

    ICreateNewCaseOverlay verifyMessageDisplayed(String message);

    ICreateNewCaseOverlay verifyErrorDisplayed(String errorMessage);

    boolean isProceedAnyWayBtnDisplayed();
}
