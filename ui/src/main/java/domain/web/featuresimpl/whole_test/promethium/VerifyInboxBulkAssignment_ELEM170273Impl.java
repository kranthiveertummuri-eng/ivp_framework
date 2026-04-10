package domain.web.featuresimpl.whole_test.promethium;

import data.enums.AppUser;
import data.enums.OwnerType;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.InboxItemBaseFeature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUser;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;

import java.util.List;

import static data.enums.AppUserGroup.QU_US_INBOX;
import static data.enums.AppUserGroup.QU_US_INTAKE;

public class VerifyInboxBulkAssignment_ELEM170273Impl extends IntakeRecordBaseFeature implements Feature {

    private InboxComponentModel inbox1, inbox2, inbox3;
    private IntakeComponentModel intake1, intake2, intake3;
    private String inboxSearchText, intakeSearchText;

    public VerifyInboxBulkAssignment_ELEM170273Impl(String inboxSearchText, String intakeSearchText, List<InboxComponentModel> inboxModels,
                                                    List<IntakeComponentModel> intakeModels) {
        this.inboxSearchText = inboxSearchText;
        this.intakeSearchText = intakeSearchText;
        this.inbox1 = inboxModels.get(0);
        this.inbox2 = inboxModels.get(1);
        this.inbox3 = inboxModels.get(2);

        this.intake1 = intakeModels.get(0);
        this.intake2 = intakeModels.get(1);
        this.intake3 = intakeModels.get(2);


    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        //Change Intake owners as per pre-requisites
        APIPageFactory.getAPIUpdate()
                .changeIntakeOwner(intake1.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR);
        APIPageFactory.getAPIUpdate()
                .changeIntakeOwner(intake2.getIntakeId(), AppUser.US_GLOBAL_INTAKE_USER_1, AppUser.CASE_INTAKE_US_SUPERVISOR);
        APIPageFactory.getAPIUpdate()
                .changeIntakeOwner(intake3.getIntakeId(), AppUser.US_GLOBAL_INTAKE_USER_2, AppUser.CASE_INTAKE_US_SUPERVISOR);

        //Change Inbox owners as per pre-requisites
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inbox1.getId(), AppUser.CASE_INTAKE_US_SUPERVISOR);
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inbox2.getId(), AppUser.US_GLOBAL_INTAKE_USER_1, AppUser.CASE_INTAKE_US_SUPERVISOR);
        APIPageFactory.getAPIUpdate()
                .changeInboxOwner(inbox3.getId(), AppUser.US_GLOBAL_INTAKE_USER_2, AppUser.CASE_INTAKE_US_SUPERVISOR);

        //Step-2
        IInboxItemsPage inboxItemsPage = openIntakeListView(ItemsCategory.GENERAL);
        inboxItemsPage.pageHeader().search(intakeSearchText);
        for (int i = 0; i <= 10; i++) {
            if (!(new TableFeature(InboxComponentModel.builder().intakeItem(intake1.getIntakeNumber()).build())
                    .verifyNumberOfRows(3))) {
                inboxItemsPage.sortFirstColumnInDescOrder();
                if (!(new TableFeature(InboxComponentModel.builder().intakeItem(intake1.getIntakeNumber()).build())
                        .verifyNumberOfRows(3)))
                    inboxItemsPage.sortFirstColumnInAscOrder();
            } else
                break;
        }
        new TableFeature(InboxComponentModel.builder().intakeItem(intake1.getIntakeNumber()).build()).selectRow();
        new TableFeature(InboxComponentModel.builder().intakeItem(intake2.getIntakeNumber()).build()).selectRow();
        new TableFeature(InboxComponentModel.builder().intakeItem(intake3.getIntakeNumber()).build()).selectRow();

        //Step-3 and Step-4
        inboxItemsPage
                .clickOnChangeOwnerButton()
                .selectOwnerType(OwnerType.QUEUES.getName())
                .selectOwner(QU_US_INTAKE.getName())
                .clickSave();

        inboxItemsPage.verifyToasterMessage("1 owner has been changed. 2 records encountered an error.");

        //Step-5
        inboxItemsPage = new InboxItemBaseFeature().openInboxItemsPage(ItemsCategory.GENERAL);
        inboxItemsPage.pageHeader().search(inboxSearchText);
        for (int i = 0; i <= 10; i++) {
            if (!(new TableFeature(inbox1).verifyNumberOfRows(3))) {
                inboxItemsPage.sortDateReceivedInDescOrder();
                if (!(new TableFeature(inbox1).verifyNumberOfRows(3)))
                    inboxItemsPage.sortDateReceivedInAscOrder();
            } else
                break;
        }
        new TableFeature(inbox1).selectRow();
        new TableFeature(inbox2).selectRow();
        new TableFeature(inbox3).selectRow();

        //Step-6
        inboxItemsPage
                .clickOnChangeOwnerButton()
                .selectOwnerType(OwnerType.QUEUES.getName())
                .selectOwner(QU_US_INBOX.getName())
                .clickSave();

        //Step-7
        inboxItemsPage.verifyToasterMessage("1 owner has been changed. 2 records encountered an error.");
    }
}
