package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.constans.UIStrings;
import data.dto.CPDSearchFieldsForDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class ELEM_158056_Impl implements Feature {

    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private final List<String> expectedColumns;
    public ELEM_158056_Impl(CPDSearchFieldsForDto cpdSearchFieldsForDto, List<String> expectedColumns) {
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
                .executeBrowserSearch()
                .clickContinueBtn()
                .verifySelectedProductType(cpdSearchFieldsForDto.getProductType())
                .verifyTheColumnsOfTheResultsTable(expectedColumns);

    }
}

