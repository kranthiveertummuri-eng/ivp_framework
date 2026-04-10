package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_18920_Impl implements Feature {

    private final String productNameAsReported = "Minty Toothpaste US";
    private final String productName = "Fresh and Minty Toothpaste";
    private final String genericName = "Sodium Fluoride";
    private final String country = CountrySnowflake.US.getLabelLocalized();

    @Override
    public void init() {

    }

    @Override
    public void execute() {

        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductNameAsReported(productNameAsReported)
                .clickCPDBrowserIcon()
                .executeBrowserSearch()
                .selectItemOne()
                .clickSelectBtn();

        UnifiedPageFactory.getProductFullViewEdit()
                .verifyEncodedSuccessfullyMessage()
                .clickSave()
                .verifyProductEncoding(productNameAsReported, true)
                .clickOnProductInGrid(productNameAsReported)
                .verifyProductName(productName)
                .verifyGenericName(genericName)
                .verifyDrugAuthorization(country);

    }
}
