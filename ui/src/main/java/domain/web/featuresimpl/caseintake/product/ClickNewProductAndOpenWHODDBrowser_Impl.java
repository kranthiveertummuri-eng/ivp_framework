package domain.web.featuresimpl.caseintake.product;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class ClickNewProductAndOpenWHODDBrowser_Impl implements Feature {


    private String productNameAsReported;

    public ClickNewProductAndOpenWHODDBrowser_Impl() {
    }

    public ClickNewProductAndOpenWHODDBrowser_Impl(String productNameAsReported) {
        this.productNameAsReported = productNameAsReported;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductType(UIStrings.CONCOMITANT);
        if (Objects.nonNull(productNameAsReported)) {
            UnifiedPageFactory.getProductFullViewEdit()
                    .setProductNameAsReported(productNameAsReported);
        }
        UnifiedPageFactory.getProductFullViewEdit()
                .clickWhoDrugBrowserIcon();
    }
}

