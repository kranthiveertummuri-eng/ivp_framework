package domain.web.featuresimpl.caseintake.product;

import data.picklists.ProductTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.JavaScriptFunction;

public class EncodeProductViaEnter_Impl implements Feature {

    private final String productNameAsReported;

    public EncodeProductViaEnter_Impl(String productNameAsReported) {
        this.productNameAsReported = productNameAsReported;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setValueAndPressEnterProductNameAsReported(productNameAsReported)
                .waitUntilDisplayed()
                .clickSave();

       UnifiedPageFactory.getCaseDetailsPage().verifyProductNameInProductsGrid(productNameAsReported);

    }
}

