package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.dto.CPDSearchFieldsForDto;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_158585_Impl implements Feature {

    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;

    public ELEM_158585_Impl(CPDSearchFieldsForDto cpdSearchFieldsForDto) {
        this.cpdSearchFieldsForDto = cpdSearchFieldsForDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReported(cpdSearchFieldsForDto.getName())
                .clickCPDBrowserIcon()
                .selectProductTypes(cpdSearchFieldsForDto.getProductTypes())
                .executeBrowserSearch();
        UnifiedPageFactory.getWrappedGlobalHeader()
                .verifyIfNoticeIsDisplayed(true);
        UnifiedPageFactory.getWrappedGlobalHeader()
                .clickCloseNoticePopUp()
                .verifySelectedProductType(cpdSearchFieldsForDto.getProductType());

    }
}

