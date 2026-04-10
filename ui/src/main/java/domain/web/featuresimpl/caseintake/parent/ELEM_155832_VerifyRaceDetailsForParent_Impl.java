package domain.web.featuresimpl.caseintake.parent;

import data.picklists.Gender;
import data.picklists.RaceSnowflake;
import data.picklists.YesNoUnknownNotApplicable;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;


public class ELEM_155832_VerifyRaceDetailsForParent_Impl implements Feature {

    private final String initials = "JD";
    private final String gender = Gender.FEMALE.getText();
    private final String pregnant = YesNoUnknownNotApplicable.NO.getText();
    private final List<String> racesCreate = List.of(RaceSnowflake.ASIAN.getLabelLocalized(),
            RaceSnowflake.AMERICAN_INDIAN_OR_ALASKA_NATIVE.getLabelLocalized());
    private final List<String> racesUpdate = List.of(RaceSnowflake.ASIAN.getLabelLocalized(),
            RaceSnowflake.AMERICAN_INDIAN_OR_ALASKA_NATIVE.getLabelLocalized(),
            RaceSnowflake.CAUCASIAN.getLabelLocalized());

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewParent()
                .setInitial(initials)
                .selectGender(gender)
                .selectPregnant(pregnant)
                .setRace(racesCreate)
                .verifyThatRaceFieldIsPresent()
                .clickSave();

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnParentInGrid(initials)
                .verifyRace(racesCreate)
                .clickOnEditButtonFullView()
                .setRace(racesUpdate)
                .clickSave();

        UnifiedPageFactory.getParentFullViewPage()
                .verifyRace(racesUpdate);

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}
