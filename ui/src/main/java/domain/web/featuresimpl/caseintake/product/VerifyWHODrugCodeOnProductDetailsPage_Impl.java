package domain.web.featuresimpl.caseintake.product;

import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;


public class VerifyWHODrugCodeOnProductDetailsPage_Impl implements Feature {

    private final String product;
    private final String WHODrugCode;

    public VerifyWHODrugCodeOnProductDetailsPage_Impl(String product,String WHODrugCode) {
        this.product = product;
        this.WHODrugCode = WHODrugCode;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnProductInGrid(product)
                .expandAdditionalInformationSection()
                .verifyWHODrugCodeValue(WHODrugCode);

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}
