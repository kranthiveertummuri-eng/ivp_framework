package domain.web.featuresimpl.caseintake.product;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;

public class VerifyFormulationEDQMValue_Impl implements Feature {

    private final String productNameAsReported;
    private final String formulationValue;

    public VerifyFormulationEDQMValue_Impl(String productNameAsReported, String formulationValue) {
        this.productNameAsReported = productNameAsReported;
        this.formulationValue = formulationValue;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(productNameAsReported)
                .verifyFormulationEDQMValue(formulationValue);

        UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();


    }
}

