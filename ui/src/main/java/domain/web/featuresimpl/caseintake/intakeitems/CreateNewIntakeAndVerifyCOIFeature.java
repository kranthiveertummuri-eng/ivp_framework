package domain.web.featuresimpl.caseintake.intakeitems;

import data.dto.CaseErrorWarningDto;
import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.models.caseintake.InitialFollowUpComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.InitialFollowUpOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IIntakeManualCreationPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IntakeManualCreationPage;
import helpers.DateHelper;

import java.util.Objects;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;

public class CreateNewIntakeAndVerifyCOIFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private CaseErrorWarningDto caseErrorModel;
    private AppUser user;

    public CreateNewIntakeAndVerifyCOIFeature(CaseErrorWarningDto caseErrorModel, AppUser user) {
        this.caseErrorModel = caseErrorModel;
        this.user = user;
    }

    @Override
    public void init() {
        page = openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        IIntakeManualCreationPage intakeManualCreationPage = new IntakeManualCreationPage();
        IRecordPageHeader<IntakeItemRecordPage> pageHeader = new IntakeItemRecordPage().recordPageHeader();

        page.pageHeader().clickNewIntake();

//        fillInitialFields(getCaseVersionModelWithoutCentralReceiptDate());
//        intakeManualCreationPage.save();
//
//        intakeManualCreationPage.verifyInitialFollowUpBorderRed()
//                .openNoticeOverlay()
//                .verifyBlankCentralErrors()
//                .close();
        fillInitialFields(getCaseVersionModelWithoutCentralReceiptDate());
        fillInitialFields(getCurrentCaseVersionModel());
        intakeManualCreationPage.save()
                .verifyIntakePageDisplayed(true);

        pageHeader.verifyIntakeStatus(IN_PROGRESS)
                .verifyOwner(user.getName());

        ICaseOverviewComponent caseOverview = new IntakeItemRecordPage().getCaseOverviewComponent();
        caseOverview.verifyCOIErrorMessageDisplayed(true, "");
        new CaseErrorTableFeature(caseErrorModel).verifyCaseErrorIsDisplayed(true);
    }

    private void fillInitialFields(InitialFollowUpComponentModel model) {
        if (Objects.nonNull(model.getLocalReceiptDate()))
            new InitialFollowUpOverlay().fillLocalReceiptDate(model.getLocalReceiptDate());
        if (Objects.nonNull(model.getCentralReceiptDate()))
            new InitialFollowUpOverlay().fillCentralReceiptDate(model.getCentralReceiptDate());
    }

    private InitialFollowUpComponentModel getCaseVersionModelWithoutCentralReceiptDate() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getCurrentDate())
                .build();
    }

    private InitialFollowUpComponentModel getCurrentCaseVersionModel() {
        return InitialFollowUpComponentModel.builder()
                .centralReceiptDate(DateHelper.getCurrentDate())
                .build();
    }

}