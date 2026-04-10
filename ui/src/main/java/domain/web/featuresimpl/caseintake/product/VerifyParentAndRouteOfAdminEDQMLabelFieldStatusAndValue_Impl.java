package domain.web.featuresimpl.caseintake.product;

import data.constans.UIStrings;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class VerifyParentAndRouteOfAdminEDQMLabelFieldStatusAndValue_Impl implements Feature {

    private final String productNameAsReported;

    public VerifyParentAndRouteOfAdminEDQMLabelFieldStatusAndValue_Impl(String productNameAsReported) {
        this.productNameAsReported = productNameAsReported;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(productNameAsReported)
                .clickNewDosageInformation()
                .verifyRouteAdministrationEDQMIsDisabled()
                .verifyParentRouteAdministrationEDQMIsDisabled()
                .setRouteAdministration("Auricular")
                .setParentRouteAdministration("Buccal")
                .clickProdDosageSaveButton()
                .clickProdDosageGridLink(UIStrings.CLICK_TO_VIEW);
        UnifiedPageFactory.getProdDosageFullViewPage()
                .verifyRouteAdministrationEDQM("20001000")
                .verifyParentRouteAdministrationEDQM("20002500");
        UnifiedPageFactory.getCaseIntakeComponents().closeAllCaseTabs();
    }
}

