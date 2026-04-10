package domain.web.pageobjects.components.caseintake;

import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caseitems.ICaseItemsPage;
import domain.web.pageobjects.pages.caseprocessing.localcaseitems.ILocalCaseItemsPage;

public interface INavigationMenu {

    IInboxItemsPage openInboxItem();

    ILocalCaseItemsPage openCSRLocalItem();

    IInboxItemsPage openIntakeItem();

    ICaseItemsPage openCaseItem();

    IInboxItemsPage openSubmissionsItem();

    IInboxItemsPage clickSelectedItem();

    IInboxItemsPage openTasksItem();

    IInboxItemsPage openAuditTrail();
}
