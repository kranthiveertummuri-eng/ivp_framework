package domain.web.featuresimpl.caseintake.duplicatesearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyTimeoutErrorNotDisplayedFeature implements Feature {

    public VerifyTimeoutErrorNotDisplayedFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .verifyTimeoutErrorNotDisplayed();
    }
}