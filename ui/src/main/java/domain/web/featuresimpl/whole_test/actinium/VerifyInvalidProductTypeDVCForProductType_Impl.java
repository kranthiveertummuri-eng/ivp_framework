package domain.web.featuresimpl.whole_test.actinium;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static data.constans.UIStrings.AUTO_CODING_REVIEW;
import static data.constans.UIWarnings.INVALID_PRODUCT_TYPE_SELECTED;

public class VerifyInvalidProductTypeDVCForProductType_Impl implements Feature {

    public VerifyInvalidProductTypeDVCForProductType_Impl(String productName,Boolean status,int count) {
        this.productName = productName;
        this.status = status;
        this.count = count;
    }

    String productName;
    Boolean status;
    int count;


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(productName)
                .verifyDVCMessageForProductType(INVALID_PRODUCT_TYPE_SELECTED,status);
        UnifiedPageFactory.getCaseProcessingComponents()
                .closeAllCaseTabs();
        UnifiedPageFactory.getCaseErrorWarnings()
                .verifyCaseErrorWarningMessage(INVALID_PRODUCT_TYPE_SELECTED,status,count);
    }
}
