package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class VerifyColumnsInCPDProductSearchResultsGrid_Impl implements Feature {

    private final List<String> expectedColumns;

    public VerifyColumnsInCPDProductSearchResultsGrid_Impl(List<String> expectedColumns) {
        this.expectedColumns = expectedColumns;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCPDBrowserOverlay()
                .clickGearIcon()
                .moveAllAvailableFieldsToSelectedOnSettingsPopUp()
                .saveSettings()
                .verifyTheColumnsOfTheResultsTable(expectedColumns);
    }
}

