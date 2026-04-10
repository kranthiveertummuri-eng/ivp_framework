package domain.web.featuresimpl.whole_test.beryllium.whodd;

import data.constans.UIStrings;
import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import static utils.TimeUtils.waitABit;

public class ELEM_160483_Impl implements Feature {
    private final ProductComponentModel productModel;

    public ELEM_160483_Impl(ProductComponentModel productModel) {
        this.productModel = productModel;
    }


    @Override
    public void init() {
    }
    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnPatientInGrid(UIStrings.CLICK_TO_VIEW)
                .clickNewPatientsProductHistory()
                .setProductNameAsReported(productModel.getProductNameAsReported());
         UnifiedPageFactory.getPatientProductHistoryOverlay()
                 .openWhoDrugBrowser()
                .executeSearch();

    }
}
