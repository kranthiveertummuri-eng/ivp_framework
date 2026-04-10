package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.InitialFollowUpOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IIntakeManualCreationPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IntakeManualCreationPage;
import data.models.caseintake.InitialFollowUpComponentModel;

import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class CreateIntakeManuallyFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private InitialFollowUpComponentModel initialFollowUpModel;

    public CreateIntakeManuallyFeature(InitialFollowUpComponentModel initialFollowUpModel) {
        this.initialFollowUpModel = initialFollowUpModel;
    }

    @Override
    public void init() {
        waitForHTML();
        page = openIntakeListView(ItemsCategory.GENERAL);
    }

    @Override
    public void execute() {
        IIntakeManualCreationPage intakeManualCreationPage = new IntakeManualCreationPage();
        page.pageHeader().clickNewIntake();
        fillInitialFields(initialFollowUpModel);
        intakeManualCreationPage.save();
    }

    private void fillInitialFields(InitialFollowUpComponentModel model) {
        InitialFollowUpOverlay initialOverlay = new InitialFollowUpOverlay();
        if (Objects.nonNull(model.getLocalReceiptDate()))
            initialOverlay.fillLocalReceiptDate(model.getLocalReceiptDate());
        if (Objects.nonNull(model.getCentralReceiptDate()))
            initialOverlay.fillCentralReceiptDate(model.getCentralReceiptDate());
        if (Objects.nonNull(model.getManufacturerReceiptDate()))
            initialOverlay.fillManufacturerReceiptDate(model.getManufacturerReceiptDate());
        if (model.isOverrideCaseSeriousness())
            initialOverlay.clickOverrideCaseSeriousnessCheckbox();
        if (Objects.nonNull(model.getCaseType()))
            initialOverlay.selectCaseType(model.getCaseType());
        if (Objects.nonNull(model.getCaseValidity()))
            initialOverlay.selectCaseValidity(model.getCaseValidity());
        if (Objects.nonNull(model.getCaseCategory()))
            initialOverlay.fillCaseCategory(model.getCaseCategory());
        if (Objects.nonNull(model.getCountryOfIncidence()))
            initialOverlay.fillCountryOfIncidence(model.getCountryOfIncidence());
        initialOverlay.verifyCheckBoxDisplayed(false);
        if (model.isCaseSerious())
            initialOverlay.clickCaseSeriousCheckbox();
        if (model.isOtherSerious())
            initialOverlay.clickOtherSeriousCheckbox();
        if (model.isMedicallySignificant())
            initialOverlay.clickMedicallyCheckbox();
        if (model.isRequiringIntervention())
            initialOverlay.clickRequiringInterventionCheckbox();
        if (model.isCausedProlongedHospitalization())
            initialOverlay.clickHospitalizationCheckbox();
        if (model.isLifeThreatening())
            initialOverlay.clickLifeThreateningCheckbox();
        if (model.isResultsInDeath())
            initialOverlay.clickResultInDeathCheckbox();
        if (model.isDisablingIncapacitating())
            initialOverlay.clickDisablingCheckbox();
        if (model.isCongenitalAnomalyBirthDefect())
            initialOverlay.clickCongenitalAnomaly();
        if (Objects.nonNull(model.getMedicallyConfirmed()))
            initialOverlay.selectMedicallyConfirmed(model.getMedicallyConfirmed());
        if (Objects.nonNull(model.getCaseListedness()))
            initialOverlay.selectCaseListedness(model.getCaseListedness());
        if (Objects.nonNull(model.getCaseClassification()))
            initialOverlay.selectCaseClassification(model.getCaseClassification());
        if (Objects.nonNull(model.getCaseCausality()))
            initialOverlay.selectCaseCausality(model.getCaseCausality());
    }
}