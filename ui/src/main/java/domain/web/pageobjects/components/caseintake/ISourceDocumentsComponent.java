package domain.web.pageobjects.components.caseintake;

import domain.web.page_objects_unified.overlays.ISelectSourceDocumentOverlay;
import domain.web.page_objects_unified.pages.IDocumentViewerPage;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.*;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.ITranslationOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.redactformpage.recognizeformpage.IRedactFormPage;
import org.openqa.selenium.Point;

import java.util.List;

public interface ISourceDocumentsComponent<T> {
    IAffiliateCompleteOverlay openAffiliateComplete();

    IAddToAllGroupsOverlay openAddToAllGroups();

    ISelectSourceDocumentOverlay sendDocumentsOnProcessing();

    IInboxItemRecordPage verifyDocumentProcessingButtonDisabled();

    ISourceDocumentsComponent<T> verifyUploadButtonEnabled(boolean isEnabled);

    ISourceDocumentsComponent<T> verifySendForProcessingEnabled(boolean isEnabled);

    ISourceDocumentsComponent<T> verifyIsUploadButtonExist(boolean state);

    ISourceDocumentsComponent<T> verifyDocumentProcessingButtonExist(boolean state);

    ISourceDocumentsComponent<T> verifyAffiliateCompleteButtonExist(boolean state);

    ISourceDocumentsComponent<T> verifyRedactButtonExist(boolean state);

    ISourceDocumentsComponent<T> verifyRedactButtonEnabled(boolean isEnabled);

    ISourceDocumentsComponent<T> verifyDocumentProcessingButtonEnabled(boolean isEnabled);

    @Deprecated(forRemoval = true)
    IInboxItemsPage clickOnCheckForProcessingCheckbox(Row row);


    IInboxItemsPage clickOnCheckForProcessingCheckbox(String documentName);

    ISourceDocumentsComponent clickOnProtectedToggle(Row row);

    ISourceDocumentsComponent clickOnProtectedToggle(String documentName);
    ISourceDocumentsComponent clickOnDVRReport();

    IInboxItemsPage addToAllGroups(Row row);

    @Deprecated(forRemoval = true)
    IInboxItemsPage verifySendForProcessingEnabled(Row row, boolean isEnabled);

    IInboxItemsPage verifySendForProcessingEnabled(String documentName, boolean isEnabled);

    IInboxItemsPage verifyIsColumnExist(String column, boolean state);

    ISourceDocumentsComponent verifyProtectedToggleSwitchedOn(Row row, boolean isSwitchedOn);

    IInboxItemsPage verifyAddToAllGroupsToggleSwitchedOn(Row row, boolean isSwitchedOn);

    IInboxItemsPage verifyProtectedToggleEnabled(Row row, boolean isEnabled);

    IInboxItemsPage verifyIsProtectedToggleReadOnly(Row row, boolean state);

    IInboxItemRecordPage verifySDDetails(Row row);

    IInboxItemRecordPage verifyMarkAsInvalidButtonEnabled(Row row, boolean isEnabled);

    IInboxItemRecordPage verifySDTableColumns(List<String> columns);

    IInboxItemRecordPage verifySDTableColumnsMissing(List<String> columns);

    IInboxItemRecordPage verifyDocMissingInSDGrid(Row row);

    IInboxItemRecordPage expandActions(Row row);

    IMarkAsInvalidSDOverlay markAsInvalid(Row row);

    IMarkAsInvalidSDOverlay getMarkAsInvalidOverlay();

    ISourceDocumentsComponent<T> verifyAffiliateCompleteButtonEnabled(boolean isEnabled);

    ISourceDocumentsComponent<T> verifySelectForPreviewingCheckboxEnabled(Row row, boolean isEnabled);

    ISourceDocumentsComponent<T> verifyIsRedactedCheckboxEnabled(Row row, boolean isEnabled);

    @Deprecated(forRemoval = true)
    ISourceDocumentsComponent<T> verifyIsTranslationRequiredCheckboxEnabled(Row row, boolean isEnabled);

    ISourceDocumentsComponent<T> verifyIsTranslationRequiredCheckboxEnabled(String documentName, boolean isEnabled);

    IInboxItemRecordPage verifyReprocessButtonEnabled(Row row, boolean isEnabled);

    ISourceDocumentsComponent<T> verifyAddToAllGroupsToggleEnabled(Row row, boolean isEnabled);

    IRedactOverlay checkIsRedactedCheckbox(Row row);

    ISourceDocumentsComponent<T> verifyIsRedactedChecked(Row row, boolean isChecked);

    IUploadOverlay clickUploadFile();

    IIntakeItemRecordPage intakeItemRecordPage();

    ISourceDocumentsComponent<T> selectSDForPreviewing(Row row);

    ISourceDocumentsComponent<T> verifySendForProcessingChecked(Row row, boolean isChecked);

    boolean isSDProtected(Row row);

    ISourceDocumentsComponent<T> verifyRedactBtnTooltipDisplayed(boolean isDisplayed);

    ISourceDocumentsComponent<T> verifyRedactBtnTooltipText();

    ISourceDocumentsComponent verifyDocumentValidityStatus(Row row, boolean isValid);

    IInboxItemRecordPage verifyMarkAsValidButtonEnabled(Row row, boolean isEnabled);

    IMarkAsInvalidSDOverlay markAsValid(Row row);

    ISourceDocumentsComponent isPencilButtonDisplayed(Row row, boolean isDisplayed);

    IEditJustificationSDOverlay clickEditJustificationButton(Row row);

    @Deprecated(forRemoval = true)
    IInboxItemsPage clickOnTranslateCheckbox(Row row);

    IInboxItemsPage clickOnTranslateCheckbox(String documentName);

    ITranslationOverlay sendDocumentsOnTranslation();

    String getCreatedDate(Row row);

    ISourceDocumentsComponent<T> verifyTranslateChecked(Row row, boolean isChecked);

    ISourceDocumentsComponent<T> openE2BViewer(Row row);

    ISourceDocumentsComponent<T> isE2BViewerIconDisplayed(Row row, boolean isDisplayed);

    ISourceDocumentsComponent<T> verifySelectForPreviewingCheckboxChecked(Row row, boolean isEnabled);

    IRedactFormPage openRedactForm();

    ISourceDocumentsComponent<T> clickOnProtectedAllToggle();

    ISourceDocumentsComponent<T> isOnProtectedAllToggleChecked(boolean isChecked);

    ISourceDocumentsComponent<T> isOnProtectedAllToggleDisabled(boolean isDisabled);

    IInboxItemsPage verifyProtectedAllToggleSwitched(boolean isSwitchedOn);

    IInboxItemsPage verifyProtectedAllToggleDisabled(boolean isEnabled);

    void waitUntilSourceDocumentsTableLoaded();
    IInboxItemRecordPage verifyRedactedSDDetails(Row row);

    void verifyComponentHasBrowserWindowWidth();

    Point getComponentPosition();
    IInboxItemsPage triageAccept(Row row);
    IInboxItemsPage triageReject(Row row);

    IInboxItemRecordPage verifyTriageAcceptButtonEnabled(Row row, boolean isEnabled);

    IInboxItemRecordPage verifyTriageRejectButtonEnabled(Row row, boolean isEnabled);

    void verifyTriageAcceptButtonNotPresent(Row row);

    void verifyTriageRejectButtonNotPresent(Row row);

    IInboxItemsPage switchOffProtectedToggleAllDoc();

    IInboxItemsPage clickSendForProcessingCheckbox(String documentName);

    IInboxItemRecordPage verifyDocumentStatus(String fileName, String status);

    IDocumentViewerPage openDocument(String fileName);
    IDocumentViewerPage openDocumentForTriage(String fileName);
    IDocumentViewerPage openDocumentWithStatus(String fileName, String status);

    IInboxItemsPage VerifyIsDocumentPresent(String fileName, boolean isDisplayed);
}
