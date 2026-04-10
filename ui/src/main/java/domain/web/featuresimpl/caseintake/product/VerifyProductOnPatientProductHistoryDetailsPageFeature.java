package domain.web.featuresimpl.caseintake.product;

import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IPatientProductHistoryFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;


public class VerifyProductOnPatientProductHistoryDetailsPageFeature implements Feature {

    private final ProductComponentModel productModel;

    public VerifyProductOnPatientProductHistoryDetailsPageFeature(ProductComponentModel productModel) {
        this.productModel = productModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IPatientProductHistoryFullView iPatientProductHistoryFullView = UnifiedPageFactory.getPatientFullViewPage()
                .clickOnPatientsProductHistoryOnGrid(productModel.getProductNameAsReported());

        if (Objects.nonNull(productModel.getProductName()))
            iPatientProductHistoryFullView.verifyProductName(productModel.getProductName());
        if (Objects.nonNull(productModel.getGenericName()))
            iPatientProductHistoryFullView.verifyGenericName(productModel.getGenericName());
        if (Objects.nonNull(productModel.getMpid()))
            iPatientProductHistoryFullView.verifyMpId(productModel.getMpid());
        if (Objects.nonNull(productModel.getMpidVersionDateNumber()))
            iPatientProductHistoryFullView.verifyMpidVersionDateNumberFieldValue(productModel.getMpidVersionDateNumber());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}
