package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyCaseDisplayedOnDuplicateSearchFeature implements Feature {

    private final String caseNumber;

    public VerifyCaseDisplayedOnDuplicateSearchFeature(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage().verifyCaseNumberInSearchResults(caseNumber);
    }
}