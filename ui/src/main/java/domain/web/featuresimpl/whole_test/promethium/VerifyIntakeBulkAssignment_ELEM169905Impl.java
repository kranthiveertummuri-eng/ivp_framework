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

public class VerifyIntakeBulkAssignment_ELEM169905Impl extends IntakeRecordBaseFeature implements Feature {

    private IntakeComponentModel intake1, intake2, intake3, intake4;
    private String searchText;
    private IInboxItemsPage inboxItemsPage;

    public VerifyIntakeBulkAssignment_ELEM169905Impl(String searchText, List<IntakeComponentModel> intakeModels) {
        this.intake1 = intakeModels.get(0);
        this.intake2 = intakeModels.get(1);
        this.intake3 = intakeModels.get(2);
        this.intake4 = intakeModels.get(3);
        this.searchText = searchText;
    }

    @Override
    public void init() {
        inboxItemsPage = openIntakeListView(ItemsCategory.GENERAL);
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
        APIPageFactory.getAPIUpdate()
                .changeIntakeOwner(intake4.getIntakeId(), AppUser.US_GLOBAL_INTAKE_USER_1, AppUser.CASE_INTAKE_US_SUPERVISOR);


        //Step-2
        inboxItemsPage.pageHeader().search(searchText);
        for (int i = 0; i <= 10; i++) {
            if (!(new TableFeature(InboxComponentModel.builder().intakeItem(intake1.getIntakeNumber()).build())
                    .verifyNumberOfRows(4))) {
                inboxItemsPage.sortFirstColumnInDescOrder();
                if (!(new TableFeature(InboxComponentModel.builder().intakeItem(intake1.getIntakeNumber()).build())
                        .verifyNumberOfRows(4)))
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

        inboxItemsPage.verifyToasterMessage("3 owners have been changed.");

        //Step-5
        //Login Another User - US Global Intake User 1
        LoginAnotherUser.logoutAndLoginAnotherUser(AppUser.US_GLOBAL_INTAKE_USER_1);

        //Step-6
        openIntakeListView(ItemsCategory.GENERAL);
        inboxItemsPage.pageHeader().search(searchText);

        for (int i=0; i<=10; i++){
            if (!(new TableFeature(InboxComponentModel.builder().intakeItem(intake4.getIntakeNumber()).build())
                    .verifyNumberOfRows(4))) {
                inboxItemsPage.sortFirstColumnInDescOrder();
                if (!(new TableFeature(InboxComponentModel.builder().intakeItem(intake4.getIntakeNumber()).build())
                        .verifyNumberOfRows(4)))
                    inboxItemsPage.sortFirstColumnInDescOrder();
            }else
                break;
        }

        new TableFeature(InboxComponentModel.builder().intakeItem(intake4.getIntakeNumber()).build()).selectRow();

        //Step-7
        inboxItemsPage
                .clickOnChangeOwnerButton()
                .selectOwnerType(OwnerType.QUEUES.getName())
                .selectOwner(QU_US_INTAKE.getName())
                .clickSave();

        //Step-8
        inboxItemsPage.verifyToasterMessage("1 owner has been changed.");
    }
}
