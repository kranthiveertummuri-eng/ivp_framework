package domain.web.featuresimpl.caseintake.inboxrecord;

import domain.web.pageobjects.components.caseintake.itemcomponents.ICSAttachmentComponent;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import data.dto.AttachmentsTableDto;
import data.dto.SDDto;
import org.openqa.selenium.By;

public class AttachmentsTableFeature {
    private final ICSAttachmentComponent attachmentComponent = new IntakeItemRecordPage().getAttachmentComponent();
    private final AttachmentsTableDto attachmentsTableDTO;
    private SDDto sdDto;


    public AttachmentsTableFeature(SDDto sdDto) {
        this.sdDto = sdDto;
        this.attachmentsTableDTO = AttachmentsTableDto.builder()
                .documentName(sdDto.getFileName())
                .build();
    }

    public void verifyAttachmentDocumentDisplayed(boolean isDisplayed) {
        attachmentComponent.isRowDisplayed(getRow(), isDisplayed);
    }

    public void verifyAttachmentTableIsNotExist() {
        attachmentComponent.verifyTableIsNotDisplayed();
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (attachmentsTableDTO.getDocumentName() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Document Name")
                            .type(CellType.CONTENT)
                            .value(attachmentsTableDTO.getDocumentName())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        if (attachmentsTableDTO.getDateAdded() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Date Added")
                            .type(CellType.CONTENT)
                            .value(attachmentsTableDTO.getDateAdded())
                            .subLocator(new GridLocator(By.cssSelector(".slds-truncate")))
                            .build());
        }
        return row.build();
    }
}
