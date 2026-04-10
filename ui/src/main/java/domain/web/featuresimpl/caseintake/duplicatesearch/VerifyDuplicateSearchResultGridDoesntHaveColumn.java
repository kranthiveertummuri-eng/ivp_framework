package domain.web.featuresimpl.caseintake.duplicatesearch;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyDuplicateSearchResultGridDoesntHaveColumn  implements Feature {
    private final List<String> gridColumns;

    public VerifyDuplicateSearchResultGridDoesntHaveColumn(List<String> gridColumns) {
        this.gridColumns = gridColumns;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        gridColumns.forEach((value) ->UnifiedPageFactory.getDuplicateSearchPage()
                .verifyDuplicateSearchResultGridDoesntHaveColumn(value));
    }
}