package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnAlertOKButtonAndVerifyCaseScreenDisplayedFeature implements Feature {

    public ClickOnAlertOKButtonAndVerifyCaseScreenDisplayedFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .clickOnAlertOKButton();
        CaseIntakePageFactory.getCasePreocessingItemScreen()
                .verifyCaseScreenDisplayed();
    }
}