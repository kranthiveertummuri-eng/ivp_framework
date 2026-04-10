package domain.web.featuresimpl.caseintake.product;

import data.dto.ProductsGridDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyProductEncodedWithDuplicateNameInProductsGrid_Impl implements Feature {

    private final String productNameAsReported;

    public VerifyProductEncodedWithDuplicateNameInProductsGrid_Impl(String productNameAsReported) {
        this.productNameAsReported = productNameAsReported;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        ICaseDetails caseDetailsPage = UnifiedPageFactory.getCaseDetailsPage();
            caseDetailsPage.verifyProductEncodingWithDuplicateNames(productNameAsReported);
    }
}
