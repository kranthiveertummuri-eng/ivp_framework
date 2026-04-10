package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.SubstanceComponentModel;
import data.picklists.StrengthUnitSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.ISubstanceInformationEditPage;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifySubstanceSectionEditFunctionalityFeature extends IntakeRecordBaseFeature implements Feature {

    private final SubstanceComponentModel substanceComponentModel;
    private final String oldName;

    public VerifySubstanceSectionEditFunctionalityFeature(String oldName, SubstanceComponentModel substanceComponentModel) {
        this.substanceComponentModel = substanceComponentModel;
        this.oldName = oldName;

    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        List<String> strengthUnitValues = StrengthUnitSnowflake.getAllValues();
        ISubstanceInformationEditPage iSubstanceInformationEditPage = UnifiedPageFactory.getPatientProductHistoryFullView().clickSubstanceEditIcon(oldName);
        iSubstanceInformationEditPage
                .verifySubstanceNameMaxLength("250")
                .verifySubstanceTermIdVersionMaxLength("10")
                .verifySubstanceTermIdMaxLength("100")
                .verifyStrengthNumericField()
                .verifyStrengthUnitValues(strengthUnitValues)
                .enterSubstanceName(substanceComponentModel.getSubstanceName())
                .enterSubstanceStrength(substanceComponentModel.getStrength())
                .enterSubstanceStrengthUnit(substanceComponentModel.getStrengthUnit())
                .enterSubstanceTermId(substanceComponentModel.getSubstanceTermID())
                .enterSubstanceTermIdVersion(substanceComponentModel.getSubstanceTermIDVersion())
                .clickOnSustanceSaveButton();
    }
}