package domain.web.page_objects_unified.pages;

import domain.web.pageobjects.components.caseintake.IBoxPreviewerComponent;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IiTriageOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.redactformpage.recognizeformpage.IRedactFormPage;

import java.util.List;

public interface IDocumentViewerPage {

    IDocumentViewerPage verifyDocumentValidity(boolean isValid);

    IBoxPreviewerComponent getDocumentPreviewerComponent();

    IiTriageOverlay clickTriageAccept();

    IiTriageOverlay clickTriageReject();

    IRedactFormPage clickRedact();

    IDocumentViewerPage closeRedactOverlay();

    IBoxPreviewerComponent openDVRReport();

    IRedactFormPage verifyRedactButton(boolean isDisplayed);

    IDocumentViewerPage verifyMarkAsInvalidButton(boolean isDisplayed);

    IDocumentViewerPage clickMarkAsInvalid();

    IDocumentViewerPage verifyReprocessButton(boolean isDisplayed);
    IDocumentViewerPage verifyE2BFileType(String fileType);
    IDocumentViewerPage verifyContainsPIICheckbox(boolean isChecked);

    IDocumentViewerPage verifyAddToAllCheckbox(boolean isChecked);

    IDocumentViewerPage verifyIsRedactedCheckbox(boolean isChecked);

    IDocumentViewerPage verifyContainsPIICheckboxOnEdit(boolean isEnabled, boolean isChecked);

    IDocumentViewerPage verifyAddToAllCheckboxOnEdit(boolean isEnabled, boolean isChecked);

    IDocumentViewerPage verifyDownloadButton(boolean isDisplayed);

    IDocumentViewerPage verifyPrintButton(boolean isDisplayed);

    IDocumentViewerPage verifyEditButton(boolean isDisplayed);

    IDocumentViewerPage clickOnEditButton();

    IDocumentViewerPage clickOnSaveButton();

    IDocumentViewerPage clickOnAddToAllButton();

    IDocumentViewerPage clickOnContainsButton();

    IInboxItemRecordPage clickOnCloseButton();
    IDocumentViewerPage verifyPreviewAccessRestricted(boolean isDisplayed);
    IDocumentViewerPage verifyActionRestrictedMessage();

    IDocumentViewerPage verifyFields(List<String> fieldList);
}
