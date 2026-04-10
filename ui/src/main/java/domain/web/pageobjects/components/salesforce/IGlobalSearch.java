package domain.web.pageobjects.components.salesforce;

import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

public interface IGlobalSearch {
    boolean searchForItem(String itemName);

    IInboxItemRecordPage openSearchedInbox(String inboxItem);
}
