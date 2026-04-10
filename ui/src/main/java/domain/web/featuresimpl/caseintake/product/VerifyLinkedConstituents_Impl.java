package domain.web.featuresimpl.caseintake.product;

import data.dto.ProductsGridDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyLinkedConstituents_Impl implements Feature {

    private final List<String> constituents;
    private final ProductsGridDto productsGridDto;

    public VerifyLinkedConstituents_Impl(ProductsGridDto productsGridDto, List<String> constituents) {
        this.productsGridDto = productsGridDto;
        this.constituents = constituents;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(productsGridDto.getProductNameAsReported())
                .verifyConstituentInformationGridValues(constituents);
    }
}

