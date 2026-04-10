package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyProductCountInCpdBrowserFeature implements Feature {

    private final int expectedCount;

    public VerifyProductCountInCpdBrowserFeature(int expectedCount) {
        this.expectedCount = expectedCount;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCPDBrowserOverlay()
                .verifyRecordsCountUnderResultSection(expectedCount);
    }

}
