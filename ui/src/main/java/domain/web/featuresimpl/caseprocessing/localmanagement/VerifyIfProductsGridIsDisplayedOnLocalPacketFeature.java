package domain.web.featuresimpl.caseprocessing.localmanagement;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyIfProductsGridIsDisplayedOnLocalPacketFeature implements Feature {

    private final boolean shouldBeDisplayed;

    public VerifyIfProductsGridIsDisplayedOnLocalPacketFeature(boolean shouldBeDisplayed) {
        this.shouldBeDisplayed = shouldBeDisplayed;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getLocalPacketView()
                .verifyIfLocalProductsGridIsDisplayed(shouldBeDisplayed);
    }
}
