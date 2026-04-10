package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnAlertOKButtonAndVerifyDuplicateSearchDisplayedFeature implements Feature {

    public ClickOnAlertOKButtonAndVerifyDuplicateSearchDisplayedFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .clickOnAlertOKButtonAndVerifyDuplicateSearchDisplayed();
    }
}