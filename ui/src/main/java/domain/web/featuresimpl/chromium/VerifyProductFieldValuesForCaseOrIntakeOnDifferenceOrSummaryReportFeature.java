package domain.web.featuresimpl.chromium;

import data.models.caseintake.ProductComponentModel;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseprocessing.ICaseProcessingComponents;

import java.util.Objects;

public class VerifyProductFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature implements Feature {

    private final ProductComponentModel productComponentModel;
    private final String subsectionName;

    public VerifyProductFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(ProductComponentModel productComponentModel, String subsectionName) {
        this.productComponentModel = productComponentModel;
        this.subsectionName = subsectionName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        ICaseProcessingComponents caseIntakeComponents = UnifiedPageFactory.getCaseIntakeComponents();
        if (Objects.nonNull(productComponentModel.getCompoundedProduct())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_A_C.COMPOUNDED_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getCompoundedProduct().toString());
        }
        if (Objects.nonNull(productComponentModel.getOtcProduct())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.OTC_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getOtcProduct().toString());
        }
        if (Objects.nonNull(productComponentModel.getGenericProduct())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.GENERIC_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getGenericProduct().toString());
        }
        if (Objects.nonNull(productComponentModel.getBiosimilarProduct())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_A_C.BIOSIMILAR_PRODUCT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getBiosimilarProduct().toString());
        }
        if (Objects.nonNull(productComponentModel.getInteraction())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.INTERACTION__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getInteraction());
        }
        if (Objects.nonNull(productComponentModel.getContraindicated())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_A_C.CONTRAINDICATED__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getContraindicated());
        }
        if (Objects.nonNull(productComponentModel.getDrugNotAdministered())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.DRUG_NOT_ADMINISTERED__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getDrugNotAdministered().toString());
        }
        if (Objects.nonNull(productComponentModel.getActionTaken())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_A_C.ACTION_TAKEN__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getActionTaken());
        }
        if (Objects.nonNull(productComponentModel.getMedicationError())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.MEDICATION_ERROR__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getMedicationError().toString());
        }
        if (Objects.nonNull(productComponentModel.getOffLabelUse())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.OFF_LABEL_USE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getOffLabelUse().toString());
        }
        if (Objects.nonNull(productComponentModel.getMisuse())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.MISUSE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getMisuse().toString());
        }
        if (Objects.nonNull(productComponentModel.getAbuse())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_A_C.ABUSE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getAbuse().toString());
        }
        if (Objects.nonNull(productComponentModel.getOverdose())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.OVERDOSE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getOverdose().toString());
        }
        if (Objects.nonNull(productComponentModel.getOccupationalExposure())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.OCCUPATIONAL_EXPOSURE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getOccupationalExposure().toString());
        }
        if (Objects.nonNull(productComponentModel.getCounterfeit())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_A_C.COUNTERFEIT__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getCounterfeit().toString());
        }
        if (Objects.nonNull(productComponentModel.getDrugTakenBeyondExpiryDate())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.DRUG_TAKEN_BEYOND_EXPIRY_DATE__DRUG_VACCINE_COSMETIC__PRODUCT_INFORMATION.getLocalizedLabel(), productComponentModel.getDrugTakenBeyondExpiryDate().toString());
        }
        if (Objects.nonNull(productComponentModel.getCumulativeDose())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_A_C.CUMULATIVE_DOSE_TO_FIRST_EVENT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), productComponentModel.getCumulativeDose());
        }
        if (Objects.nonNull(productComponentModel.getCumulativeDoseUnit())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_A_C.CUMULATIVE_DOSE_TO_FIRST_EVENT_UNIT__DRUG_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), productComponentModel.getCumulativeDoseUnit());
        }
        if (Objects.nonNull(productComponentModel.getGestationPeriod())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.GESTATION_PERIOD_AT_EXPOSURE__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), productComponentModel.getGestationPeriod());
        }
        if (Objects.nonNull(productComponentModel.getGestationPeriodUnit())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_D_L.GESTATION_PERIOD_AT_EXPOSURE_UNIT__DRUG_DEVICE_VACCINE_COSMETIC__PRODUCT_ADMINISTRATION.getLocalizedLabel(), productComponentModel.getGestationPeriodUnit());
        }
        if (Objects.nonNull(productComponentModel.getExposureViaSemenDrugTakenByFather())) {
            caseIntakeComponents.verifyThatTwoLinedFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, "Exposure via Semen/Drug taken by ", "Father", 1, productComponentModel.getExposureViaSemenDrugTakenByFather().toString());
        }
        if (Objects.nonNull(productComponentModel.getTimeBetweenFirstDose())) {
            caseIntakeComponents.verifyThatTwoLinedFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, "Time between First Dose / Primary ", "Event", 1, productComponentModel.getTimeBetweenFirstDose());
        }
        if (Objects.nonNull(productComponentModel.getTimeBetweenFirstDoseUnit())) {
            caseIntakeComponents.verifyThatTwoLinedFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, "Time between First Dose / Primary ", "Event [Unit]", 1, productComponentModel.getTimeBetweenFirstDoseUnit());
        }
        if (Objects.nonNull(productComponentModel.getTimeBetweenLastDose())) {
            caseIntakeComponents.verifyThatTwoLinedFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, "Time between Last Dose / Primary ", "Event", 1, productComponentModel.getTimeBetweenLastDose());
        }
        if (Objects.nonNull(productComponentModel.getTimeBetweenLastDoseUnit())) {
            caseIntakeComponents.verifyThatTwoLinedFieldUnderSubSectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, "Time between Last Dose / Primary ", "Event [Unit]", 1, productComponentModel.getTimeBetweenLastDoseUnit());
        }
    }
}