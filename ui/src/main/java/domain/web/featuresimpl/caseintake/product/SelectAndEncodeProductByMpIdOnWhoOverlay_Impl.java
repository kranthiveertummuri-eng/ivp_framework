package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class SelectAndEncodeProductByMpIdOnWhoOverlay_Impl implements Feature {
    private final String mpId;


    public SelectAndEncodeProductByMpIdOnWhoOverlay_Impl(String mpId) {
        this.mpId = mpId;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getWhoDrugBrowserOverlay()
                .selectItemByProductId(mpId)
                .clickSelectBtn()
                .clickConfirmSelectionBtn();
        UnifiedPageFactory.getProductFullViewEdit()
                .waitUntilDisplayed()
                .clickSave();
    }
}

