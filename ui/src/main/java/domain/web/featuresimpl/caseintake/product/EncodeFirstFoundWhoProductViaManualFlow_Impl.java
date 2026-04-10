package domain.web.featuresimpl.caseintake.product;

import data.picklists.ProductTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class EncodeFirstFoundWhoProductViaManualFlow_Impl implements Feature {

    private final String productNameAsReported;
    private final ProductTypeSnowflake productTypeSnowflake;

    public EncodeFirstFoundWhoProductViaManualFlow_Impl(String productNameAsReported, ProductTypeSnowflake productTypeSnowflake) {
        this.productNameAsReported = productNameAsReported;
        this.productTypeSnowflake = productTypeSnowflake;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductType(productTypeSnowflake.getLabelLocalized())
                .setProductNameAsReported(productNameAsReported)
                .clickWhoDrugBrowserIcon();
        UnifiedPageFactory.getWhoDrugBrowserOverlay()
                .selectFirstRecord()
                .clickSelectBtn()
                .clickConfirmSelectionBtn();
        UnifiedPageFactory.getProductFullViewEdit()
                .waitUntilDisplayed()
                .clickSave();
    }
}

