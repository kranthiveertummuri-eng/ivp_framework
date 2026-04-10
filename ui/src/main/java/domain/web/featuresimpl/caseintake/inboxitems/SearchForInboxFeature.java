package domain.web.featuresimpl.caseintake.inboxitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.InvalidArgumentException;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.WaitUtils;

public class SearchForInboxFeature extends InboxItemBaseFeature implements Feature {

    private IInboxItemsPage page;
    private InboxComponentModel inbox;
    private ItemsCategory itemsCategory;
    private boolean shouldBePresent;
    private static final ItemsCategory DEFAULT_ITEM_CATEGORY = ItemsCategory.GENERAL;

    public SearchForInboxFeature(InboxComponentModel inbox) {
        this(inbox, ItemsCategory.GENERAL, true);
    }
    public SearchForInboxFeature(InboxComponentModel inbox, boolean shouldBePresent) {
        this(inbox, DEFAULT_ITEM_CATEGORY, shouldBePresent);
    }

    public SearchForInboxFeature(InboxComponentModel inbox, ItemsCategory category, boolean shouldBePresent) {
        this.inbox = inbox;
        this.itemsCategory = category;
        this.shouldBePresent = shouldBePresent;
    }

    @Override
    public void init() {
        page = openInboxItemsPage(itemsCategory);
    }

    @Override
    public void execute() {
        if (inbox.getInboxItem() == null || inbox.getInboxItem().isBlank()) {
            throw new InvalidArgumentException("Inbox item name should not be empty or blank");
        }
        page.pageHeader().search(inbox.getInboxItem());
        JavaScriptFunction.waitForHTML();
        int attempts = 10;
        while (page.getItemsCount() != 1 && attempts > 0) {
            page.clickIntakeItemColumn();
            WaitUtils.waitForSpinnerToDisappear();
            attempts--;
        }
        if (shouldBePresent) {
            Assert.assertEquals(page.getItemsCount(), 1);
            page.verifyIntakeItemsPresentIsTheList(inbox.getInboxItem());
        } else {
            Assert.assertEquals(page.getItemsCount(), 0);
        }
    }
}
