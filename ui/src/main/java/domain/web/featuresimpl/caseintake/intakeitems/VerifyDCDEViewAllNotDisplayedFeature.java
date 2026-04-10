package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyDCDEViewAllNotDisplayedFeature implements Feature {

    public VerifyDCDEViewAllNotDisplayedFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .verifyDCDEViewAllNotDisplayed();
    }
}