package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.pageobjects.components.caseintake.itemcomponents.ICSCaseErrorWarningComponent;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import data.dto.CaseErrorWarningDto;
import org.openqa.selenium.By;

public class CaseErrorTableFeature {
    private final ICSCaseErrorWarningComponent caseErrorWarningComponent = new IntakeItemRecordPage().getCaseErrorWarningComponent();
    private final CaseErrorWarningDto caseErrorWarningDTO;


    public CaseErrorTableFeature(CaseErrorWarningDto caseErrorWarningDTO) {
        this.caseErrorWarningDTO = caseErrorWarningDTO;
    }

    public ICSCaseErrorWarningComponent verifyCaseErrorIsDisplayed(boolean isDisplayed) {
        caseErrorWarningComponent.verifyComponentExist(true);
        caseErrorWarningComponent.isRowDisplayed(getRow(), isDisplayed);
        return new IntakeItemRecordPage().getCaseErrorWarningComponent();
    }

    public ICSCaseErrorWarningComponent verifyCaseErrorComponentIsDisplayed(boolean isDisplayed) {
        caseErrorWarningComponent.isRowDisplayedInComponent(getRow(), isDisplayed);
        return new IntakeItemRecordPage().getCaseErrorWarningComponent();
    }

    public CaseErrorTableFeature clickViewAllButton() {
        caseErrorWarningComponent.clickViewAllButton();
        return this;
    }

    public boolean isViewAllPresent() {
        return caseErrorWarningComponent.isViewAllButtonPresent();
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (caseErrorWarningDTO.getSection() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Section")
                            .type(CellType.CONTENT)
                            .value(caseErrorWarningDTO.getSection())
                            .subLocator(new GridLocator(By.cssSelector("lightning-base-formatted-text")))
                            .build());
        }
        if (caseErrorWarningDTO.getMessage() != null) {
            row.cell(
                    Cell.builder()
                            .columnName("Message")
                            .type(CellType.CONTENT)
                            .value(caseErrorWarningDTO.getMessage())
                            .subLocator(new GridLocator(By.cssSelector("lightning-base-formatted-text")))
                            .build());
        }
        return row.build();
    }
}
