package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyProductsCountInGridFeature implements Feature {
    private final int count;

    public VerifyProductsCountInGridFeature(int expectedCount) {
        this.count = expectedCount;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage().verifyProductsCount(count);
    }
}
