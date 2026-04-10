package domain.web.pageobjects.pages.caseprocessing.localcaseitems;

public interface ILocalCaseItemsPage {

    ILocalCaseItemsPage selectWorklist(String worklistName);

    ILocalCaseItemsPage verifyIfCaseCanBeFoundInCurrentWorklist(String caseNumber, boolean shouldBePresent);

    ILocalCaseItemsPage waitUntilLoaded();
}
