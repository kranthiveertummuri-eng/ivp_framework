package domain.web.featuresimpl.caseintake.product;

import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature implements Feature {
    private final ProductComponentModel productComponentModel;

    public PopulateAllFieldsOnNewProductScreenAndClickCpdBrowserIconFeature(ProductComponentModel productComponentModel) {
        this.productComponentModel = productComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .fillProductFields(productComponentModel)
                .clickCPDBrowserIcon();
    }
}

