package domain.web.featuresimpl.whole_test.beryllium.cpd;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;

public class ELEM_111844_E2B_Impl implements Feature {
     private final String productName;
    private final String genericName;
    private final String productNameAsReported;
    private final boolean shouldBeEncoded;
    private final String countryWhereDrugWasObtained;
    private final String drugAuthorizationCountry;
    private final String formulation;
    private final String licenseCountryRegion;
    private final String mah;
    public ELEM_111844_E2B_Impl(String productNameAsReported, String productName, String genericName, boolean shouldBeEncoded,
                         String countryWhereDrugWasObtained, String drugAuthorizationCountry, String formulation, String licenseCountryRegion, String mah)
    {
        this.productNameAsReported = productNameAsReported;
        this.productName = productName;
        this.genericName = genericName;
        this.shouldBeEncoded = shouldBeEncoded;
        this.countryWhereDrugWasObtained = countryWhereDrugWasObtained;
        this.drugAuthorizationCountry = drugAuthorizationCountry;
        this.formulation = formulation;
        this.licenseCountryRegion = licenseCountryRegion;
        this.mah = mah;
    }
    @Override
    public void init() {


    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .expandProducts()
                .verifyProductEncoding(productNameAsReported, shouldBeEncoded)
                .clickOnProductInGrid(productNameAsReported)
                .verifyProductNameAsReported(productNameAsReported)
                .verifyProductName(productName)
                .verifyGenericName(genericName)
                .verifyCountryWhereDrugobtained(countryWhereDrugWasObtained)
                .verifyDrugAuthorization(drugAuthorizationCountry)
                .verifyFormulation(formulation)
                .clickAdditionalInfoSection()
                .verifyLicenseCountryRegion(licenseCountryRegion)
                .verifyMarketAuthorizationHolder(mah)
                .expandSubstanceInformation()
                .verifyThatSubstanceInformationGridContainsItem(productNameAsReported);

    }


}
