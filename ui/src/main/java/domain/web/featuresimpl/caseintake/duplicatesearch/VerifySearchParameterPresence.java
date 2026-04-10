package domain.web.featuresimpl.caseintake.duplicatesearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifySearchParameterPresence implements Feature {
    private final Boolean isDisplayed;

    public VerifySearchParameterPresence(Boolean isDisplayed){
        this.isDisplayed = isDisplayed;
    }


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .verifySearchParametersGridPresence(isDisplayed);
    }
}