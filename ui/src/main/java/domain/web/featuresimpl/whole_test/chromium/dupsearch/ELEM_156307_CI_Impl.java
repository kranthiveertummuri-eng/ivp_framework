package domain.web.featuresimpl.whole_test.chromium.dupsearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_156307_CI_Impl implements Feature {

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .verifyIfSearchResultsIsExpanded(false)
                .clickHotkeyToExpandCollapseSearchResults()
                .verifyIfSearchResultsIsExpanded(true)
                .clickHotkeyToExpandCollapseSearchResults()
                .verifyIfSearchResultsIsExpanded(false);
    }
}