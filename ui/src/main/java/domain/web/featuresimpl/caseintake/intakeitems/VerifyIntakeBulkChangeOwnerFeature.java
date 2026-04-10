package domain.web.featuresimpl.caseintake.intakeitems;

import data.constans.UIStrings;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.InboxItemBaseFeature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.IntakeItem.IIntakeItemPage;
import domain.web.pageobjects.pages.IntakeItem.IntakeItemPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.inboxitems.InboxItemsPage;

public class VerifyIntakeBulkChangeOwnerFeature extends IntakeRecordBaseFeature implements Feature {

    private ItemsCategory itemsCategory;
    private InboxComponentModel inboxModelSuccess;

    public VerifyIntakeBulkChangeOwnerFeature(ItemsCategory category, InboxComponentModel inboxModelSuccess) {
        this.itemsCategory = category;
        this.inboxModelSuccess = inboxModelSuccess;
    }

    @Override
    public void init() {
        openIntakeListView(itemsCategory);
    }

    @Override
    public void execute() {
        IInboxItemsPage inboxItemsPage = CaseIntakePageFactory.getWrappedInboxItems();
        inboxItemsPage.pageHeader().sortIntakeItemColumnInDescOrder();
        inboxItemsPage.clickOnChangeOwnerButton();
        inboxItemsPage.verifyToasterMessage(UIStrings.SELECT_AT_LEAST_ONE_RECORD);
        new TableFeature(inboxModelSuccess).selectIntakeRow();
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
                .clickCloseButton();
    }
}
