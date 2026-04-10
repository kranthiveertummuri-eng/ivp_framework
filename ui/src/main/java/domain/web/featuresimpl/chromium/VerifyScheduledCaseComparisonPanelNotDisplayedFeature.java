package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyScheduledCaseComparisonPanelNotDisplayedFeature implements Feature {

    public VerifyScheduledCaseComparisonPanelNotDisplayedFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .verifyScheduledCaseComparisonPanelNotDisplayed();
    }
}