package domain.web.featuresimpl.whole_test.actinium;

import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IParentProductHistoryFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class FillAndVerifyNamePartFieldsOnParentProductHistoryFeature implements Feature {

    private final ProductComponentModel productComponentModel;

    public FillAndVerifyNamePartFieldsOnParentProductHistoryFeature(ProductComponentModel productComponentModel) {
        this.productComponentModel = productComponentModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IParentProductHistoryFullViewEdit iParentProductHistoryFullViewEdit = UnifiedPageFactory.getParentFullViewPage().clickNewParentProductHistory();
        iParentProductHistoryFullViewEdit
                .verifyNamePartContainerNameFieldIsPresent()
                .verifyNamePartDeviceNameFieldIsPresent()
                .verifyNamePartFormNameFieldIsPresent()
                .verifyNamePartScientificNameFieldIsPresent()
                .verifyNamePartStrengthNameFieldIsPresent()
                .verifyNamePartInventedNameFieldIsPresent()
                .verifyNamePartIntendedUseNameFieldIsPresent()
                .verifyNamePartTrademarkNameFieldIsPresent()
                .verifyMpidVersionDateNumberFieldIsPresent()
                .verifyMpidVersionDateNumberFieldLength(10)
                .setValueAndPressEnterProductNameAsReported(productComponentModel.getProductNameAsReported())
                .setNamePartIntendedUseNameFieldValue(productComponentModel.getNamePartIntendedUseName())
                .setNamePartDeviceNameFieldValue(productComponentModel.getNamePartDeviceName())
                .setNamePartContainerNameFieldValue(productComponentModel.getNamePartContainerName())
                .setNamePartInventedNameFieldValue(productComponentModel.getNamePartInventedName())
                .setNamePartFormNameFieldValue(productComponentModel.getNamePartFormName())
                .setNamePartTrademarkNameFieldValue(productComponentModel.getNamePartTrademarkName())
                .setNamePartStrengthNameFieldValue(productComponentModel.getNamePartStrengthName())
                .setNamePartScientificNameFieldValue(productComponentModel.getNamePartScientificName())
                .setMpidVersionDateNumberFieldValue(productComponentModel.getMpidVersionDateNumber())
                .setMpidVersionDateNumberFieldValue(productComponentModel.getMpidVersionDateNumber())
                .clickOnSaveProductHistory();
    }

}
