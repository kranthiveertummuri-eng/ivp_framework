package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class SetCountryOfIncidenceOnIntakeFeature implements Feature {

    private final String countryOfIncidence;

    public SetCountryOfIncidenceOnIntakeFeature(String countryOfIncidence) {
        this.countryOfIncidence = countryOfIncidence;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCasePreocessingItemScreen()
                .clickOnEditButton();
        CaseIntakePageFactory.getIntakeCreationPage()
                .selectCountryOfIncidence(countryOfIncidence)
                .saveIntakeItemPage();
    }
}