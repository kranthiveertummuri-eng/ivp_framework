package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.constans.UIStrings;
import data.dto.AdditionalProductCategoriesGridDto;
import data.dto.CPDSearchFieldsForDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_159604_PartB_Impl implements Feature {

    private final AdditionalProductCategoriesGridDto additionalProGridDto;


    public ELEM_159604_PartB_Impl(AdditionalProductCategoriesGridDto additionalProductCategoriesGridDto) {
        this.additionalProGridDto = additionalProductCategoriesGridDto;
        }

    @Override
    public void init() {
    }

    @Override
    public void execute() {

        UnifiedPageFactory.getProductFullView()
                .verifyAdditionalProductCategoriesGridContainsItem(additionalProGridDto.getProductName())
                .verifyLicenseProductTypeInAdditionalProductCategoriesGrid(additionalProGridDto.getProductName(), additionalProGridDto.getLicenseProductType());

    }
}

