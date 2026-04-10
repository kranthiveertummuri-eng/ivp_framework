package domain.web.featuresimpl.caseintake.duplicatesearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyCaseNumberNotPresentInSearchResultsFeature implements Feature {

    private final String caseNumber;

    public VerifyCaseNumberNotPresentInSearchResultsFeature(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .verifyCaseNotDisplayedInSearchResults(caseNumber);
    }
}