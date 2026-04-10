package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.ProductComponentModel;

public class VerifyJDrugOnProductDetailsPage_Impl implements Feature {

    private final ProductComponentModel productModel;

    public VerifyJDrugOnProductDetailsPage_Impl(ProductComponentModel productModel) {
        this.productModel = productModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(productModel.getProductNameAsReported())
                .verifyGenericName(productModel.getGenericName())
                .verifyJDrugCode(productModel.getJDrugCode());

    }
}
