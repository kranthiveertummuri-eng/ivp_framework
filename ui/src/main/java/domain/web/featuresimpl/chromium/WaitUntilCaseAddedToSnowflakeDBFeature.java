package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class WaitUntilCaseAddedToSnowflakeDBFeature implements Feature {

    private final String caseNumber;

    public WaitUntilCaseAddedToSnowflakeDBFeature(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getDuplicateSearchPage()
                .waitUntilCaseAddedToSnowflakeDB(caseNumber);
    }
}