package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import helpers.SOQLHelpers;
import lombok.extern.java.Log;
import data.models.caseintake.InboxComponentModel;
import org.openqa.selenium.InvalidArgumentException;
import org.testng.Assert;
import utils.JavaScriptFunction;
import utils.WaitUtils;

import java.util.Objects;

import static domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage.existingIntakes;
@Log
public class SearchBulkIntakeAndHeaderFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private ItemsCategory itemsCategory;
    private boolean shouldBePresent;
    private final InboxComponentModel model;

    public SearchBulkIntakeAndHeaderFeature(boolean shouldBePresent, InboxComponentModel model) {
        this.itemsCategory = ItemsCategory.GENERAL;
        this.shouldBePresent = shouldBePresent;
        this.model = model;
    }

    @Override
    public void init() {
        page = openIntakeListView(itemsCategory);
    }

    @Override
    public void execute() {
        String[] intakeArray = existingIntakes.split(",");
        for (String intakeItem : intakeArray) {
            log.info("verifying the intake:- "+ intakeItem);
            if (intakeItem == null || intakeItem.isBlank()) {
                throw new InvalidArgumentException("Intake item name should not be empty or blank");
            }
            page = openIntakeListView(itemsCategory);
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
            }
            IRecordPageHeader<IntakeItemRecordPage> pageHeader = openIntakeItemRecordPage(itemsCategory, InboxComponentModel.builder()
                    .intakeItem(intakeItem)
                    .id(SOQLHelpers.getIntakeIdByName(intakeItem))
                    .build()).recordPageHeader();
            if (Objects.nonNull(model.getInboxItem()))
                pageHeader.verifyInboxName(model.getIntakeItem());
            if (Objects.nonNull(model.getItemStatus()))
                pageHeader.verifyIntakeStatus(model.getItemStatus());
            if (Objects.nonNull(model.getOwnerLastName()))
                pageHeader.verifyOwner(model.getOwnerLastName());
            if (Objects.nonNull(model.getComment()))
                pageHeader.verifyComment(model.getComment());
        }
    }
}
