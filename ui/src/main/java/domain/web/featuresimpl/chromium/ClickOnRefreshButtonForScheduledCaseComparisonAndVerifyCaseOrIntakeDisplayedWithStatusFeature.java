package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyCaseOrIntakeDisplayedWithStatusFeature implements Feature {

    private final String caseIntakeNumber;
    private final String status;

    public ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyCaseOrIntakeDisplayedWithStatusFeature(String caseIntakeNumber, String status) {
        this.caseIntakeNumber = caseIntakeNumber;
        this.status = status;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .clickOnRefreshButtonForScheduledCaseComparisonAndVerifyCaseOrIntakeDisplayedWithStatus(caseIntakeNumber, status);
    }
}