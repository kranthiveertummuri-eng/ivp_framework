package domain.web.featuresimpl.caseintake.parent;

import com.codeborne.selenide.Selenide;
import data.constans.UIStrings;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import utils.TestContext;

public class ClickNewParentProductHistoryAndOpenWHODDBrowser_Impl implements Feature {
    private final String productNameAsReported;

    public ClickNewParentProductHistoryAndOpenWHODDBrowser_Impl(String productNameAsReported) {
        this.productNameAsReported = productNameAsReported;
    }


    @Override
    public void init() {
    }
    @Override
    public void execute() {
        UnifiedPageFactory.getParentFullViewPage()
                .clickNewParentProductHistory()
                .setProductNameAsReported(productNameAsReported);
         UnifiedPageFactory.getPatientProductHistoryOverlay()
                 .openWhoDrugBrowser();

    }
}
