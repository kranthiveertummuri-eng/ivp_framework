package domain.web.featuresimpl.caseintake.inboxitems;

import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import utils.TimeUtils;

public class VerifyInboxBulkChangeOwnerFeature extends InboxItemBaseFeature implements Feature {

    private final ItemsCategory itemsCategory;
    private final InboxComponentModel inboxModelSuccess;
    private final InboxComponentModel inboxModelFail;
    private final String owner;

    public VerifyInboxBulkChangeOwnerFeature(ItemsCategory category, InboxComponentModel inboxModelSuccess, InboxComponentModel inboxModelFail, String owner) {
        this.itemsCategory = category;
        this.inboxModelSuccess = inboxModelSuccess;
        this.inboxModelFail = inboxModelFail;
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
        inboxItemsPage.clickOnChangeOwnerButton();
        inboxItemsPage.verifyToasterMessage(UIStrings.SELECT_AT_LEAST_ONE_RECORD);
        new TableFeature(inboxModelSuccess).selectInboxRow();
        inboxItemsPage.clickOnChangeOwnerButton()
                .verifyNumberOfSelectedRecords(1)
                .verifySendNotificationCheckboxDisplayed(true)
                .verifyCancelBtnDisplayed(true)
                .verifyChangeOwnerBtnDisplayed(true)
                .clickCloseButton();
        inboxItemsPage.clickOnChangeOwnerButton()
                .clickCancelButton();
        inboxItemsPage.clickOnChangeOwnerButton()
                .clickSave()
                .verifyDVRErrorMessage(UIStrings.ENTER_NEW_OWNER_ERROR)
                .selectOwner(owner)
                .clickSave();
        inboxItemsPage.verifyToasterMessage("1 owner has been changed.");
        TimeUtils.waitABit();
        new TableFeature(inboxModelFail).selectInboxRow();
        inboxItemsPage.clickOnChangeOwnerButton()
                .clickSave()
                .selectOwner(owner)
                .clickSave();
        inboxItemsPage.verifyToasterMessage("1 record encountered an error.");
        TimeUtils.waitABit();
        new TableFeature(inboxModelSuccess).selectInboxRow();
        inboxItemsPage.clickOnChangeOwnerButton()
                .clickSave()
                .selectOwner(owner)
                .clickSave();
        inboxItemsPage.verifyToasterMessage("1 owner has been changed. 1 record encountered an error.");
    }
}
