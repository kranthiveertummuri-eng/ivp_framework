package domain.web.featuresimpl.whole_test.beryllium.jdrug;

import db.models.RefIdfDrugDictModel;
import db.models.VwRefWhodrugMpDetailsModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_135728_Impl implements Feature {

    private final String productNameAsReported;
    private final RefIdfDrugDictModel jDrugProduct;
    private final VwRefWhodrugMpDetailsModel whoDrugProduct;

    public ELEM_135728_Impl(String productNameAsReported, RefIdfDrugDictModel jDrugProduct, VwRefWhodrugMpDetailsModel whoDrugProduct) {
        this.productNameAsReported = productNameAsReported;
        this.jDrugProduct = jDrugProduct;
        this.whoDrugProduct = whoDrugProduct;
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
                .clickSelect()
                .confirmProductEncoding()
                .verifyProductName(jDrugProduct.getDrugNameBasic())
                .verifyGenericName(jDrugProduct.getGeneralName())
                .verifyCountryWhereDrugWasObtained(whoDrugProduct.getCountyName())
                .verifyDrugAuthorization(whoDrugProduct.getCountyName());
    }
}

