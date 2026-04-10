package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import data.models.caseintake.ProductComponentModel;

import java.util.List;
import java.util.Objects;


public class VerifyProductOnProductDetailsPage_Impl implements Feature {

    private final ProductComponentModel productModel;

    public VerifyProductOnProductDetailsPage_Impl(ProductComponentModel productModel) {
        this.productModel = productModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        new VerifyProductAllFieldsFeature(List.of(productModel)).execute();
    }
}
