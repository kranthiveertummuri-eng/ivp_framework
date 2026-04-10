package domain.web.featuresimpl.caseintake.duplicatesearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class CheckIncludeAllReferencesAndVerifyDisplayedMessageFeature implements Feature {

    public CheckIncludeAllReferencesAndVerifyDisplayedMessageFeature() {
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .checkIncludeAllReferencesCheckboxAndVerifyMessageDisplayed();
    }
}