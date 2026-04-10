package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

import static data.enums.caseintake.ProductEncodingTerms.PLACEBO_DOMINGO_BE;

public class ELEM_158152_Impl implements Feature {

    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private final List<String> expectedColumns;

    public ELEM_158152_Impl(CPDSearchFieldsForDto cpdSearchFieldsForDto, List<String> expectedColumns) {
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
                .setName(cpdSearchFieldsForDto.getName())
                .selectProductTypes(cpdSearchFieldsForDto.getProductTypes())
                .executeBrowserSearch()
                .clickGearIcon()
                .moveSpecificAvailableFieldsToSelectedOnSettingsPopUp(UIStrings.NON_COMPANY_PRODUCT)
                .saveSettings()
                .verifyTheColumnsOfTheResultsTable(expectedColumns)
                .verifyNonCompanyProductInSearchResults(UIStrings.FLAG_N)
                .verifyAllApprovalNameColumnCellsContainsValueInSearchResults(cpdSearchFieldsForDto.getName())
                .selectCountry(cpdSearchFieldsForDto.getCountry())
                .setName(PLACEBO_DOMINGO_BE)
                .executeBrowserSearch()
                .verifyAllApprovalNameColumnCellsContainsValueInSearchResults(PLACEBO_DOMINGO_BE)
                .verifyNonCompanyProductInSearchResults(UIStrings.FLAG_Y);

    }
}

