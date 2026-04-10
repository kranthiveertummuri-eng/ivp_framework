package domain.web.featuresimpl.whole_test.beryllium.cpd;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import data.models.caseintake.ProductComponentModel;

public class ELEM_146093_Impl implements Feature {

    private final ProductComponentModel product;

    public ELEM_146093_Impl(ProductComponentModel product) {
        this.product = product;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        CaseProcessingPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReportedPressEnterAndVerifyEncodingMessage(product.getProductNameAsReported())
                .verifyProductName(product.getProductName())
                .verifyGenericName(product.getGenericName())
                .verifyClinicalName(product.getClinicalName())
                .clickAdditionalInfoSection()
                .verifyApprovalName(product.getApprovalName())
                .clickSave();

    }
}

