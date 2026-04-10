package domain.web.featuresimpl.whole_test.actinium;

import com.github.javafaker.Faker;
import data.picklists.Gender;
import data.picklists.RaceSnowflake;
import data.picklists.YesNoUnknownNotApplicable;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.JavaScriptFunction;

import java.beans.JavaBean;
import java.util.List;

import static data.constans.UIStrings.CLICK_TO_VIEW;
import static utils.JavaScriptFunction.waitForHTML;
import static utils.TimeUtils.waitABit;

public class VerifyRaceDetailsForParentAndPatient_Impl implements Feature {

    private final List<String> patientRacesCreate = List.of(RaceSnowflake.CAUCASIAN.getLabelLocalized());
    private final List<String> patientRacesUpdate = List.of(RaceSnowflake.CAUCASIAN.getLabelLocalized(),RaceSnowflake.BLACK.getLabelLocalized());
    private final List<String> parentRacesCreate = List.of(RaceSnowflake.ASIAN.getLabelLocalized());
    private final List<String> parentRacesUpdate = List.of(RaceSnowflake.ASIAN.getLabelLocalized(),RaceSnowflake.AFRICAN_AMERICAN.getLabelLocalized());

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        // patient
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewPatient()
                .verifyThatRaceFieldIsPresent()
                .setRace(patientRacesCreate)
                .clickSaveButton();

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnPatientInGrid(CLICK_TO_VIEW)
                .verifyRace(patientRacesCreate)
                .clickOnEditButtonFullView()
                .setRace(patientRacesUpdate)
                .clickSaveButton();

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnPatientInGrid(CLICK_TO_VIEW)
                .verifyRace(patientRacesUpdate);

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();

        // parent
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewParent()
                .verifyThatRaceFieldIsPresent()
                .setRace(parentRacesCreate)
                .clickSave();

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnParentInGrid(CLICK_TO_VIEW)
                .verifyRace(parentRacesCreate)
                .clickOnEditButtonFullView()
                .setRace(parentRacesUpdate)
                .clickSave();

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnParentInGrid(CLICK_TO_VIEW)
                .verifyRace(parentRacesUpdate);
    }
}