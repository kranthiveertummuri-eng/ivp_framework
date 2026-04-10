package domain.web.featuresimpl.caseintake.intakeitems;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IParentProductHistoryFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class EncodeParentProductHistoryProductViaEnter implements Feature {
    private final String productNameAsReported;

    public EncodeParentProductHistoryProductViaEnter(String productNameAsReported) {
        this.productNameAsReported = productNameAsReported;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IParentProductHistoryFullViewEdit iParentProductHistoryFullViewEdit = UnifiedPageFactory.getParentFullViewPage().clickNewParentProductHistory();
        iParentProductHistoryFullViewEdit.setValueAndPressEnterProductNameAsReported(productNameAsReported)
                .clickOnSaveProductHistory();
    }
}
