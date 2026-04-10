package domain.web.featuresimpl.caseintake.duplicatesearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class UncheckIncludeAllReferencesAndVerifyDisplayedMessageFeature implements Feature {

    public UncheckIncludeAllReferencesAndVerifyDisplayedMessageFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .unCheckIncludeAllReferencesCheckboxAndVerifyMessageNotDisplayed();
    }
}