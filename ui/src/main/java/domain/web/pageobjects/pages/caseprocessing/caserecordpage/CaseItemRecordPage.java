package domain.web.pageobjects.pages.caseprocessing.caserecordpage;

import domain.web.pageobjects.components.caseintake.IPageHeader;
import domain.web.pageobjects.pages.AbstractPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;

public class CaseItemRecordPage extends AbstractPage implements ICaseItemRecordPage {

    @Override
    public IPageHeader<InboxItemsPage> pageHeader() {
        return null;
    }
}