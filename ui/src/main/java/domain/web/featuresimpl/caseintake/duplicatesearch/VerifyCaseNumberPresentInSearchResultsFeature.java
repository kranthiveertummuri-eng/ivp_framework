package domain.web.featuresimpl.caseintake.duplicatesearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyCaseNumberPresentInSearchResultsFeature implements Feature {

    private final String caseNumber;

    public VerifyCaseNumberPresentInSearchResultsFeature(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .verifyCaseNumberInSearchResults(caseNumber);
    }
}