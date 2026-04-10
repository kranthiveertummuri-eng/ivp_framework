package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class SaveProductIndicationWithEmptyDetails_Impl implements Feature {


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProductFullView()
                .clickNewProductIndication()
                .clickSave();
    }
}

