package domain.web.featuresimpl.whole_test.beryllium.whodd;

import data.constans.UIStrings;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_146129_Impl implements Feature {

    private final ProductComponentModel product;
    private final boolean shouldBeEncoded;

    public ELEM_146129_Impl(ProductComponentModel product, boolean shouldBeEncoded) {
        this.shouldBeEncoded = shouldBeEncoded;
        this.product = product;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductType(UIStrings.CONCOMITANT)
                .setProductNameAsReported(product.getProductNameAsReported())
                .clickSave()
                .verifyProductEncoding(product.getProductNameAsReported(), shouldBeEncoded)
                .clickOnProductInGrid(product.getProductNameAsReported())
                .verifyProductName(product.getProductName())
                .verifyGenericName(product.getGenericName());
    }
}

