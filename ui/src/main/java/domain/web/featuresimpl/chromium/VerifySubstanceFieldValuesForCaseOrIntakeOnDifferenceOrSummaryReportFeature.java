package domain.web.featuresimpl.chromium;

import data.models.caseintake.SubstanceComponentModel;
import data.picklists.Section;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseprocessing.ICaseProcessingComponents;

import java.util.Objects;

public class VerifySubstanceFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature implements Feature {

    private final SubstanceComponentModel substanceComponentModel;
    private final String subsectionName;

    public VerifySubstanceFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(SubstanceComponentModel substanceComponentModel, String subsectionName) {
        this.substanceComponentModel = substanceComponentModel;
        this.subsectionName = subsectionName;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        ICaseProcessingComponents caseIntakeComponents = UnifiedPageFactory.getCaseIntakeComponents();
        if (Objects.nonNull(substanceComponentModel.getSubstanceName())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.SUBSTANCE_NAME__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(), substanceComponentModel.getSubstanceName());
        }
        if (Objects.nonNull(substanceComponentModel.getStrength())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.STRENGTH__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(), substanceComponentModel.getStrength());
        }
        if (Objects.nonNull(substanceComponentModel.getStrengthUnit())) {
            caseIntakeComponents.verifyThatFieldUnderSubsectionOfDifferenceReportHasTextEqualTo(Section.PRODUCT.getValue(), subsectionName, UiSheetLabelsFromSnowflake_M_Z.STRENGTH_UNIT__DRUG_VACCINE_COSMETIC__SUBSTANCE_INFORMATION.getLocalizedLabel(), substanceComponentModel.getStrengthUnit());
        }
    }
}