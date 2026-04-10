package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.InvalidArgumentException;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.WaitUtils;

public class SearchForIntakeFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private InboxComponentModel intake;
    private ItemsCategory itemsCategory;
    private boolean shouldBePresent;
    private String intakeItem;
    private static final ItemsCategory DEFAULT_ITEM_CATEGORY = ItemsCategory.GENERAL;

    public SearchForIntakeFeature(InboxComponentModel intake) {
        this(intake, ItemsCategory.GENERAL, true);
    }

    public SearchForIntakeFeature(InboxComponentModel intake, boolean shouldBePresent) {
        this(intake, DEFAULT_ITEM_CATEGORY, shouldBePresent);
    }

    public SearchForIntakeFeature(InboxComponentModel intake, ItemsCategory category, boolean shouldBePresent) {
        this.intake = intake;
        this.itemsCategory = category;
        this.shouldBePresent = shouldBePresent;
        this.intakeItem = intake.getIntakeItem();
    }

    public SearchForIntakeFeature(String intakeItem, ItemsCategory category, boolean shouldBePresent) {
        this.intakeItem = intakeItem;
        this.itemsCategory = category;
        this.shouldBePresent = shouldBePresent;
    }

    @Override
    public void init() {
        page = openIntakeListView(itemsCategory);
    }

    @Override
    public void execute() {
        if (intakeItem == null || intakeItem.isBlank()) {
            throw new InvalidArgumentException("Intake item name should not be empty or blank");
        }
        page.pageHeader().search(intakeItem);
        JavaScriptFunction.waitForHTML();
        int attempts = 10;
        while (page.getItemsCount() != 1 && attempts > 0) {
            page.clickIntakeItemColumn();
            WaitUtils.waitForSpinnerToDisappear();
            attempts--;
        }
        if (shouldBePresent) {
            Assert.assertEquals(page.getItemsCount(), 1);
            page.verifyIntakeItemsPresentIsTheList(intakeItem);
        } else {
            Assert.assertEquals(page.getItemsCount(), 0);
            page.verifyIntakeItemsNotPresentIsTheList();
        }
    }
}
