package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyConfidenceScoresAreHigherThanOnDCDEScreenFeature implements Feature {

    private final double confidenceScore;

    public VerifyConfidenceScoresAreHigherThanOnDCDEScreenFeature(double confidenceScore) {
        this.confidenceScore = confidenceScore;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .verifyConfidenceScoresAreHigherThanOnDCDEScreen(confidenceScore);
    }
}