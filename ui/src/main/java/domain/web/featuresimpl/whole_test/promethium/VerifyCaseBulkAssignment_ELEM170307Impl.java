package domain.web.featuresimpl.whole_test.promethium;

import data.enums.AppUser;
import data.enums.OwnerType;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.inboxitems.TableFeature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUser;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.CaseItemRecordBasePage;
import domain.web.pageobjects.pages.caseprocessing.caserecordpage.ICaseItemRecordPage;

import java.util.List;

import static data.enums.AppUserGroup.*;

public class VerifyCaseBulkAssignment_ELEM170307Impl extends CaseItemRecordBasePage implements Feature {

    private CaseComponentModel caseModel1, caseModel2, caseModel3, caseModel4;
    private String searchText;
    private IInboxItemsPage page;

    public VerifyCaseBulkAssignment_ELEM170307Impl(String searchText, List<CaseComponentModel> caseModels) {
        this.caseModel1 = caseModels.get(0);
        this.caseModel2 = caseModels.get(1);
        this.caseModel3 = caseModels.get(2);
        this.caseModel4 = caseModels.get(3);
        this.searchText = searchText;
    }

    @Override
    public void init() {
        openCaseListView(ItemsCategory.ALL_CASES);
        page= CaseIntakePageFactory.getWrappedInboxItems();
    }

    @Override
    public void execute() {
        //Change Case owners as per pre-requisites
        APIPageFactory.getAPIUpdate()
                .changeCaseOwner(caseModel1.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR);
        APIPageFactory.getAPIUpdate()
                .changeCaseOwner(caseModel2.getCaseId(), AppUser.FINALIZATION_USER_1);
        APIPageFactory.getAPIUpdate()
                .changeCaseOwner(caseModel3.getCaseId(), AppUser.FINALIZATION_USER_2);
        APIPageFactory.getAPIUpdate()
                .changeCaseOwner(caseModel4.getCaseId(), AppUser.FINALIZATION_USER_1);


        //Step-2
        page.pageHeader().search(searchText);
        for (int i = 0; i <= 10; i++) {
            page.pageHeader().sortCaseItemColumnInDescOrder();
            if ((new TableFeature(InboxComponentModel.builder().caseNumber(caseModel1.getCaseNumber()).build())
                    .verifyNumberOfRows(4))) {
                break;
            }
        }
        new TableFeature(InboxComponentModel.builder().caseNumber(caseModel1.getCaseNumber()).build()).selectRow();
        new TableFeature(InboxComponentModel.builder().caseNumber(caseModel2.getCaseNumber()).build()).selectRow();
        new TableFeature(InboxComponentModel.builder().caseNumber(caseModel3.getCaseNumber()).build()).selectRow();

        //Step-3 and Step-4
        page
                .pageHeader()
                .openChangeOwner()
                .selectOwnerType(OwnerType.QUEUES.getName())
                .selectOwner(QU_US_FINALIZATION.getName())
                .clickSave();

        page.verifyToasterMessage("3 owners have been changed.");

        //Step-5
        //Login Another User - US Finalization User 1
        LoginAnotherUser.logoutAndLoginAnotherUser(AppUser.FINALIZATION_USER_1);

        //Step-6
        openCaseListView(ItemsCategory.ALL_CASES);
        page.pageHeader().search(searchText);
        if (!(new TableFeature(InboxComponentModel.builder().caseNumber(caseModel4.getCaseNumber()).build()).verifyNumberOfRows(4))) {
            page.pageHeader().sortCaseItemColumnInDescOrder();
        }
        new TableFeature(InboxComponentModel.builder().caseNumber(caseModel4.getCaseNumber()).build()).selectRow();

        //Step-7
        page
                .pageHeader()
                .openChangeOwner()
                .selectOwnerType(OwnerType.QUEUES.getName())
                .selectOwner(QU_US_DATA_ENTRY.getName())
                .clickSave();

        //Step-8
        //Verify Error Message - Ownership cannot be changed.
        page
                .verifyToasterMessage("1 record encountered an error.");

        //Step-9
        page
                .pageHeader()
                .openChangeOwner()
                .selectOwnerType(OwnerType.QUEUES.getName())
                .selectOwner(QU_US_FINALIZATION.getName())
                .clickSave();

        //Step-8
        //Verify Success Message - 1 owner has been changed
        page
                .verifyToasterMessage("1 owner has been changed.");
    }
}
