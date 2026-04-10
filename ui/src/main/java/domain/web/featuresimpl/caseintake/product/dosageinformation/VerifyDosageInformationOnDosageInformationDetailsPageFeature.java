package domain.web.featuresimpl.caseintake.product.dosageinformation;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProdDosageFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.DosageComponentModel;

import java.util.Objects;

public class VerifyDosageInformationOnDosageInformationDetailsPageFeature implements Feature {

    private final DosageComponentModel dosageModel;

    public VerifyDosageInformationOnDosageInformationDetailsPageFeature(DosageComponentModel dosageModel) {
        this.dosageModel = dosageModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IProdDosageFullView prodDosageFullView = UnifiedPageFactory.getProdDosageFullViewPage();
        if (Objects.nonNull(dosageModel.getStartDate())) {
            UnifiedPageFactory.getProductFullView()
                    .clickOnDosageInformationInGrid(dosageModel.getStartDate());
        } else {
            UnifiedPageFactory.getProductFullView()
                    .clickOnDosageInformationInGrid(UIStrings.CLICK_TO_VIEW);
        }
        if (Objects.nonNull(dosageModel.getStartDate())) {
            prodDosageFullView.verifyStartDate(dosageModel.getStartDate());
        }
        if (Objects.nonNull(dosageModel.getEndDate())) {
            prodDosageFullView.verifyEndDate(dosageModel.getEndDate());
        }
        if(Objects.nonNull(dosageModel.getDurationOfAdministration())){
            prodDosageFullView.verifyDurationDrugAdministration(dosageModel.getDurationOfAdministration());
        }
        if(Objects.nonNull(dosageModel.getDurationOfAdministrationUnit())){
            prodDosageFullView.verifyDurationDrugAdministrationUnit(dosageModel.getDurationOfAdministrationUnit());
        }
        if(Objects.nonNull(dosageModel.getDosageText())){
            prodDosageFullView.verifyDosage(dosageModel.getDosageText());
        }
        if(Objects.nonNull(dosageModel.getDose())){
            prodDosageFullView.verifyDose(dosageModel.getDose());
        }
        if(Objects.nonNull(dosageModel.getDoseUnit())){
            prodDosageFullView.verifyDoseUnit(dosageModel.getDoseUnit());
        }
        if(Objects.nonNull(dosageModel.getFrequency())){
            prodDosageFullView.verifyFrequency(dosageModel.getFrequency());
        }
        if(Objects.nonNull(dosageModel.getRouteOfAdministration())){
            prodDosageFullView.verifyRouteAdministration(dosageModel.getRouteOfAdministration());
        }
        if(Objects.nonNull(dosageModel.getRouteOfAdministrationEDQM())){
            prodDosageFullView.verifyRouteAdministrationEDQM(dosageModel.getRouteOfAdministrationEDQM());
        }
        if(Objects.nonNull(dosageModel.getParentRouteOfAdministration())){
            prodDosageFullView.verifyParentRoute(dosageModel.getParentRouteOfAdministration());
        }
        if(Objects.nonNull(dosageModel.getDoseSequence())){
            prodDosageFullView.verifyDoseSequence(dosageModel.getDoseSequence());
        }
        if(Objects.nonNull(dosageModel.getHomeInfusion())){
            prodDosageFullView.verifyHomeInfusion(dosageModel.getHomeInfusion());
        }
        if(Objects.nonNull(dosageModel.getDoseNumber())){
            prodDosageFullView.verifyDoseNumber(dosageModel.getDoseNumber());
        }
        if(Objects.nonNull(dosageModel.getVaccinationSite())){
            prodDosageFullView.verifyVaccinationSite(dosageModel.getVaccinationSite());
        }
        if(Objects.nonNull(dosageModel.getCycleSeries())){
            prodDosageFullView.verifyCycleSeries(dosageModel.getCycleSeries());
        }
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }

}
