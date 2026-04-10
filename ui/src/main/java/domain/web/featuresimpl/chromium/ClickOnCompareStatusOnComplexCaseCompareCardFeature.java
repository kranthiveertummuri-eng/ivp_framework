package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class ClickOnCompareStatusOnComplexCaseCompareCardFeature implements Feature {

    private final String caseNumber;

    public ClickOnCompareStatusOnComplexCaseCompareCardFeature(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .clickOnCompareStatusOnScheduledCaseComparisonCard(caseNumber);
    }
}