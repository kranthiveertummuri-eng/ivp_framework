package domain.web.pageobjects.pages.IntakeItem;

import domain.web.pageobjects.components.caseintake.IPageHeader;
import domain.web.pageobjects.overlays.caseintake.recordinformation.IEventProductAssessmentFullView;
import domain.web.pageobjects.pages.salesforce.IUserMenu;

import java.util.List;

public interface IIntakeItemPage {
    IPageHeader<IntakeItemPage> pageHeader();

    IIntakeItemPage selectWorkList(String worklistType);

    IUserMenu navigateTopageUserMenu();

    IIntakeItemPage verifySourceOfCase(String source);

    IIntakeItemPage verifyRecordBU(String recordBU);

    IIntakeItemPage selectAllItems();

    IIntakeItemPage verifyChangeOwnerSuccessMessage(String message);

    IIntakeItemPage verifyChangedOwnerInItemList(String ownerName);

    IIntakeItemPage checkIntakeNumberOFAllVisibleRows(String expectedIntakeNumber);

    IIntakeItemPage verifyListColumnsInIntakeTable(List<String> expectedColumnValue);

    IIntakeItemPage selectDisplayAsOption(String displayToSelect);

    IIntakeItemPage verifyKanbanDisplayIsVisible();

    IIntakeItemPage verifySplitDisplayIsVisible();

    IIntakeItemPage verifyTableDisplayIsVisible();

    IIntakeItemScreen openSearchedIntakeItem();

    IIntakeItemPage selectCheckBoxShouldDisplay();

    IIntakeItemPage verifyIntakeItemShouldDisplay();

    IIntakeItemPage VerifyArchivedIconShouldDisplay();

    IIntakeItemPage verifyOwnerNameShouldDisplay(String OwnerName);

    IIntakeItemPage verifyCreatedDateShouldDisplay();

    IIntakeItemPage verifyDateArchivedShouldDisplay();

    IIntakeItemPage verifyArchiveJustificationShouldDisplay();

    IIntakeItemPage verifyArchiveJustificationOtherShouldDisplay();

    IIntakeItemPage verifyNoSearchResultFound();

    IIntakeItemPage verifyWorklistDisplayed();

    IIntakeItemPage verifyListviewWithNameDisplayed(String listviewName);

    IIntakeItemPage waitUntilLoaded();

    IEventProductAssessmentFullView clickOnEventProductAssessmentInGrid(String eventProductAssessmentName);
    public List<String> extractIntakeIDs();
}
