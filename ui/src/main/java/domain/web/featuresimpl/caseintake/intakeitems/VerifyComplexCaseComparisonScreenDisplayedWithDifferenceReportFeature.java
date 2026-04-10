package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyComplexCaseComparisonScreenDisplayedWithDifferenceReportFeature implements Feature {

    public VerifyComplexCaseComparisonScreenDisplayedWithDifferenceReportFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .verifyComplexCaseComparisonScreenDisplayedWithDifferenceReport();
    }
}