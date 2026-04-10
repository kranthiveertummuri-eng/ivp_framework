package domain.web.featuresimpl.api;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.APIPageFactory;

public class VerifyProductIngredientValueOfDisplayFieldFeature implements Feature {

    private final String productName;
    private final String ingredientName;
    private final boolean display;

    public VerifyProductIngredientValueOfDisplayFieldFeature(String productName, String ingredientName, boolean display) {
        this.productName = productName;
        this.ingredientName = ingredientName;
        this.display = display;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        APIPageFactory.getAPIVerify().verifyProductIngredientValueOfDisplayFieldFeature(productName, ingredientName, display);
    }

}
