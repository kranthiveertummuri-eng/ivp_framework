package domain.web.featuresimpl.whole_test.beryllium.jdrug;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import utils.LocalizationUtils;

import java.util.Arrays;
import java.util.List;

public class ELEM115882_Impl implements Feature {
    private final String productName_115882 = "アジマリン";
    private final String productIdentifier = "治験薬以外";
    private final String productIndicator = "医薬品";
    private final String productType = "被疑薬";
    List columns = Arrays.asList(
            LocalizationUtils.translate("Product Name As Reported"),
            LocalizationUtils.translate("Coded"),
            LocalizationUtils.translate("Product Identifier"),
            LocalizationUtils.translate("Product Indicator"),
            LocalizationUtils.translate("Generic Name"),
            LocalizationUtils.translate("Product Type"),
            LocalizationUtils.translate("Product Category"));

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        //ELEM-115882
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReported(productName_115882)
                .clickJDrugBrowserIcon()
                .clickSearch()
                .selectDrugByFullProductName(productName_115882)
                .clickSkipWHODDEncoding()
                .clickSubmit()
                .confirmProductEncoding()
                .clickSave()
                .verifyOrderOfColumnsInProductsGrid(columns)
                .verifyProductNameInProductsGrid(productName_115882)
                .verifyProductIdentifierInProductsGrid(productName_115882, productIdentifier)
                .verifyProductIndicatorInProductsGrid(productName_115882, productIndicator)
                .verifyGenericNameInProductsGrid(productName_115882, productName_115882)
                .verifyProductTypeInProductsGrid(productName_115882, productType)
                .verifyProductEncoding(productName_115882, true);

    }
}

