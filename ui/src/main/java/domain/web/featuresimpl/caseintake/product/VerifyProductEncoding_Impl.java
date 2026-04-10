package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;

public class VerifyProductEncoding_Impl implements Feature {
    private final String productNameAsReported;
    private final boolean shouldBeEncoded;

    public VerifyProductEncoding_Impl(String productNameAsReported, boolean shouldProductBeEncoded) {
        this.productNameAsReported = productNameAsReported;
        this.shouldBeEncoded = shouldProductBeEncoded;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyProductEncoding(productNameAsReported, shouldBeEncoded);
    }
}
