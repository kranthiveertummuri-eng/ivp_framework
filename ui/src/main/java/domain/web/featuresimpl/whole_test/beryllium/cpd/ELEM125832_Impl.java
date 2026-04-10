package domain.web.featuresimpl.whole_test.beryllium.cpd;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.TestContext;

public class ELEM125832_Impl implements Feature {
    private final String productNameAsReported1 = "Wonder Flosser US";
    private final String productName1 = "Wonder Flosser US";
    private final String productNameAsReported2 = "Minty Toothpaste US";
    private final String productName2 = "Minty Toothpaste US";


    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyProductEncoding(productNameAsReported1, true)
                .clickOnProductInGrid(productNameAsReported1)
                .verifyProductName(productName1);

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeAllTabs()
                .navigateToIntakeById(TestContext.getIntakeId())
                .verifyProductEncoding(productNameAsReported2, true)
                .clickOnProductInGrid(productNameAsReported2)
                .verifyProductName(productName2);
    }

}
