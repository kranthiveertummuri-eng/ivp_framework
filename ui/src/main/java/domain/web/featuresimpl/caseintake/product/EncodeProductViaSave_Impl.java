package domain.web.featuresimpl.caseintake.product;

import data.picklists.ProductTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class EncodeProductViaSave_Impl implements Feature {

    private final String productNameAsReported;
    private ProductTypeSnowflake productTypeSnowflake;

    public EncodeProductViaSave_Impl(String productNameAsReported) {
        this.productNameAsReported = productNameAsReported;
    }
    public EncodeProductViaSave_Impl(String productNameAsReported, ProductTypeSnowflake productTypeSnowflake) {
        this.productNameAsReported = productNameAsReported;
        this.productTypeSnowflake = productTypeSnowflake;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct();
        if (Objects.nonNull(productTypeSnowflake)) {
            UnifiedPageFactory.getProductFullViewEdit()
                    .selectProductType(productTypeSnowflake.getLabelLocalized());
        }
        UnifiedPageFactory.getProductFullViewEdit()
                .setProductNameAsReported(productNameAsReported)
                .clickSave();

        UnifiedPageFactory.getCaseDetailsPage().verifyProductNameInProductsGrid(productNameAsReported);
    }
}

