package domain.web.featuresimpl.caseintake.product;

import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IProductFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class VerifyLinkedConstituentsDetails_Impl implements Feature {

    private final ProductComponentModel productModel;

    public VerifyLinkedConstituentsDetails_Impl(ProductComponentModel productModel) {
        this.productModel = productModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getProductFullView()
                .clickOnConstituentInGrid(productModel.getProductName());

        IProductFullView iProductFullView =UnifiedPageFactory.getProductFullView();
        iProductFullView.clickAdditionalInfoSection();
        if (Objects.nonNull(productModel.getApprovalName()))
            iProductFullView.verifyApprovalName(productModel.getApprovalName());
        if (Objects.nonNull(productModel.getLicenseCountryRegion()))
            iProductFullView.verifyLicenseCountryRegion(productModel.getLicenseCountryRegion());

        if (Objects.nonNull(productModel.getLicenseNumber()))
            iProductFullView.verifyLicenseNumber(productModel.getLicenseNumber());

        if (Objects.nonNull(productModel.getLicenseName()))
            iProductFullView.verifyLicenseName(productModel.getLicenseName());

        if (Objects.nonNull(productModel.getMpid()))
            iProductFullView.verifyMpId(productModel.getMpid());

        if (Objects.nonNull(productModel.getLicenseCodeType()))
            iProductFullView.verifyLicenseCodeType(productModel.getLicenseCodeType());

        if (Objects.nonNull(productModel.getMarketAuthorizationHolder()))
            iProductFullView.verifyMarketAuthorizationHolder(productModel.getMarketAuthorizationHolder());

        if (Objects.nonNull(productModel.getProcode()))
            iProductFullView.verifyProcodeValue(productModel.getProcode());
        if (Objects.nonNull(productModel.getMpidVersionDateNumber()))
            iProductFullView.verifyMpIdVersionDateNumber(productModel.getMpidVersionDateNumber());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}

