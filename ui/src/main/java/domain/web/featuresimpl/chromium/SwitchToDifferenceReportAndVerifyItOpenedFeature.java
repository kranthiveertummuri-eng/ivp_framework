package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class SwitchToDifferenceReportAndVerifyItOpenedFeature implements Feature {

    public SwitchToDifferenceReportAndVerifyItOpenedFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .clickOnPreviewDifferencesButton()
                .verifyDifferenceReport();
    }
}