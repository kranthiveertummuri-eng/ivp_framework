package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyRecordsNotGeneratedFeature implements Feature {

    public ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyRecordsNotGeneratedFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .clickOnRefreshButtonForScheduledCaseComparisonAndVerifyRecordsNotGenerated();
    }
}