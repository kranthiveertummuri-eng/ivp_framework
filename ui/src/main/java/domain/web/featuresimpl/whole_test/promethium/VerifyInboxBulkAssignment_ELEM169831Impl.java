package domain.web.featuresimpl.whole_test.promethium;

import data.enums.AppUser;
import data.enums.OwnerType;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.InboxItemBaseFeature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUser;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import java.util.List;

import static data.enums.AppUserGroup.QU_US_INBOX;

public class VerifyInboxBulkAssignment_ELEM169831Impl extends InboxItemBaseFeature implements Feature {

    private InboxComponentModel inbox1, inbox2, inbox3, inbox4;
    private String searchText;

    public VerifyInboxBulkAssignment_ELEM169831Impl(String searchText, List<InboxComponentModel> inboxModels) {
        this.inbox1 = inboxModels.get(0);
        this.inbox2 = inboxModels.get(1);
        this.inbox3 = inboxModels.get(2);
        this.inbox4 = inboxModels.get(3);
        this.searchText = searchText;
    }

    @Override
    public void init() {
        openInboxItemsPage(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        //Change Inbox owners as per pre-requisites
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inbox1.getId(), AppUser.CASE_INTAKE_US_SUPERVISOR);
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inbox2.getId(), AppUser.US_GLOBAL_INTAKE_USER_1);
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inbox3.getId(), AppUser.US_GLOBAL_INTAKE_USER_1);
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inbox4.getId(), AppUser.US_GLOBAL_INTAKE_USER_1);

        IInboxItemsPage inboxItemsPage = CaseIntakePageFactory.getWrappedInboxItems();

        //Search and Click on sort until all 4 records are displayed
        inboxItemsPage.pageHeader().search(searchText);
        for (int i=0; i<=10 ; i++) {
            if (!(new TableFeature(inbox1).verifyNumberOfRows(4))) {
                inboxItemsPage.sortDateReceivedInDescOrder();
                if (!(new TableFeature(inbox1).verifyNumberOfRows(4)))
                    inboxItemsPage.sortDateReceivedInAscOrder();
            }else
                break;
        }

        //Step-2
        new TableFeature(inbox1).selectRow();
        new TableFeature(inbox2).selectRow();
        new TableFeature(inbox3).selectRow();

        //Step-3 and Step-4
        inboxItemsPage
                .clickOnChangeOwnerButton()
                .selectOwnerType(OwnerType.QUEUES.getName())
                .selectOwner(QU_US_INBOX.getName())
                .clickSave();

        inboxItemsPage.verifyToasterMessage("3 owners have been changed.");

        //Step-5
        //Login Another User - US Global Intake User 1
        LoginAnotherUser.logoutAndLoginAnotherUser(AppUser.US_GLOBAL_INTAKE_USER_1);

        //Step-6
        openInboxItemsPage(ItemsCategory.GENERAL);
        inboxItemsPage.pageHeader().search(searchText);
        for (int i = 0; i <= 10; i++) {
            if (!(new TableFeature(inbox4).verifyNumberOfRows(4))) {
                inboxItemsPage.sortDateReceivedInDescOrder();
                if (!(new TableFeature(inbox4).verifyNumberOfRows(4)))
                    inboxItemsPage.sortDateReceivedInAscOrder();
            } else
                break;
        }

        new TableFeature(inbox4).selectRow();

        inboxItemsPage
                .clickOnChangeOwnerButton()
                .selectOwnerType(OwnerType.QUEUES.getName())
                .selectOwner(QU_US_INBOX.getName())
                .clickSave();

        inboxItemsPage.verifyToasterMessage("1 owner has been changed.");
    }
}
