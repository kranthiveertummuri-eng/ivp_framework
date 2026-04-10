package domain.web.featuresimpl.caseintake.product;

import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;


public class EditProductAndOpenCpdBrowserFeature implements Feature {

    private final String productNameAsReported;

    public EditProductAndOpenCpdBrowserFeature(String productNameAsReported) {
        this.productNameAsReported = productNameAsReported;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickProductEditIcon(productNameAsReported)
                .clickCPDBrowserIcon();
    }

}
