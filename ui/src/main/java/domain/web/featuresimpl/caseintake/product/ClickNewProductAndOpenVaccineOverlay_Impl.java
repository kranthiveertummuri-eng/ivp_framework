package domain.web.featuresimpl.caseintake.product;

import data.constans.UIStrings;
import data.enums.caseintake.ProductEncodingTerms;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class ClickNewProductAndOpenVaccineOverlay_Impl implements Feature {
    @Override
    public void init() {
    }
    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductIndicator(ProductEncodingTerms.VACCINE);
    }
}

