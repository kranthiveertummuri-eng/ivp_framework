package domain.web.featuresimpl.whole_test.beryllium.whodd;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_102403_Impl implements Feature {
    private final String productType = "Concomitant";
    private final String productNameAsReported = "Zimaina";
    private final String country = "Unspecified";
    private final String countryWhereDrugObtained = "";
    private final String drugAuthorizationCountry = "";
    private final String licenseCountry = "";

    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .selectProductType(productType)
                .setProductNameAsReported(productNameAsReported)
                .clickWhoDrugBrowserIcon()
                .closeErrorMessage()
                .setCountry("")
                .executeSearch()
                .selectDrugByCountry(country)
                .clickSelectBtn()
                .clickConfirmSelectionBtn()
                .saveProductDetails();
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyProductEncoding(productNameAsReported, true)
                .clickOnProductInGrid(productNameAsReported)
                .verifyCountryWhereDrugobtained(countryWhereDrugObtained)
                .verifyDrugAuthorization(drugAuthorizationCountry)
                .clickAdditionalInfoSection()
                .verifyLicenseCountryRegion(licenseCountry);
    }
}
