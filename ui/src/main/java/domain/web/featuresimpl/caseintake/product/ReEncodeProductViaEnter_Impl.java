package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ReEncodeProductViaEnter_Impl implements Feature {

    private final String originalProductNameAsReported;
    private final String newProductNameAsReported;

    public ReEncodeProductViaEnter_Impl(String originalProductNameAsReported, String newProductNameAsReported) {
        this.originalProductNameAsReported = originalProductNameAsReported;
        this.newProductNameAsReported = newProductNameAsReported;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickProductEditIcon(originalProductNameAsReported)
                .setValueAndPressEnterProductNameAsReported(newProductNameAsReported)
                .verifyEncodedSuccessfullyMessage()
                .waitUntilDisplayed()
                .clickSave();

       UnifiedPageFactory.getCaseDetailsPage().verifyProductNameInProductsGrid(newProductNameAsReported);

    }
}

