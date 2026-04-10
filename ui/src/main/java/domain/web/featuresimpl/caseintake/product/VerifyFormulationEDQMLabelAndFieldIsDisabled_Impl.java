package domain.web.featuresimpl.caseintake.product;

import data.picklists.ProductTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyFormulationEDQMLabelAndFieldIsDisabled_Impl implements Feature {

    private final String productNameAsReported;

    public VerifyFormulationEDQMLabelAndFieldIsDisabled_Impl( String productNameAsReported) {
        this.productNameAsReported = productNameAsReported;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReportedPressEnterAndVerifyEncodingMessage(productNameAsReported)
                .verifyFormulationEDQMLabelAndFieldIsDisabled()
                .clickSave();

        UnifiedPageFactory.getCaseDetailsPage()
                .verifyProductNameInProductsGrid(productNameAsReported);
    }
}

