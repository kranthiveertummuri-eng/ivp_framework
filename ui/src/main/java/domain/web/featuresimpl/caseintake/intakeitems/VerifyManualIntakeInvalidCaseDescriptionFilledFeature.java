package domain.web.featuresimpl.caseintake.intakeitems;

import data.picklists.CaseValidity;
import data.picklists.InvalidJustificationSnowflake;
import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.overlays.caseintake.itemoverlay.InitialFollowUpOverlay;
import domain.web.pageobjects.pages.caseintake.inboxitems.IInboxItemsPage;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IntakeItemRecordPage;
import domain.web.pageobjects.pages.caseintake.intakemanualcreation.IntakeManualCreationPage;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.CaseOverviewModelProvider;
import data.dto.CaseValidityVerificationDto;
import data.models.caseintake.InitialFollowUpComponentModel;

import java.util.List;
import java.util.Objects;

import static utils.JavaScriptFunction.waitForHTML;

public class VerifyManualIntakeInvalidCaseDescriptionFilledFeature extends IntakeRecordBaseFeature implements Feature {

    private IInboxItemsPage page;
    private InitialFollowUpComponentModel currentInitialFollowUpModel;
    private ICaseOverviewComponent caseOverview;

    private List<CaseComponentModel> modelsList;

    public VerifyManualIntakeInvalidCaseDescriptionFilledFeature(InitialFollowUpComponentModel currentInitialFollowUpModel, List<CaseComponentModel> modelsList) {
        this.currentInitialFollowUpModel = currentInitialFollowUpModel;
        this.modelsList = modelsList;
    }

    public VerifyManualIntakeInvalidCaseDescriptionFilledFeature() {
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

        caseOverview = new IntakeItemRecordPage().getCaseOverviewComponent();
        fillCaseOverview(CaseOverviewModelProvider.getDescriptionFilledModel(), caseOverview);
        verifyCaseOverviewFields(CaseOverviewModelProvider.getDescriptionFilledModel(), caseOverview);

        modelsList.forEach(model -> {
            waitForHTML();
            fillCaseOverview(model, caseOverview);
            verifyCaseOverviewIsEnabled(model, caseOverview);
        });
    }

    protected void fillInitialFields(InitialFollowUpComponentModel model) {
        if (Objects.nonNull(model.getLocalReceiptDate()))
            new InitialFollowUpOverlay().fillLocalReceiptDate(model.getLocalReceiptDate());
        if (Objects.nonNull(model.getCentralReceiptDate()))
            new InitialFollowUpOverlay().fillCentralReceiptDate(model.getCentralReceiptDate());
        if (Objects.nonNull(model.getManufacturerReceiptDate()))
            new InitialFollowUpOverlay().fillManufacturerReceiptDate(model.getManufacturerReceiptDate());
    }

    protected void fillCaseOverview(CaseComponentModel caseOverviewModel, ICaseOverviewComponent caseOverview) {
        caseOverview.edit();
        if (Objects.nonNull(caseOverviewModel.getCaseValidity()))
            caseOverview.selectCaseValidity(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getInvalidJustification()))
            caseOverview.fillInvalidJustificationReason(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getInvalidCaseDescription()))
            caseOverview.fillInvalidCaseDescription(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getLocalReceiptDate()))
            caseOverview.fillLocalReceiptDate(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCentralReceiptDate()))
            caseOverview.fillCentralReceiptDate(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCountryOfIncidence()))
            caseOverview.fillCountryOfIncidence(caseOverviewModel.getCountryOfIncidence());
        if (Objects.nonNull(caseOverviewModel.getCaseType()))
            caseOverview.chooseCaseType(caseOverviewModel.getCaseType().getLabelLocalized());
        if (Objects.nonNull(caseOverviewModel.getCaseCategory()))
            caseOverview.chooseCaseCategory(caseOverviewModel.getCaseCategory());
    }

    protected CaseValidityVerificationDto getExpectedVerifyResult(CaseComponentModel caseOverviewModel) {
        if (caseOverviewModel.getCaseValidity().equals(CaseValidity.INVALID_CASE) && caseOverviewModel.getInvalidJustification().equals(InvalidJustificationSnowflake.OTHER)) {
            return new CaseValidityVerificationDto(true, true);
        }
        if (caseOverviewModel.getCaseValidity().equals(CaseValidity.INVALID_CASE) && !caseOverviewModel.getInvalidJustification().equals(InvalidJustificationSnowflake.OTHER)) {
            return new CaseValidityVerificationDto(true, false);
        } else {
            return new CaseValidityVerificationDto(false, false);
        }
    }

    protected void verifyCaseOverviewIsEnabled(CaseComponentModel caseOverviewModel, ICaseOverviewComponent caseOverview) {
        caseOverview.verifyInvalidJustificationEnabled(getExpectedVerifyResult(caseOverviewModel).isJustificationEnabled());
        caseOverview.verifyInvalidCaseDescriptionEnabled(getExpectedVerifyResult(caseOverviewModel).isDescriptionEnabled());
        caseOverview.save();
        waitForHTML();
    }

    private void verifyCaseOverviewFields(CaseComponentModel caseOverviewModel, ICaseOverviewComponent caseOverview) {
        if (Objects.nonNull(caseOverviewModel.getInvalidCaseDescription()))
            caseOverview.verifyInvalidCaseDescriptionFilled(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCountryOfIncidence()))
            caseOverview.verifyCountryOfIncidenceFilled(caseOverviewModel.getCountryOfIncidence());
        if (Objects.nonNull(caseOverviewModel.getCaseType()))
            caseOverview.verifyCaseTypeFilled(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCaseCategory()))
            caseOverview.verifyCaseCategoryFilled(caseOverviewModel);
        caseOverview.cancel();
    }
}