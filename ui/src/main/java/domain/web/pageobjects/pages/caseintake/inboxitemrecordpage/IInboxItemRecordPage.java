package domain.web.pageobjects.pages.caseintake.inboxitemrecordpage;

import data.enums.AppUser;
import domain.web.pageobjects.components.caseintake.*;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IIntakeCommentsOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ITranslationOverlay;

import java.time.Duration;
import java.util.List;

public interface IInboxItemRecordPage {

    IRecordPageHeader<InboxItemRecordPage> recordPageHeader();

    ISourceDocumentsComponent<InboxItemRecordPage> getSourceDocumentsComponent();

    IIntakeCommentsOverlay getCommentsOverlay();

    ISourceGroupsComponent<InboxItemRecordPage> getSourceGroupsComponent();

    IInboxItemRecordPage verifyPopupNotDisplayed();

    IUpdateNotificatorComponent getUpdateNotificator();

    IInboxItemRecordPage verifyRecognizeFormDisappear();
    IInboxItemRecordPage verifyClassifyFormDisappear();

    IInboxItemRecordPage verifyIsOpenInNewWindowButtonExist(Boolean state);

    void verifyToasterMessage(String message);

    IBoxPreviewerComponent getBoxPreviewerComponent();

    IInboxItemRecordPage verifyOnHoldToasterMessage(String message);

    void verifyToasterTitle(String title);

    void closeToaster();

    IInboxItemRecordPage verifyThatTextIsPresentInThePageHeader(String expectedText);

    boolean isSourceGroupComponentDisplayed();

    ITranslationOverlay getTranslationOverlay();

    IUpdateNotificatorComponent getUpdateNotificator(Duration minutes);

    IIntakeItemsComponent<InboxItemRecordPage> getIntakeItemsComponent();

    IInboxItemRecordPage waitUntilInboxItemNumberIsDisplayed();

    IInboxItemRecordPage refreshUntilDocumentProcessingStatusIsCompleted();

    List<String> waitUntilSourceGroupCreationAndAcceptAllGroups();

    List<String> waitUntilSourceGroupCreationAndAcceptAllGroups(AppUser intakeBuUser);

    List<String> processE2BInboxToGetIntake(String inboxId);

    List<String> processE2BInboxToGetIntake(String inboxId, AppUser intakeBuUser);

    IInboxItemRecordPage refreshUntilDocumentProcessingStatusIsCompletedOrInProgress();

    IInboxItemRecordPage refreshUntilDocumentProcessingStatusIsCompletedAndRecognizeFormIfAppears();

    List<String> processDocumentsAndAcceptAllGroups(String documentName, boolean isFilterIntakeWithCaseTypeNonEmpty);

    IInboxItemRecordPage waitUntilLoaded();
}
