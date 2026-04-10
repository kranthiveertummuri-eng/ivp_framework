package domain.web.featuresimpl.whole_test.beryllium.cpd;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.ProductComponentModel;

public class ELEM_146101_Impl implements Feature {

    private final ProductComponentModel product;

    public ELEM_146101_Impl(ProductComponentModel product) {
        this.product = product;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReported(product.getProductNameAsReported())
                .clickCPDBrowserIcon()
                .executeBrowserSearch()
                .selectItemByApprovalname(product.getApprovalName())
                .clickSelectBtn();
        UnifiedPageFactory.getProductFullViewEdit()
                .verifyProductName(product.getProductName())
                .verifyGenericName(product.getGenericName())
                .verifyClinicalName(product.getClinicalName())
                .clickAdditionalInfoSection()
                .verifyApprovalName(product.getApprovalName())
                .clickSave();
    }
}

