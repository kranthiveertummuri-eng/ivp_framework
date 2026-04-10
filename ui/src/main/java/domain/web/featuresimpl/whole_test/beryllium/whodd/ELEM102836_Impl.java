package domain.web.featuresimpl.whole_test.beryllium.whodd;

import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM102836_Impl implements Feature {
    private final String productNameAsReported = "Aminobenzoic acid";
    private final String genericName = "Aminobenzoic acid";
    private final String country = CountrySnowflake.US.getLabelLocalized();

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setProductType("Concomitant")
                .selectProductIndicator("Drug")
                .setProductNameAsReportedPressEnterAndVerifyEncodingMessage(productNameAsReported)
                .clickSave()
                .verifyProductEncoding(productNameAsReported, true)
                .clickOnProductInGrid(productNameAsReported)
                .verifyProductIndication("Drug")
                .verifyProductIdentifier("Non-Study Product")
                .verifyProductType("Concomitant")
                .verifyProductNameAsReported("Aminobenzoic acid")
                .verifyProductName("Pabagel")
                .verifyGenericName(genericName)
                .verifyCountryWhereDrugobtained(country)
                .verifyDrugAuthorization("United States")
                .verifyFormulation("Unknown (NOS)")
                .verifyConcentration("")
                .verifyConcentrationUnit("")
                .expandAdditionalInformationSection()
                .verifyManufacturer("Not specified")
                .verifyLicenseCountryRegion(country)
                .verifyMarketAuthorizationHolder("Not specified")
                .verifyLicenseNumber("");
    }

}