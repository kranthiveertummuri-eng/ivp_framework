package domain.web.featuresimpl.whole_test.beryllium.cpd;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class ELEM143057_Impl implements Feature {
    private final boolean isWithdrawnLicenseToggleOn;

    private final List<String> resultSectionColumns;

    public ELEM143057_Impl(boolean isWithdrawnLicenseToggleOn, List<String> resultSectionColumns) {
        this.isWithdrawnLicenseToggleOn = isWithdrawnLicenseToggleOn;
        this.resultSectionColumns = resultSectionColumns;
    }

    @Override
    public void init() {


    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .clickCPDBrowserIcon()
                .turnWithdrawnLicenseToggle(isWithdrawnLicenseToggleOn)
                .executeBrowserSearch()
                .clickGearIcon()
                .moveAllAvailableFieldsToSelectedOnSettingsPopUp()
                .saveSettings()
                .verifyTheColumnsOfTheResultsTable(resultSectionColumns);
    }
}
