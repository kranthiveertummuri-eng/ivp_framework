package domain.web.featuresimpl.caseintake.differencereport;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyThatPdfDifferenceReportIsDisplayedFeature implements Feature {


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseComparisonPage()
                .verifyThatPdfDifferenceReportIsDisplayed();
    }
}