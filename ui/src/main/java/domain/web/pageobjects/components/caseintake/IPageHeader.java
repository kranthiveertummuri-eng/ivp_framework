package domain.web.pageobjects.components.caseintake;

import domain.web.pageobjects.overlays.caseintake.*;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IBulkPrintOverlay;
import domain.web.pageobjects.overlays.caseprocessing.IArchiveCPWorklistOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IIntakeManualCreationPage;

import java.util.List;

public interface IPageHeader<T> {

    IInboxItemsPage openCategory(String category);

    List<String> getBuCategory();

    IDeleteItemOverlay deleteCategory();

    void search(String item);

    IInboxItemsPage openAll();

    ISelectFieldsToDisplayOverlay openSelectedFieldsOverlay();

    IChangeOwnerOverlay openChangeOwner();

    IChangeOwnerOverlay verifyChangeOwnerButtonIsDisplayed();

    IInboxItemsPage refresh();

    IIntakeManualCreationPage clickNewIntake();

    IArchiveCPWorklistOverlay clickArchiveBtn();

    IBulkPrintOverlay clickBulkPrint();

    IInboxItemsPage verifySelectedListView(String category, boolean isDisplayed);

    IPageHeader<T> verifyBulkPrintBtnDisplayed(boolean isDisplayed);

    IInboxItemsPage sortIntakeItemColumnInDescOrder();

    ICreateNewCategoryOverlay createCategory();

    IInboxItemsPage sortCaseItemColumnInDescOrder();

    IInboxItemsPage sortCaseItemColumnInAscOrder();

    PageHeader<T> verifyIfMarkAsValidButtonIsDisplayed(boolean isDisplayed);

    IMarkAsValidOverlay clickMarkAsValid();
    IInboxItemsPage sortInvalidatedByColumn(String user);

    IPageHeader<T> clickSelectListView();

    IPageHeader<T> verifyTableText();
    IPageHeader<T> verifyKanbanText();
}
