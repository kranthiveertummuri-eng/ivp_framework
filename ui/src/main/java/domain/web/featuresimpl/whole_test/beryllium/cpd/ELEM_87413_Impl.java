package domain.web.featuresimpl.whole_test.beryllium.cpd;

import data.picklists.CountrySnowflake;
import data.picklists.ProductTypeSnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM_87413_Impl implements Feature {
    private final String productNameAsReported = "Wonder Drug - US";
    private final String productName = "IVP Product 1";
    private final String genericName = "IVP Generic 1";
    private final String country = CountrySnowflake.US.getLabelLocalized();
    private final String productIndicator = "Drug";
    private final String productIdentifier = "Non-Study Product";
    private final String productType = ProductTypeSnowflake.COMPANY_SUSPECT.getLabelLocalized();
    private final String formulation = "Tablet";
    private final String marketAuthorizationHolder = "Drugs R Us (France)";
    private final String licenseName = "FDA-111111-US";


    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .clickNewProduct()
                .setValueAndPressEnterProductNameAsReported(productNameAsReported)
                .verifyProductName(productName)
                .verifyGenericName(genericName)
                .verifyDrugAuthorization(country)
                .verifyProductIndication(productIndicator)
                // .verifyProductIdentifier(productIdentifier)
                .verifyProductType(productType)
                .verifyCountryWhereDrugWasObtained(country)
                .verifyFormulation(formulation)
                .expandAdditionalInformationSection()
                .verifyMarketAuthorizationHolder(marketAuthorizationHolder)
                .verifyLicenseName(licenseName)
                .clickSave()
                .verifyProductEncoding(productNameAsReported, true)
                .clickOnProductInGrid(productNameAsReported)
                .verifyProductName(productName)
                .verifyGenericName(genericName)
                .verifyDrugAuthorization(country)
                .verifyProductIndication(productIndicator)
                .verifyProductIdentifier(productIdentifier)
                .verifyProductType(productType)
                .verifyCountryWhereDrugobtained(country)
                .verifyFormulation(formulation)
                .expandAdditionalInformationSection()
                .verifyMarketAuthorizationHolder(marketAuthorizationHolder)
                .verifyLicenseName(licenseName);
    }

}
