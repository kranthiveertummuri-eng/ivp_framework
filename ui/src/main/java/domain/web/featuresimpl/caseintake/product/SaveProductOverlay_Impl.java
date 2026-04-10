package domain.web.featuresimpl.caseintake.product;

import data.enums.caseintake.ProductEncodingTerms;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class SaveProductOverlay_Impl implements Feature {
    @Override
    public void init() {
    }
    @Override
    public void execute() {
        UnifiedPageFactory.getProductFullViewEdit().clickSave();
    }
}

