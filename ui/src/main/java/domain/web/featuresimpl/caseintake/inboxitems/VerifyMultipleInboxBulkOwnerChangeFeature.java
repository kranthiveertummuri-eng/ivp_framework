package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import java.util.List;

public class VerifyMultipleInboxBulkOwnerChangeFeature extends InboxItemBaseFeature implements Feature {

    private final ItemsCategory itemsCategory;
    private final String owner;
    private final List<InboxComponentModel> inboxList;

    public VerifyMultipleInboxBulkOwnerChangeFeature(ItemsCategory category, List<InboxComponentModel> inboxList, String owner) {
        this.itemsCategory = category;
        this.inboxList = inboxList;
        this.owner = owner;
    }

    @Override
    public void init() {
        openInboxItemsPage(itemsCategory);
    }

    @Override
    public void execute() {
        IInboxItemsPage inboxItemsPage = CaseIntakePageFactory.getWrappedInboxItems();
        inboxItemsPage.sortDateReceivedInDescOrder();
        for (InboxComponentModel intakeItem : inboxList) {
            new TableFeature(intakeItem).selectRow();
        }
        inboxItemsPage.clickOnChangeOwnerButton()
                      .selectOwner(owner)
                      .clickSave();
        inboxItemsPage.verifyToasterMessage("2 owners have been changed. 3 records encountered an error.");
    }
}
