package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.TableColumns;
import domain.web.pageobjects.components.grid.Cell;
import domain.web.pageobjects.components.grid.CellType;
import domain.web.pageobjects.components.grid.GridLocator;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.overlays.caseintake.IDeleteItemOverlay;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemPage;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.By;

import java.util.List;

import static com.codeborne.selenide.Selenide.sleep;

public class TableFeature {

    private final InboxComponentModel model;
    private final IInboxItemsPage inboxItemsPage = CaseIntakePageFactory.getWrappedInboxItems();
    private final IIntakeItemPage intakeItemPage = CaseIntakePageFactory.getIntakeItemPage();
    private final ICaseItemsPage caseItemsPage = CaseIntakePageFactory.getWrappedCPItems();


    public TableFeature(InboxComponentModel model) {
        this.model = model;
    }

    public IInboxItemRecordPage openItem() {
        inboxItemsPage.openItem(getRow());
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    public IIntakeItemRecordPage openIntakeItem() {
        intakeItemPage.openSearchedIntakeItem();
        return CaseIntakePageFactory.getWrappedIntakeItemRecord();
    }

    public void verifyRow() {
        inboxItemsPage.verifyRow(getRow());
    }

    public boolean verifyNumberOfRows(int expectedNumberOfRows) {
        return inboxItemsPage.getItemsCount()==expectedNumberOfRows;
    }

    public void verifyColumns(List<String> columns) {
        inboxItemsPage.verifyColumns(columns);
    }

    public void verifyRowMissing() {
        inboxItemsPage.verifyRowMissing(getRow());
    }

    public void selectRow() {
        inboxItemsPage.selectItem(getRow());
    }

    public void selectIntakeRow() {
        inboxItemsPage.selectItem(model.getIntakeItem());
    }

    public void selectInboxRow() {
        inboxItemsPage.selectItem(model.getInboxItem());
    }

    public IInboxItemsPage waitForRow() {
        return inboxItemsPage.waitForItemPresent(getRow());
    }

    public IDeleteItemOverlay openDeleteOverlay() {
        inboxItemsPage.delete(getRow());
        return CaseIntakePageFactory.getWrappedDeleteItemOverlay();
    }

    public IChangeOwnerOverlay openChangeOwnerOverlay() {
        inboxItemsPage.changeOwner(getRow());
        return CaseIntakePageFactory.getWrappedChangeOwnerOverlay();
    }

    public IInboxItemRecordPage selectInboxItemStatus(String status) {
        inboxItemsPage.setItemStatus(getRow(), status);
        return CaseIntakePageFactory.getWrappedInboxItemRecord();
    }

    public void searchRecord(String recordName) {
        inboxItemsPage.pageHeader().search(recordName);
        for (int i = 0; i < 3; i++) {
            if (!isItemPresent()) {
                inboxItemsPage.clickIntakeItemColumn();
                sleep(2000);
            } else {
                break;
            }
        }
    }

    public void verifyArchivedCPItem(boolean isArchived) {
        caseItemsPage.verifyArchivedCPColumns(getRow(), isArchived);
    }

    public boolean isItemPresent() {
        return inboxItemsPage.isItemPresent(getRow());
    }

    private Row getRow() {
        Row.RowBuilder row = Row.builder();
        if (model.getIntakeItem() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(TableColumns.INTAKE_ITEM.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getIntakeItem())
                            .subLocator(new GridLocator(By.cssSelector("a")))
                            .build())
                    .build();
        }
        if (model.getCaseNumber() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(TableColumns.CASE_NUMBER.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getCaseNumber())
                            .subLocator(new GridLocator(By.cssSelector("a[target=_self]")))
                            .build())
                    .build();
        }
        if (model.getInboxItem() != null) {
            row.cell(
                    Cell.builder()
                            .columnName(TableColumns.INBOX_ITEM.getColumn())
                            .type(CellType.CONTENT)
                            .value(model.getInboxItem())
                            .subLocator(new GridLocator(By.cssSelector("a")))
                            .build())
                    .build();
        }
        if (model.getItemStatus() != null) {
            row.cell(Cell.builder()
                    .columnName(TableColumns.STATUS.getColumn())
                    .type(CellType.CONTENT)
                    .value(model.getItemStatus().getLabel())
                    .subLocator(new GridLocator(By.cssSelector("span.slds-truncate")))
                    .build());
        }
        if (model.getOwnerLastName() != null) {
            row.cell(Cell.builder()
                    .columnName(TableColumns.OWNER_LAST_NAME.getColumn())
                    .type(CellType.CONTENT)
                    .value(model.getOwnerLastName())
                    .subLocator(new GridLocator(By.cssSelector("")))
                    .subLocator(model.getOwnerLastName().equals("") ?
                            new GridLocator(By.cssSelector("span.slds-truncate")) : new GridLocator(By.cssSelector("a")))
                    .build());
        }
        return row.build();
    }
}