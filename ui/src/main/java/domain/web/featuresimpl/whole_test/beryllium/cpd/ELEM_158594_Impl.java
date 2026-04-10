package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class ELEM_158594_Impl implements Feature {

    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private final List<String> expectedColumns;

    public ELEM_158594_Impl(CPDSearchFieldsForDto cpdSearchFieldsForDto, List<String> expectedColumns) {
        this.cpdSearchFieldsForDto = cpdSearchFieldsForDto;
        this.expectedColumns = expectedColumns;

    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .clickCPDBrowserIcon()
                .selectProductTypes(cpdSearchFieldsForDto.getProductTypes())
                .selectCountry(cpdSearchFieldsForDto.getCountry())
                .clickToEnableFullSearch()
                .setName(cpdSearchFieldsForDto.getName())
                .executeBrowserSearch()
                .clickGearIcon()
                .moveSpecificAvailableFieldsToSelectedOnSettingsPopUp(UIStrings.NON_COMPANY_PRODUCT)
                .saveSettings()
                .verifyTheColumnsOfTheResultsTable(expectedColumns)
                .verifyNonCompanyProductInSearchResults(UIStrings.FLAG_Y)
                .verifyNonCompanyProductInSearchResults(UIStrings.FLAG_N);

    }
}

