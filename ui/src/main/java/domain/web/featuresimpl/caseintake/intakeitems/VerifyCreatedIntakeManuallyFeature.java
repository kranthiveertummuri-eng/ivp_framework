package domain.web.featuresimpl.caseintake.intakeitems;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.picklists.CountrySnowflake;
import data.sobjectfields.CSRVersionFields;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.IRecordPageHeader;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.InitialFollowUpOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IIntakeManualCreationPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IntakeManualCreationPage;
import helpers.DateHelper;
import data.models.caseintake.InitialFollowUpComponentModel;

import java.util.Objects;

import static data.enums.caseintake.ItemStatus.IN_PROGRESS;

public class VerifyCreatedIntakeManuallyFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private final AppUser user;

    public VerifyCreatedIntakeManuallyFeature(AppUser user) {
        this.user = user;
    }

    @Override
    public void init() {
        page = openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        page.pageHeader().clickNewIntake();
        IIntakeManualCreationPage intakeManualCreationPage = new IntakeManualCreationPage();
        IRecordPageHeader<IntakeItemRecordPage> pageHeader = new IntakeItemRecordPage().recordPageHeader();

        intakeManualCreationPage
                .verifyCancelDisplayed()
                .save();
        Selenide.sleep(5000);

        intakeManualCreationPage
                .verifyFieldErrorMessage(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel(), UIStrings.CENTRAL_RECEIPT_DATE_IS_MANDATORY_ERROR)
                .verifyFieldErrorMessage(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel(), UIStrings.LOCAL_RECEIPT_DATE_IS_MANDATORY_ERROR)
                .verifyFieldErrorMessage(UiSheetLabelsFromSnowflake_A_C.COUNTRY_OF_INCIDENCE__CASE_OVERVIEW__NA.getLocalizedLabel(), UIStrings.COUNTRY_OF_INCIDENCE_IS_MANDATORY);

        intakeManualCreationPage.cancel();

        page = openIntakeListView(ItemsCategory.GENERAL);
        Selenide.sleep(30000);
        page.pageHeader().clickNewIntake();
        Selenide.sleep(30000);
        fillInitialFields(getFutureCaseVersionModel());
        intakeManualCreationPage.save();
        Selenide.sleep(5000);
        intakeManualCreationPage.verifyFieldErrorMessage(CSRVersionFields.CENTRAL_RECEIPT_DATE.getLabel(), UIStrings.CENTRAL_RECEIPT_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR)
                                .verifyFieldErrorMessage(CSRVersionFields.LOCAL_RECEIPT_DATE.getLabel(), UIStrings.LOCAL_RECEIPT_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR)
                                .verifyFieldErrorMessage(CSRVersionFields.MANUFACTURER_RECEIPT_DATE.getLabel(), UIStrings.MANUFACTURER_RECEIPT_DATE_CANNOT_BE_A_FUTURE_DATE_ERROR);


        fillInitialFields(getCurrentCaseVersionModel());
        intakeManualCreationPage.save()
                .verifyIntakePageDisplayed(true);

        pageHeader.verifyIntakeStatus(IN_PROGRESS)
                .verifyOwner(user.getName());
    }

    private void fillInitialFields(InitialFollowUpComponentModel model) {
        if (Objects.nonNull(model.getLocalReceiptDate()))
            new InitialFollowUpOverlay().fillLocalReceiptDate(model.getLocalReceiptDate());
        if (Objects.nonNull(model.getCentralReceiptDate()))
            new InitialFollowUpOverlay().fillCentralReceiptDate(model.getCentralReceiptDate());
        if (Objects.nonNull(model.getManufacturerReceiptDate()))
            new InitialFollowUpOverlay().fillManufacturerReceiptDate(model.getManufacturerReceiptDate());
        if (Objects.nonNull(model.getCountryOfIncidence()))
            new InitialFollowUpOverlay().fillCountryOfIncidence(model.getCountryOfIncidence());
    }

    private InitialFollowUpComponentModel getFutureCaseVersionModel() {
        return InitialFollowUpComponentModel.builder()
                .centralReceiptDate(DateHelper.getFutureDate())
                .localReceiptDate(DateHelper.getFutureDate())
                .manufacturerReceiptDate(DateHelper.getFutureDate())
                .build();
    }

    private InitialFollowUpComponentModel getCurrentCaseVersionModel() {
        return InitialFollowUpComponentModel.builder()
                .localReceiptDate(DateHelper.getPastDate())
                .centralReceiptDate(DateHelper.getPastTwoDays())
                .manufacturerReceiptDate(DateHelper.getPastDate())
                .countryOfIncidence(CountrySnowflake.US)
                .build();
    }
}