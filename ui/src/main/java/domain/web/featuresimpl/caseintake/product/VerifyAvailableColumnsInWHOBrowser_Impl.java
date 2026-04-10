package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyAvailableColumnsInWHOBrowser_Impl implements Feature {


    private final List<String> availableColumns;

    public VerifyAvailableColumnsInWHOBrowser_Impl(List<String> availableColumns) {
        this.availableColumns = availableColumns;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWhoDrugBrowserOverlay()
                .verifyColumnsOnSearchResultTable(availableColumns);
    }
}

