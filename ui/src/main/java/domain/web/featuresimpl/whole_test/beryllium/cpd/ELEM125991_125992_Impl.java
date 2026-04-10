package domain.web.featuresimpl.whole_test.beryllium.cpd;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM125991_125992_Impl implements Feature {
    private final String productNameAsReported;
    private final boolean shouldBeEncoded;
    private final String licenseName;
    private final String licenseNumber;
    private final String licenseCountryRegion;
    private final String licenseCodeType;

    private final String mah;

    public ELEM125991_125992_Impl(String productNameAsReported, boolean shouldBeEncoded, String licenseName, String licenseNumber, String licenseCountryRegion, String licenseCodeType, String mah) {
        this.productNameAsReported = productNameAsReported;
        this.shouldBeEncoded = shouldBeEncoded;
        this.licenseName = licenseName;
        this.licenseNumber = licenseNumber;
        this.licenseCountryRegion = licenseCountryRegion;
        this.licenseCodeType = licenseCodeType;
        this.mah = mah;
    }


    @Override
    public void init() {

    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyProductEncoding(productNameAsReported, shouldBeEncoded)
                .clickOnProductInGrid(productNameAsReported)
                .expandAdditionalInformationSection()
                .verifyLicenseName(licenseName)
                .verifyLicenseNumber(licenseNumber)
                .verifyLicenseCountryRegion(licenseCountryRegion)
                .verifyLicenseCodeType(licenseCodeType)
                .verifyMarketAuthorizationHolder(mah);
    }
}

