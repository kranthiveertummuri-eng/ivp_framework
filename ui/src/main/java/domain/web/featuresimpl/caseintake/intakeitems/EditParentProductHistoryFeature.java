package domain.web.featuresimpl.caseintake.intakeitems;

import data.models.caseintake.ProductComponentModel;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.IParentProductHistoryFullViewEdit;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

import java.util.Objects;

public class EditParentProductHistoryFeature extends IntakeRecordBaseFeature implements Feature {

    private ProductComponentModel productModel;

    public EditParentProductHistoryFeature(ProductComponentModel productModel) {
        this.productModel = productModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        IParentProductHistoryFullViewEdit iParentProductHistoryFullViewEdit = UnifiedPageFactory.getParentFullViewPage()
                .clickOnParentsProductHistoryOnGrid(productModel.getProductNameAsReported())
                .clickEdit();
        if (Objects.nonNull(productModel.getNamePartInventedName()))
            iParentProductHistoryFullViewEdit.setNamePartInventedNameFieldValue(productModel.getNamePartInventedName());

        if (Objects.nonNull(productModel.getNamePartDeviceName()))
            iParentProductHistoryFullViewEdit.setNamePartDeviceNameFieldValue(productModel.getNamePartDeviceName());

        if (Objects.nonNull(productModel.getNamePartStrengthName()))
            iParentProductHistoryFullViewEdit.setNamePartStrengthNameFieldValue(productModel.getNamePartStrengthName());

        if (Objects.nonNull(productModel.getNamePartScientificName()))
            iParentProductHistoryFullViewEdit.setNamePartScientificNameFieldValue(productModel.getNamePartScientificName());

        if (Objects.nonNull(productModel.getNamePartFormName()))
            iParentProductHistoryFullViewEdit.setNamePartFormNameFieldValue(productModel.getNamePartFormName());

        if (Objects.nonNull(productModel.getNamePartIntendedUseName()))
            iParentProductHistoryFullViewEdit.setNamePartIntendedUseNameFieldValue(productModel.getNamePartIntendedUseName());

        if (Objects.nonNull(productModel.getNamePartTrademarkName()))
            iParentProductHistoryFullViewEdit.setNamePartTrademarkNameFieldValue(productModel.getNamePartTrademarkName());

        if (Objects.nonNull(productModel.getNamePartContainerName()))
            iParentProductHistoryFullViewEdit.setNamePartContainerNameFieldValue(productModel.getNamePartContainerName());

        if (Objects.nonNull(productModel.getMpidVersionDateNumber()))
            iParentProductHistoryFullViewEdit.setMpidVersionDateNumberFieldValue(productModel.getMpidVersionDateNumber());

        iParentProductHistoryFullViewEdit.clickOnSaveProductHistory();
    }
}