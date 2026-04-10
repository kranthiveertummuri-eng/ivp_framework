package domain.web.featuresimpl.caseintake.parent;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;


public class NavigateToParentDetailsAndVerifyProductHistoryEncodingFeature implements Feature {
    private final String parentInitials;
    private final String productNameAsReported;
    private final Boolean shouldBeEncoded;

    public NavigateToParentDetailsAndVerifyProductHistoryEncodingFeature(String parentInitials,
                                                                         String productNameAsReported, Boolean shouldBeEncoded) {
        this.parentInitials = parentInitials;
        this.productNameAsReported = productNameAsReported;
        this.shouldBeEncoded = shouldBeEncoded;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeAllActiveSubtabsExceptFirst();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnParentInGrid(parentInitials)
                .verifyThatParentsProductHistoryIsEncoded(productNameAsReported, shouldBeEncoded);
    }
}
