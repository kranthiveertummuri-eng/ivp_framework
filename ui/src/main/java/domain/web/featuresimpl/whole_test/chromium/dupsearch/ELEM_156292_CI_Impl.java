package domain.web.featuresimpl.whole_test.chromium.dupsearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_156292_CI_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .verifyIfSimpleSearchCheckboxIsVisible(true)
                .verifyIfIncludeInvalidCasesCheckboxIsVisible(true)
                .verifyIfIncludeDeletedCasesCheckboxIsVisible(true)
                .verifyIfIncludeAllReferencesCheckboxIsVisible(true)
                .verifyThatAllReferencesCheckboxIsDisplayedBelowIncludeDeletedCasesCheckbox()
                .checkSimpleSearchCheckbox()
                .verifyThatCaseNumberFieldIsVisible();
    }
}