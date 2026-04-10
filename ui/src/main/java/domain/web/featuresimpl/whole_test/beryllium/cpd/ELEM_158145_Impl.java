package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.dto.CPDSearchFieldsForDto;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Arrays;

public class ELEM_158145_Impl implements Feature {

    private final CPDSearchFieldsForDto cpdSearchFieldsForDto;

    public ELEM_158145_Impl(CPDSearchFieldsForDto cpdSearchFieldsForDto) {
        this.cpdSearchFieldsForDto = cpdSearchFieldsForDto;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .clickCPDBrowserIcon();

        UnifiedPageFactory.getCPDBrowserOverlay()
                .verifySelectedProductType(cpdSearchFieldsForDto.getProductType());

    }
}

