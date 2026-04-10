package domain.web.featuresimpl.whole_test.beryllium.jdrug;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class ELEM_135730_Impl implements Feature {

    private final String productNameAsReported;
    private final List<String> jDrugLabelsOnPreviewScreen;
    private final List<String> whoDrugLabelsOnPreviewScreen;

    public ELEM_135730_Impl(String productNameAsReported, List<String> jDrugLabelsOnPreviewScreen, List<String> whoDrugLabelsOnPreviewScreen) {
        this.productNameAsReported = productNameAsReported;
        this.jDrugLabelsOnPreviewScreen = jDrugLabelsOnPreviewScreen;
        this.whoDrugLabelsOnPreviewScreen = whoDrugLabelsOnPreviewScreen;
    }

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReported(productNameAsReported)
                .clickJDrugBrowserIcon()
                .clickSearch()
                .selectFirstFoundDrug()
                .clickProceedWHODDEncoding()
                .selectItemOne()
                .clickSelectBtn()
                .clickConfirmSelectionBtn();
        UnifiedPageFactory.getJDrugBrowserOverlay()
                .verifyJDrugLabelsOnPreviewScreen(jDrugLabelsOnPreviewScreen)
                .verifyWhoDrugLabelsOnPreviewScreen(whoDrugLabelsOnPreviewScreen);
    }
}

