package domain.web.featuresimpl.chromium;

import domain.web.featuresimpl.Feature;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

import java.util.List;
import java.util.Map;

public class SelectTogglesForProductsFeature implements Feature {
    private final Map<String, List<String>> togglesToSelectForProducts;

    public SelectTogglesForProductsFeature(Map<String, List<String>> togglesToSelectForProducts) {
        this.togglesToSelectForProducts = togglesToSelectForProducts;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        CaseIntakePageFactory.getCaseComparisonPage()
                .selectTogglesForProducts(togglesToSelectForProducts);
    }
}
