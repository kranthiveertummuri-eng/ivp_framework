package domain.web.pageobjects.pages.caseprocessing.caseitems;

import data.enums.caseintake.SortModel;
import data.picklists.BusinessUnit;
import domain.web.pageobjects.components.caseintake.IPageHeader;
import domain.web.pageobjects.components.grid.Row;
import domain.web.pageobjects.overlays.caseintake.IChangeOwnerOverlay;
import domain.web.pageobjects.overlays.caseintake.IDeleteItemOverlay;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.ICaseItemRecordPage;

import java.util.List;

public interface ICaseItemsPage {

    IPageHeader<CaseItemsPage> pageHeader();

    ICaseItemRecordPage openCaseItem(Row row);

    ICaseItemsPage selectItem(Row row);

    ICaseItemsPage clickAdditionalActionsInRowByCaseNumber(String caseNumber);

    IChangeOwnerOverlay clickChangeOwnerUnderDropDown();

    IDeleteItemOverlay delete(Row row);

    IChangeOwnerOverlay changeOwner();

    ICaseItemsPage verifyRecords(List<Row> rows);

    ICaseItemsPage verifyRow(Row row);

    ICaseItemsPage verifyArchivedColumns(List<String> columns);

    ICaseItemsPage verifyRowMissing(Row row);

    ICaseItemsPage waitForItemPresent(Row row);

    boolean isItemPresent(Row row);

    ICaseItemsPage sortArchive(SortModel sort);

    void verifyArchivedCPColumns(Row row, boolean isArchived);

    void verifyToasterMessage(String message);

    public void closeToaster();
    public ICaseItemsPage verifyCaseOwner(String owner);

    ICaseItemsPage verifyRecordBU(String caseNumber, BusinessUnit businessUnit);

    ICaseItemsPage verifyCaseOwnerName(String caseNumber, String caseOwnerName);

    ICaseItemsPage verifyIfCaseIsPresentInAllCasesWorklist(String caseNumber, boolean shouldBePresent);
    public List<String> extractCaseIDs();
}
