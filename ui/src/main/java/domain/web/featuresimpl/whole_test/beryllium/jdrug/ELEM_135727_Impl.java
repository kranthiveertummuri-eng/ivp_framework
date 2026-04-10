package domain.web.featuresimpl.whole_test.beryllium.jdrug;

import db.models.VwRefWhodrugMpDetailsModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_135727_Impl implements Feature {

    private final String productNameAsReported;
    private final VwRefWhodrugMpDetailsModel whoDrugProduct;

    public ELEM_135727_Impl(String productNameAsReported, VwRefWhodrugMpDetailsModel whoDrugProduct) {
        this.productNameAsReported = productNameAsReported;
        this.whoDrugProduct = whoDrugProduct;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReported(productNameAsReported)
                .clickJDrugBrowserIcon()
                .clickSearch()
                .selectFirstFoundDrug()
                .clickProceedWHODDEncoding()
                .selectItemByProductId(whoDrugProduct.getMedicinalProdId())
                .clickSelectBtn()
                .clickConfirmSelectionBtn();
        UnifiedPageFactory.getJDrugBrowserOverlay()
                .clickReturnToWhoResults()
                .verifyItemWithProductIdIsSelected(whoDrugProduct.getMedicinalProdId());
    }
}

