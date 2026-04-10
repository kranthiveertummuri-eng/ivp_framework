package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;


public class ClickOnProductInProductsGrid_Impl implements Feature {

    private final String productNameAsReported;

    public ClickOnProductInProductsGrid_Impl(String productNameAsReported) {
        this.productNameAsReported = productNameAsReported;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(productNameAsReported);
    }
}
