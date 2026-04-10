package domain.web.featuresimpl.caseintake.product;

import data.picklists.ProductTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class EncodeProductViaEnterAndVerifyEncoding_Impl implements Feature {

    private final String productNameAsReported;
    private final ProductTypeSnowflake productType;

    public EncodeProductViaEnterAndVerifyEncoding_Impl(ProductTypeSnowflake productType, String productNameAsReported) {
        this.productType = productType;
        this.productNameAsReported = productNameAsReported;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductType(productType.getLabelLocalized())
                .setProductNameAsReportedPressEnterAndVerifyEncodingMessage(productNameAsReported)
                .clickSave();
    }
}

