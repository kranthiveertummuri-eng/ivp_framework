package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyAvailableFiltersInWHOBrowser_Impl implements Feature {


    private final List<String> availableFilters;

    public VerifyAvailableFiltersInWHOBrowser_Impl(List<String> availableFilters) {
        this.availableFilters = availableFilters;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWhoDrugBrowserOverlay()
                .expandAdvancedSearch()
                .verifyAvailableFilters(availableFilters)
                .expandAdvancedSearch();
    }
}

