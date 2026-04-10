package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.IInitialFollowUpOverlay;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.InitialFollowUpOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IntakeManualCreationPage;
import data.models.caseintake.InitialFollowUpComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyEditInitialFollowUpMandatoryFieldsFeature extends IntakeRecordBaseFeature implements Feature {

    private final InitialFollowUpComponentModel currentInitialFollowUpModel, emptyInitialFollowUpModel, centralLessInitialFollowUpModel, centralFutureInitialFollowUpModel;
    private IInboxItemsPage page;
    private IInitialFollowUpOverlay initialFollowUp;

    public VerifyEditInitialFollowUpMandatoryFieldsFeature(InitialFollowUpComponentModel currentInitialFollowUpModel, InitialFollowUpComponentModel emptyInitialFollowUpModel, InitialFollowUpComponentModel centralLessInitialFollowUpModel, InitialFollowUpComponentModel centralFutureInitialFollowUpModel) {
        this.currentInitialFollowUpModel = currentInitialFollowUpModel;
        this.emptyInitialFollowUpModel = emptyInitialFollowUpModel;
        this.centralLessInitialFollowUpModel = centralLessInitialFollowUpModel;
        this.centralFutureInitialFollowUpModel = centralFutureInitialFollowUpModel;
    }

    @Override
    public void init() {
        page = openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        page.pageHeader()
                .clickNewIntake();

        fillInitialFields(currentInitialFollowUpModel);

        new IntakeManualCreationPage()
                .save()
                .verifyIntakePageDisplayed(true);

        waitForHTML();

        initialFollowUp = new IntakeItemRecordPage().getInitialFollowUpComponent().editRow();
        fillInitialFields(emptyInitialFollowUpModel);
        initialFollowUp.verifyEmptyLocalANDCentralErrorDisplayed();

        fillInitialFields(centralFutureInitialFollowUpModel);
        initialFollowUp.verifyFutureCentralErrorDisplayed();

        fillInitialFields(currentInitialFollowUpModel);
        initialFollowUp.save();
    }

    private void fillInitialFields(InitialFollowUpComponentModel model) {
        if (Objects.nonNull(model.getLocalReceiptDate()))
            new InitialFollowUpOverlay().fillLocalReceiptDate(model.getLocalReceiptDate());
        if (Objects.nonNull(model.getCentralReceiptDate()))
            new InitialFollowUpOverlay().fillCentralReceiptDate(model.getCentralReceiptDate());
        if (Objects.nonNull(model.getManufacturerReceiptDate()))
            new InitialFollowUpOverlay().fillManufacturerReceiptDate(model.getManufacturerReceiptDate());
    }
}