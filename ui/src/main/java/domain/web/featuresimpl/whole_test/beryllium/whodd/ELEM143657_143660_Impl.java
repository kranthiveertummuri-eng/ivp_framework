package domain.web.featuresimpl.whole_test.beryllium.whodd;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.List;

public class ELEM143657_143660_Impl implements Feature {

    private final String productNameAsReported;
    private final String ingredient;

    public ELEM143657_143660_Impl(String productNameAsReported, String ingredient) {
        this.productNameAsReported = productNameAsReported;
        this.ingredient = ingredient;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductType("Concomitant")
                .setProductNameAsReportedPressEnterAndVerifyEncodingMessage(productNameAsReported)
                .clickSave();
        UnifiedPageFactory.getCaseDetailsPage()
                .clickProductEditIcon(productNameAsReported)
                .clickWhoDrugBrowserIcon()
                .verifyIngredientValue(List.of(ingredient));
    }
}

