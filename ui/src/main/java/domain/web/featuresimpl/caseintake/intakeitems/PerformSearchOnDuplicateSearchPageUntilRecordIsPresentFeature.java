package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class PerformSearchOnDuplicateSearchPageUntilRecordIsPresentFeature implements Feature {

    private String record;

    public PerformSearchOnDuplicateSearchPageUntilRecordIsPresentFeature(String record) {
        this.record = record;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .clickOnSearchButtonUntilCaseIsPresent(record);
    }
}