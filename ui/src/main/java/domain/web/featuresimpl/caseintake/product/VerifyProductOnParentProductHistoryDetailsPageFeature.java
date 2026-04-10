package domain.web.featuresimpl.caseintake.product;

import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IParentProductHistoryFullView;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;


public class VerifyProductOnParentProductHistoryDetailsPageFeature implements Feature {

    private final ProductComponentModel productModel;

    public VerifyProductOnParentProductHistoryDetailsPageFeature(ProductComponentModel productModel) {
        this.productModel = productModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IParentProductHistoryFullView iParentProductHistoryFullView = UnifiedPageFactory.getParentFullViewPage()
                .clickOnParentsProductHistoryOnGrid(productModel.getProductNameAsReported());
        if (Objects.nonNull(productModel.getProductName()))
            iParentProductHistoryFullView.verifyProductName(productModel.getProductName());

        if (Objects.nonNull(productModel.getGenericName()))
            iParentProductHistoryFullView.verifyGenericName(productModel.getGenericName());

        if (Objects.nonNull(productModel.getMpid()))
            iParentProductHistoryFullView.verifyMpId(productModel.getMpid());

        if (Objects.nonNull(productModel.getMpidVersionDateNumber()))
            iParentProductHistoryFullView.verifyMpidVersionDateNumber(productModel.getMpidVersionDateNumber());

        if (Objects.nonNull(productModel.getNamePartInventedName()))
            iParentProductHistoryFullView.verifyNamePartInventedNameFieldValue(productModel.getNamePartInventedName());

        if (Objects.nonNull(productModel.getNamePartDeviceName()))
            iParentProductHistoryFullView.verifyNamePartDeviceNameFieldValue(productModel.getNamePartDeviceName());

        if (Objects.nonNull(productModel.getNamePartStrengthName()))
            iParentProductHistoryFullView.verifyNamePartStrengthNameFieldValue(productModel.getNamePartStrengthName());

        if (Objects.nonNull(productModel.getNamePartScientificName()))
            iParentProductHistoryFullView.verifyNamePartScientificNameFieldValue(productModel.getNamePartScientificName());

        if (Objects.nonNull(productModel.getNamePartFormName()))
            iParentProductHistoryFullView.verifyNamePartFormNameFieldValue(productModel.getNamePartFormName());

        if (Objects.nonNull(productModel.getNamePartIntendedUseName()))
            iParentProductHistoryFullView.verifyNamePartIntendedUseNameFieldValue(productModel.getNamePartIntendedUseName());

        if (Objects.nonNull(productModel.getNamePartTrademarkName()))
            iParentProductHistoryFullView.verifyNamePartTrademarkNameFieldValue(productModel.getNamePartTrademarkName());

        if (Objects.nonNull(productModel.getNamePartContainerName()))
            iParentProductHistoryFullView.verifyNamePartContainerNameFieldValue(productModel.getNamePartContainerName());

        if (Objects.nonNull(productModel.getMpidVersionDateNumber()))
            iParentProductHistoryFullView.verifyMpidVersionDateNumberFieldValue(productModel.getMpidVersionDateNumber());

        UnifiedPageFactory.getWrappedGlobalHeader()
                .closeActiveSubtabForCI();
    }
}
