package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.SubstanceComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.components.caseintake.itemcomponents.ISubstanceInformationComponent;

import java.util.Objects;

public class VerifySubstanceInGridFeature extends IntakeRecordBaseFeature implements Feature {

    private final SubstanceComponentModel substanceComponentModel;

    public VerifySubstanceInGridFeature(SubstanceComponentModel substanceComponentModel) {
        this.substanceComponentModel = substanceComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IProductFullView productFullView = UnifiedPageFactory.getProductFullView();
        if (Objects.nonNull(substanceComponentModel.getSubstanceName())) {
            productFullView.verifyThatSubstanceInformationGridContainsItem(substanceComponentModel.getSubstanceName());
        }
        if (Objects.nonNull(substanceComponentModel.getStrength())) {
            productFullView.verifySubstanceStrength(substanceComponentModel.getSubstanceName(), substanceComponentModel.getStrength());
        }
        if (Objects.nonNull(substanceComponentModel.getStrengthUnit())) {
            productFullView.verifySubstanceStrengthUnit(substanceComponentModel.getSubstanceName(), substanceComponentModel.getStrengthUnit());
        }
        if (Objects.nonNull(substanceComponentModel.getSubstanceTermID())) {
            productFullView.verifySubstanceTermID(substanceComponentModel.getSubstanceName(), substanceComponentModel.getSubstanceTermID());
        }
        if (Objects.nonNull(substanceComponentModel.getSubstanceTermIDVersion())) {
            productFullView.verifySubstanceTermIDVersion(substanceComponentModel.getSubstanceName(), substanceComponentModel.getSubstanceTermIDVersion());
        }
    }
}