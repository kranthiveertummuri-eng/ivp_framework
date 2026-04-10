package domain.web.featuresimpl.caseintake.intakeitems;

import data.enums.caseintake.ItemsCategory;
import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.components.caseintake.ICaseOverviewComponent;
import domain.web.pageobjects.pages.caseintake.intakeitemrecordpage.IIntakeItemRecordPage;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;

import java.util.Objects;

public class VerifyIntakeCaseOverviewFieldsFeature extends IntakeRecordBaseFeature implements Feature {

    private final InboxComponentModel model;
    private final CaseComponentModel caseOverviewModel;
    private IIntakeItemRecordPage page;
    private ICaseOverviewComponent caseOverviewComponent;

    public VerifyIntakeCaseOverviewFieldsFeature(InboxComponentModel model, CaseComponentModel caseOverviewModel) {
        this.model = model;
        this.caseOverviewModel = caseOverviewModel;
    }

    @Override
    public void init() {
        page = openIntakeItemRecordPage(ItemsCategory.GENERAL, model);
    }

    @Override
    public void execute() {
        caseOverviewComponent = page.getCaseOverviewComponent().edit();
        if (Objects.nonNull(caseOverviewModel.getInvalidCaseDescription()))
            caseOverviewComponent.verifyInvalidCaseDescriptionFilled(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCountryOfIncidence()))
            caseOverviewComponent.verifyCountryOfIncidenceFilled(caseOverviewModel.getCountryOfIncidence());
        if (Objects.nonNull(caseOverviewModel.getCaseType()))
            caseOverviewComponent.verifyCaseTypeFilled(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCaseValidity()))
            caseOverviewComponent.verifyCaseValidityFilled(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getMedicallyConfirmed()))
            caseOverviewComponent.verifyMedicallyCondirmedFilled(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCaseCategory()))
            caseOverviewComponent.verifyCaseCategoryFilled(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCaseCausality()))
            caseOverviewComponent.verifyCaseCausalityFilled(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getCaseListedness()))
            caseOverviewComponent.verifyCaseListedness(caseOverviewModel);
        if (Objects.nonNull(caseOverviewModel.getMedicallySignificant())) {
            caseOverviewComponent.verifyMedicallySignificantCheckbox(caseOverviewModel.getMedicallySignificant());
        }
        if (Objects.nonNull(caseOverviewModel.getCaseSerious())) {
            caseOverviewComponent.verifyCaseSeriousCheckbox(caseOverviewModel.getCaseSerious());
        }
        if (Objects.nonNull(caseOverviewModel.getOtherSerious())) {
            caseOverviewComponent.verifyOtherSeriousCheckbox(caseOverviewModel.getOtherSerious());
        }
        if (Objects.nonNull(caseOverviewModel.getRequiringIntervention())) {
            caseOverviewComponent.verifyInterventionRequiredCheckbox(caseOverviewModel.getRequiringIntervention());
        }
        if (Objects.nonNull(caseOverviewModel.getCausedProlongedHospitalization())) {
            caseOverviewComponent.verifyHospitalizationCheckbox(caseOverviewModel.getCausedProlongedHospitalization());
        }
        if (Objects.nonNull(caseOverviewModel.getLifeThreatening())) {
            caseOverviewComponent.verifyLifeThreateningCheckbox(caseOverviewModel.getLifeThreatening());
        }
        if (Objects.nonNull(caseOverviewModel.getResultsInDeath())) {
            caseOverviewComponent.verifyDeathRequiredCheckbox(caseOverviewModel.getResultsInDeath());
        }
        if (Objects.nonNull(caseOverviewModel.getDisablingIncapacitating())) {
            caseOverviewComponent.verifyDisablingCheckbox(caseOverviewModel.getDisablingIncapacitating());
        }
        if (Objects.nonNull(caseOverviewModel.getCongenitalAnomalyBirthDefect())) {
            caseOverviewComponent.verifyCongenitalAnomalyCheckbox(caseOverviewModel.getCongenitalAnomalyBirthDefect());
        }
        if (Objects.nonNull(caseOverviewModel.getManufacturerReceiptDate())) {
            caseOverviewComponent.verifyManufacturerReceiptDate(caseOverviewModel);
        }
        caseOverviewComponent.cancel();
    }
}