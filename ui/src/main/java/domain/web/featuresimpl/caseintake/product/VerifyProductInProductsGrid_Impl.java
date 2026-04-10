package domain.web.featuresimpl.caseintake.product;

import data.dto.ProductsGridDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.ICaseDetails;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyProductInProductsGrid_Impl implements Feature {

    private final ProductsGridDto productInProductsGridDto;

    public VerifyProductInProductsGrid_Impl(ProductsGridDto productInProductsGridDto) {
        this.productInProductsGridDto = productInProductsGridDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        ICaseDetails caseDetailsPage = UnifiedPageFactory.getCaseDetailsPage();
        if (productInProductsGridDto.getProductNameAsReported() != null) {
            caseDetailsPage.verifyProductNameInProductsGrid(productInProductsGridDto.getProductNameAsReported());
        }
        if (productInProductsGridDto.getProductEncoding() != null) {
            caseDetailsPage.verifyProductEncoding(productInProductsGridDto.getProductNameAsReported(), productInProductsGridDto.getProductEncoding());
        }
        if (productInProductsGridDto.getProductIdentifier() != null) {
            caseDetailsPage.verifyProductIdentifierInProductsGrid(productInProductsGridDto.getProductNameAsReported(), productInProductsGridDto.getProductIdentifier());
        }
        if (productInProductsGridDto.getProductType() != null) {
            caseDetailsPage.verifyProductTypeInProductsGrid(productInProductsGridDto.getProductNameAsReported(), productInProductsGridDto.getProductType());
        }
    }

}
