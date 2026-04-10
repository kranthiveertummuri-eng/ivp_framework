package domain.web.featuresimpl.chromium;

import data.models.caseintake.DosageComponentModel;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseprocessing.ICaseProcessingComponents;

import java.util.Objects;

public class VerifyDosageFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature implements Feature {

    private final DosageComponentModel dosageComponentModel;
    private final String subsectionName;

    public VerifyDosageFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(DosageComponentModel dosageComponentModel, String subsectionName) {
        this.dosageComponentModel = dosageComponentModel;
        this.subsectionName = subsectionName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        ICaseProcessingComponents caseIntakeComponents = UnifiedPageFactory.getCaseIntakeComponents();
        if (Objects.nonNull(dosageComponentModel.getStartDate())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.START_DATE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(), dosageComponentModel.getStartDate());
        }
        if (Objects.nonNull(dosageComponentModel.getDurationOfAdministration())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.DURATION_OF_DRUG_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(), dosageComponentModel.getDurationOfAdministration());
        }
        if (Objects.nonNull(dosageComponentModel.getDurationOfAdministrationUnit())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.DURATION_OF_DRUG_ADMINISTRATION_UNIT__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(), dosageComponentModel.getDurationOfAdministrationUnit());
        }
        if (Objects.nonNull(dosageComponentModel.getDosageText())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.DOSAGE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(), dosageComponentModel.getDosageText());
        }
        if (Objects.nonNull(dosageComponentModel.getDose())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.DOSE__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(), dosageComponentModel.getDose());
        }
        if (Objects.nonNull(dosageComponentModel.getDoseUnit())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.DOSE_UNIT__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(), dosageComponentModel.getDoseUnit());
        }
        if (Objects.nonNull(dosageComponentModel.getFrequency())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.FREQUENCY__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(), dosageComponentModel.getFrequency());
        }
        if (Objects.nonNull(dosageComponentModel.getRouteOfAdministration())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.ROUTE_OF_ADMINISTRATION__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(), dosageComponentModel.getRouteOfAdministration());
        }
        if (Objects.nonNull(dosageComponentModel.getRouteOfAdministrationEDQM())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.ROUTE_OF_ADMINISTRATION_EDQM__DRUG_VACCINE_COSMETIC__DOSAGE_INFORMATION.getLocalizedLabel(), dosageComponentModel.getRouteOfAdministrationEDQM());
        }
        if (Objects.nonNull(dosageComponentModel.getDoseNumber())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.DOSE_NUMBER__VACCINE__DOSAGE_INFORMATION.getLocalizedLabel(), dosageComponentModel.getDoseNumber());
        }
        if (Objects.nonNull(dosageComponentModel.getVaccinationSite())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.VACCINATION_SITE__VACCINE__DOSAGE_INFORMATION.getLocalizedLabel(), dosageComponentModel.getVaccinationSite());
        }
    }
}