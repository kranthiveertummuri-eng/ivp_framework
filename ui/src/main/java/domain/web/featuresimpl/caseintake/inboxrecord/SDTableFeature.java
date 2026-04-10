package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.pageobjects.components.caseintake.ISourceDocumentsComponent;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IRedactOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.InboxItemRecordPage;
import data.dto.SDDto;
import org.openqa.selenium.By;
import org.testng.Assert;
import utils.LocalizationUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Locale;

import static data.enums.caseintake.SDTableColumns.*;
import static utils.WaitUtils.waitForSpinnerToDisappear;

public class SDTableFeature {
    private final SDDto model;
    private final ISourceDocumentsComponent<InboxItemRecordPage> sourceDocumentsComponent = CaseIntakePageFactory.getWrappedInboxItemRecord().getSourceDocumentsComponent();

    public SDTableFeature(SDDto model) {
        this.model = model;
    }

    public void selectSendForProcessing() {
        sourceDocumentsComponent.clickOnCheckForProcessingCheckbox(model.getFileName());
    }

    public void selectTranslateCheckbox() {
        sourceDocumentsComponent.clickOnTranslateCheckbox(model.getFileName());
        waitForSpinnerToDisappear();
    }

    public void verifySendForProcessingEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifySendForProcessingEnabled(model.getFileName(), isEnabled);
        waitForSpinnerToDisappear();
    }

    public void clickOnProtectedToggle() {
        sourceDocumentsComponent.clickOnProtectedToggle(getRow());
    }

    public void clickOnProtectedToggle(String documentName) {
        sourceDocumentsComponent.clickOnProtectedToggle(documentName);
    }
    public void openDVRReport() {
        sourceDocumentsComponent.clickOnDVRReport();
    }
    public void clickOnProtectedAllToggle() {
        sourceDocumentsComponent.clickOnProtectedAllToggle();
    }

    public String getCreatedDateValue() {
        return sourceDocumentsComponent.getCreatedDate(getRow());
    }

    public void verifyProtectedToggleSwitchedOn(boolean isSwitchedOn) {
        sourceDocumentsComponent.verifyProtectedToggleSwitchedOn(getRow(), isSwitchedOn);
    }

    public void verifyValidityDocumentStatus(boolean isValid) {
        sourceDocumentsComponent.verifyDocumentValidityStatus(getRow(), isValid);
    }

    public void verifyPencilButtonDisplayed(boolean isDisplayed) {
        sourceDocumentsComponent.isPencilButtonDisplayed(getRow(), isDisplayed);
    }

    public void clickEditJustificationButton() {
        sourceDocumentsComponent.clickEditJustificationButton(getRow());
    }

    public void verifyAddToAllGroupsToggleSwitchedOn(boolean isSwitchedOn) {
        sourceDocumentsComponent.verifyAddToAllGroupsToggleSwitchedOn(getRow(), isSwitchedOn);
    }

    public void verifyProtectedAllToggleSwitchedOn(boolean isSwitchedOn) {
        sourceDocumentsComponent.verifyProtectedAllToggleSwitched(isSwitchedOn);
    }

    public void verifyProtectedAllToggleEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifyProtectedAllToggleDisabled(isEnabled);
    }

    public void switchAddToAllGroups() {
        sourceDocumentsComponent.addToAllGroups(getRow());
    }

    public void verifySDDetails() {
        sourceDocumentsComponent.verifySDDetails(getRow());
    }

    public void verifyRedactedSDDetails() {
        sourceDocumentsComponent.verifyRedactedSDDetails(getRow());
    }

    public void verifyMarkAsInvalidButtonEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifyMarkAsInvalidButtonEnabled(getRow(), isEnabled);
    }

    public void verifyMarkAsValidButtonEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifyMarkAsValidButtonEnabled(getRow(), isEnabled);
    }

    public void verifySDTableColumns(List<String> columnList) {
        sourceDocumentsComponent.verifySDTableColumns(columnList);
    }

    public void verifySDTableColumnsMissing(List<String> columnList) {
        sourceDocumentsComponent.verifySDTableColumnsMissing(columnList);
    }

    public void verifyProtectedToggleEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifyProtectedToggleEnabled(getRow(), isEnabled);
    }

    public void expandActions() {
        sourceDocumentsComponent.expandActions(getRow());
    }

    public void markAsInvalid() {
        sourceDocumentsComponent.markAsInvalid(getRow());
    }

    public void markAsValid() {
        sourceDocumentsComponent.markAsValid(getRow());
    }

    public void verifyDocMissingInSDGrid() {
        sourceDocumentsComponent.verifyDocMissingInSDGrid(getRow());
    }

    public void verifySelectForPreviewingCheckboxEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifySelectForPreviewingCheckboxEnabled(getRow(), isEnabled);
    }

    public void verifySelectForPreviewingChecked(boolean isChecked) {
        sourceDocumentsComponent.verifySelectForPreviewingCheckboxChecked(getRow(), isChecked);
    }

    public void verifyIsRedactedCheckboxEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifyIsRedactedCheckboxEnabled(getRow(), isEnabled);
    }

    public void openE2BViewer() {
        sourceDocumentsComponent.openE2BViewer(getRow());
    }

    public void isE2BViewerIconDisplayed(boolean isDisplayed) {
        sourceDocumentsComponent.isE2BViewerIconDisplayed(getRow(), isDisplayed);
    }

    public void verifyIsTranslationRequiredCheckboxEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifyIsTranslationRequiredCheckboxEnabled(model.getFileName(), isEnabled);
    }

    public void verifyReprocessButtonEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifyReprocessButtonEnabled(getRow(), isEnabled);
    }

    public void verifyAddToAllGroupsToggleEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifyAddToAllGroupsToggleEnabled(getRow(), isEnabled);
    }

    public IRedactOverlay checkIsRedactedCheckbox() {
        sourceDocumentsComponent.checkIsRedactedCheckbox(getRow());
        return CaseIntakePageFactory.getRedactOverlay();
    }

    public void verifyIsRedactedChecked(boolean isChecked) {
        sourceDocumentsComponent.verifyIsRedactedChecked(getRow(), isChecked);
    }

    public void selectSDForPreviewing() {
        sourceDocumentsComponent.selectSDForPreviewing(getRow());
    }

    public void verifySendForProcessingChecked(boolean isChecked) {
        sourceDocumentsComponent.verifySendForProcessingChecked(getRow(), isChecked);
    }

    public void verifyTranslateChecked(boolean isChecked) {
        sourceDocumentsComponent.verifyTranslateChecked(getRow(), isChecked);
    }

    public void waitUntilSourceDocumentsLoaded() {
        sourceDocumentsComponent.waitUntilSourceDocumentsTableLoaded();
    }

    public void checkSDCreatedDate(LocalDateTime expectedCreatedDate) {
        DateTimeFormatter formatter = new DateTimeFormatterBuilder()
                .parseCaseInsensitive()
                .appendPattern("dd-MMM-yyyy hh:mm a")
                .toFormatter(Locale.getDefault());
        String createdDateString = sourceDocumentsComponent.getCreatedDate(getRow());
        LocalDateTime createdDate = LocalDateTime.parse(createdDateString, formatter);
        Assert.assertEquals(createdDate, expectedCreatedDate.truncatedTo(ChronoUnit.MINUTES));
    }

    public void triageAccept() {
        sourceDocumentsComponent.triageAccept(getRow());
    }

    public void verifyTriageAcceptButtonEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifyTriageAcceptButtonEnabled(getRow(), isEnabled);
    }

    public void verifyTriageRejectButtonEnabled(boolean isEnabled) {
        sourceDocumentsComponent.verifyTriageRejectButtonEnabled(getRow(), isEnabled);
    }

    public void verifyTriageAcceptButtonIsNotPresent() {
        sourceDocumentsComponent.verifyTriageAcceptButtonNotPresent(getRow());
    }

    public void verifyTriageRejectButtonIsNotPresent() {
        sourceDocumentsComponent.verifyTriageRejectButtonNotPresent(getRow());
    }

    public void triageReject() {
        sourceDocumentsComponent.triageReject(getRow());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (model.getStorageFileType() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(STORAGE_FILE_TYPE.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getStorageFileType())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (model.getFileName() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(LocalizationUtils.translate(FILE_NAME.getColumn()))
                            .type(CellType.CONTENT)
                            .value(model.getFileName())
                            .subLocator(new GridLocator(By.cssSelector("lightning-formatted-text")))
                            .build());
        }
        if (model.getDocumentStatus() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(DOCUMENT_STATUS.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getDocumentStatus())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (model.getStatusDescription() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(STATUS_DESCRIPTION.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getStatusDescription())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (model.getE2bFileType() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(E2B_FILE_TYPE.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getE2bFileType())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (model.getReason() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(REASON.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getReason())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (model.getGroupName() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(GROUP_NAME.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getGroupName())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (model.getIntake() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(INTAKE.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getIntake())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (model.getJustification() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(JUSTIFICATION.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getJustification())
                            .subLocator(new GridLocator(By.cssSelector("lightning-formatted-text[title]")))
                            .build());
        }
        if (model.getInvalidJustification() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(INVALID_JUSTIFICATION.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getInvalidJustification())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (model.getTriageStatus() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(TRIAGE_STATUS.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getTriageStatus())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (model.getPrimaryReporterCountry() != null) {
            row.cell(Cell.builder()
                    .columnName(PRIMARY_REPORTER_COUNTRY.getColumn())
                    .type(CellType.CONTENT)
                    .value(model.getPrimaryReporterCountry())
                    .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                    .build());
        }

        if (model.getPrimarySuspectProduct() != null) {
            row.cell(Cell.builder()
                    .columnName(PRIMARY_SUSPECT_PRODUCT.getColumn())
                    .type(CellType.CONTENT)
                    .value(model.getPrimarySuspectProduct())
                    .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                    .build());
        }
        return row.build();
    }
}
