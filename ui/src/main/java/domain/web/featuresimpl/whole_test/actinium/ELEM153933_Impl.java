package domain.web.featuresimpl.whole_test.actinium;


import data.constans.UIStrings;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.NameTypeFieldsProductPageTooltips;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.*;
import utils.JavaScriptFunction;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


import static domain.web.page_objects_unified.pages.UnifiedPageFactory.getCaseDetailsPage;
import static utils.TimeUtils.waitABit;

public class ELEM153933_Impl implements Feature {
    private String textValue = "$Text# ";
    List<String> labels = Stream.of(NameTypeFieldsProductPageTooltips.values()).map(tp -> tp.getLabel()).collect(Collectors.toList());
    int i = 1;
    @Override
    public void init() {
    }
    @Override
    public void execute() {
        IProductFullViewEdit iProductFullViewEdit = getCaseDetailsPage()
                .clickNewProduct();
        iProductFullViewEdit.clickSave()
                        .clickOnProductInGrid(UIStrings.CLICK_TO_VIEW).clickOnEditButtonFullView();
        JavaScriptFunction.waitForHTML(); waitABit();
        labels.forEach(label -> iProductFullViewEdit.verifyNamePartLabelIsVisibleAndFieldLength(label));
        iProductFullViewEdit.setProductNameAsReportedPressEnterAndVerifyEncodingMessage(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH);
        iProductFullViewEdit
                .setNamePartInventedName(textValue + i++)
                .setNamePartScientificName(textValue + i++)
                .setNamePartTrademarkName(textValue + i++)
                .setNamePartStrengthName(textValue + i++)
                .setNamePartFormName(textValue + i++)
                .setNamePartContainerName(textValue + i++)
                .setNamePartDeviceName(textValue + i++)
                .setNamePartIntentedUseName(textValue + i++)
                .clickSave();
        i = 1;
        IProductFullView iProductFullView = UnifiedPageFactory.getProductFullView();
        labels.forEach(label -> iProductFullView.verifyValueOfTextField(label, textValue + i++));
        iProductFullView
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_INVENTED_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_INVENTED_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_SCIENTIFIC_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_SCIENTIFIC_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_TRADEMARK_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_TRADEMARK_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_STRENGTH_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_STRENGTH_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_FORM_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_FORM_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_CONTAINER_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_CONTAINER_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_DEVICE_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_DEVICE_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_INTENDED_USE_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_INTENDED_USE_NAME.getTootTip());
       UnifiedPageFactory.getWrappedGlobalHeader().closeActiveSubtabForCI();
        // Vaccine
        getCaseDetailsPage()
                .clickNewProduct()
                .selectProductIndicator("Vaccine");
       labels.forEach(label -> iProductFullViewEdit.verifyNamePartLabelIsVisibleAndFieldLength(label));
        i = 1;
        iProductFullViewEdit.setProductNameAsReportedPressEnterAndVerifyEncodingMessage(ProductEncodingTerms.COVISHIELD);
        iProductFullViewEdit
                .setNamePartInventedName(textValue + i++)
                .setNamePartScientificName(textValue + i++)
                .setNamePartTrademarkName(textValue + i++)
                .setNamePartStrengthName(textValue + i++)
                .setNamePartFormName(textValue + i++)
                .setNamePartContainerName(textValue + i++)
                .setNamePartDeviceName(textValue + i++)
                .setNamePartIntentedUseName(textValue + i++)
                .clickSave();
        i = 1;
        UnifiedPageFactory.getCaseDetailsPage().expandProducts().clickOnProductInGrid(ProductEncodingTerms.COVISHIELD);
        labels.forEach(label -> iProductFullView.verifyValueOfTextField(label, textValue + i++));
        iProductFullView
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_INVENTED_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_INVENTED_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_SCIENTIFIC_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_SCIENTIFIC_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_TRADEMARK_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_TRADEMARK_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_STRENGTH_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_STRENGTH_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_FORM_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_FORM_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_CONTAINER_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_CONTAINER_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_DEVICE_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_DEVICE_NAME.getTootTip())
                .verifyToolTip(NameTypeFieldsProductPageTooltips.NAME_PART_INTENDED_USE_NAME.getLabel(), NameTypeFieldsProductPageTooltips.NAME_PART_INTENDED_USE_NAME.getTootTip());

    }
}
