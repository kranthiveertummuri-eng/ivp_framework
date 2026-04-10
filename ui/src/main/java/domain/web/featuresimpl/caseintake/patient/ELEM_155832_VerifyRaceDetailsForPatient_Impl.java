package domain.web.featuresimpl.caseintake.patient;

import com.github.javafaker.Faker;
import data.picklists.Gender;
import data.picklists.RaceSnowflake;
import data.picklists.YesNoUnknownNotApplicable;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class ELEM_155832_VerifyRaceDetailsForPatient_Impl implements Feature {

    private final String initials = "JD";
    private final String firstName = Faker.instance().name().firstName();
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
                .clickNewPatient()
                .setInitial(initials)
                .setFirstName(firstName)
                .selectGender(gender)
                .selectPregnant(pregnant)
                .setRace(racesCreate)
                .verifyThatRaceFieldIsPresent()
                .clickSaveButton();

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnPatientInGrid(initials)
                .verifyRace(racesCreate)
                .clickOnEditButtonFullView()
                .setRace(racesUpdate)
                .clickSaveButton();

        UnifiedPageFactory.getPatientFullViewPage()
                .verifyRace(racesUpdate);

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}