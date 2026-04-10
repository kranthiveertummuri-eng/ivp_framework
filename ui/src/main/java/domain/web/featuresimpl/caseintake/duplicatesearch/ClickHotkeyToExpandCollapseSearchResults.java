package domain.web.featuresimpl.caseintake.duplicatesearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ClickHotkeyToExpandCollapseSearchResults implements Feature {

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .clickHotkeyToExpandCollapseSearchResults();
    }
}