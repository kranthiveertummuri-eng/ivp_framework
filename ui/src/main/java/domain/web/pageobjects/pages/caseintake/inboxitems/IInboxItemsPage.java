package domain.web.pageobjects.pages.caseintake.inboxitems;

import domain.web.pageobjects.components.caseintake.IPageHeader;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.overlays.caseintake.IDeleteItemOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;

import java.util.List;

public interface IInboxItemsPage {

    IPageHeader<InboxItemsPage> pageHeader();

    IInboxItemRecordPage openItem(Row row);

    int getItemsCount();

    IInboxItemRecordPage setItemStatus(Row row, String Status);

    IInboxItemsPage selectItem(Row row);
    IInboxItemsPage selectItem(String item);

    IDeleteItemOverlay delete(Row row);

    IChangeOwnerOverlay changeOwner(Row row);

    IChangeOwnerOverlay verifyChangeOwnerItemIsPresentInActionsMenu(String rowText);

    IInboxItemsPage verifyRecords(List<Row> rows);

    IInboxItemsPage verifyRow(Row row);

    IInboxItemsPage verifyColumns(List<String> columns);

    IInboxItemsPage verifyRowMissing(Row row);

    IInboxItemsPage waitForItemPresent(Row row);

    boolean isItemPresent(Row row);

    IInboxItemsPage verifyInboxColumns(List<String> columns);

    IInboxItemsPage clickIntakeItemColumn();

    IInboxItemsPage sortFirstColumnInDescOrder();
    IInboxItemsPage sortFirstColumnInAscOrder();
    IInboxItemsPage sortDateReceivedInDescOrder();
    IInboxItemsPage sortDateReceivedInAscOrder();

    IInboxItemsPage clickMultipleIntakeItem(Integer numberOfItemsToClick);

    IInboxItemsPage clickMultipleCaseItem(Integer numberOfItemsToClick);

    IInboxItemsPage clickMultipleCaseItemNew(Integer numberOfItemsToClick);

    void verifyToasterMessage(String message);

    void verifyToasterTitle(String title);

    IInboxItemsPage verifyChkBoxForGivenIntakeItem(Integer numberOfRecord, boolean isChecked);

    IInboxItemsPage verifyIntakeItemsPresentIsTheList(String intakeItem);

    IInboxItemsPage verifyIntakeItemsNotPresentIsTheList();

    String getItemColumnValue(String itemName, String columnName);
    IInboxItemsPage selectItem(String user,int items);

    IInboxItemsPage verifyStatus(String recordName, String status);

    IInboxItemsPage verifyAssignee(String recordName, String assignee);
    IInboxItemsPage verifyRecordBU(String recordName, String recordBU);

    IInboxItemsPage verifyColumnValue(String actualValue, String expectedValue);

    IInboxItemsPage verifyJustification(String recordName, String invalidJustification);

    IInboxItemsPage verifyIntakeItemsCheckBox();
    IInboxItemsPage verifyChangeOwnerButtonPresent(boolean isPresent);

    IInboxItemsPage verifyInboxErrorMessage(String inbox, String errorMessage);

    IInboxItemsPage clickInShowErrorButton(int errorNumber);

    IChangeOwnerOverlay clickOnChangeOwnerButton();
    void verifyShowErrorButtonIsVisible(boolean isVisible);
}
