package domain.web.featuresimpl.caseintake.product;

import data.picklists.NF;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class SaveProductIndicationWithNFDetails_Impl implements Feature {


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProductFullView()
                .clickNewProductIndication()
                .selectIndicationAsReportedNFValue(NF.NASK.getText())
                .clickSave();
    }
}

