package domain.web.pageobjects.components.salesforce;

import domain.web.page_objects_unified.overlays.ICPDBrowserOverlay;
import domain.web.page_objects_unified.overlays.IJustificationWarningOverlay;
import domain.web.page_objects_unified.overlays.IQueryLetterOverlay;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.IProductFullViewEdit;
import domain.web.pageobjects.components.caseprocessing.ICaseProcessingComponents;
import domain.web.pageobjects.overlays.caseintake.IMarkAsInvalidOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ITaskOverlay;
import domain.web.pageobjects.overlays.caseprocessing.IRouteCaseBackwardsOverlay;
import domain.web.pageobjects.overlays.salesforce.AppLauncherOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.localcaseitems.ILocalCaseItemsPage;

public interface IGlobalHeader {
    AppLauncherOverlay openAppLauncher();

    boolean isCIOpen();

    boolean isTabOpen(String inboxName);

    void clickTab(String inboxName);

    IGlobalHeader verifyAppName(String name);

    IGlobalHeader verifyTabClosed(String name);

    IGlobalHeader closeAllTabs(String name);

    IGlobalHeader closeAllTabs();

    void refreshActiveTab();

    boolean isCPOpen();

    boolean isCSOpen();

    IInboxItemRecordPage navigateToInboxById(String inboxId);

    ICaseDetails navigateToIntakeById(String intakeId);

    ICaseDetails navigateToCaseById(String caseId);

    ILocalCaseItemsPage navigateToLocalCaseItemsPage();

    AppLauncherOverlay openAppLauncherOnly();

    IGlobalHeader closePopUpIfPresent();

    IGlobalHeader openApp(String appName);

    ICaseDetails navigateToCaseByIdAndAssignToSelf(String caseId);

    IGlobalHeader closeActiveSubtabForCI();

    IGlobalHeader openMultifunctionalMenuAndClickMenuItem(String menuItem);

    IGlobalHeader waitUntilCreateNewCaseMultifunctionalMenuItemExists();

    IGlobalHeader openMultifunctionalMenuAndVerifyMenuItems(String menuItem, boolean isDisplayed);

    ITaskOverlay openTaskOverlay();

    IQueryLetterOverlay openMultifunctionalMenuAndClickSendQueryLetter();

    IJustificationWarningOverlay openMultifunctionalMenuAndClickOnHold();

    IMarkAsInvalidOverlay openMultifunctionalMenuAndClickMarkAsInvalid();

    IRouteCaseBackwardsOverlay openMultifunctionalMenuAndClickRouteCaseBackwards();

    IGlobalHeader openMultifunctionalMenuAndVerifyIfMenuItemExists(String menuItem, boolean shouldExist);

    IGlobalHeader switchToNewTab();

    ICaseProcessingComponents closeAllActiveSubtabsExceptFirst();

    IGlobalHeader verifyIfToastPopupIsPresent(String message, boolean shouldBePresent);

    IGlobalHeader verifyNoticePopupMessage(String value);

    boolean verifyIfNoticeIsDisplayed(boolean shouldBeDisplayed);

    IProductFullViewEdit clickCloseOnNoticePopUp();

    IGlobalHeader verifyConfirmationPopupMessage(String value);

    IProductFullViewEdit clickYesOnConfirmationPopUp();

    IProductFullViewEdit clickNoOnConfirmationPopUp();
    IProductFullViewEdit clickOkOnConfirmationPopUpIfPresent();

    ICPDBrowserOverlay clickCloseNoticePopUp();
}
