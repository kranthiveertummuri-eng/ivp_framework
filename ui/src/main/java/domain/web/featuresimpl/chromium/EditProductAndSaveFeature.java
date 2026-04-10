package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import data.models.caseintake.ProductComponentModel;

public class EditProductAndSaveFeature implements Feature {

    private final ProductComponentModel productComponentModel;

    public EditProductAndSaveFeature(ProductComponentModel productComponentModel) {
        this.productComponentModel = productComponentModel;
    }
    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getIntakeScreenPage()
                .editProductAndSave(productComponentModel);
    }
}
