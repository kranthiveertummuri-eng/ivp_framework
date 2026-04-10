package domain.web.featuresimpl.whole_test.beryllium.whodd;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;

public class ELEM100837_100841_Impl implements Feature {
    private final String productName;
    private final String genericName;
    private final String productNameAsReported;
    private final boolean shouldBeEncoded;
    private final String countryWhereDrugWasObtained;
    private final String drugAuthorizationCountry;
    private final String licenseCountryRegion;
    private final String mah;

    public ELEM100837_100841_Impl(String productNameAsReported, String productName, String genericName, boolean shouldBeEncoded, String countryWhereDrugWasObtained, String drugAuthorizationCountry, String licenseCountryRegion, String mah) {
        this.productNameAsReported = productNameAsReported;
        this.productName = productName;
        this.genericName = genericName;
        this.shouldBeEncoded = shouldBeEncoded;
        this.countryWhereDrugWasObtained = countryWhereDrugWasObtained;
        this.drugAuthorizationCountry = drugAuthorizationCountry;
        this.licenseCountryRegion = licenseCountryRegion;
        this.mah = mah;
    }

    @Override
    public void init() {
//        APIPageFactory.getAPIUpdate()
//                .changeInboxOwner(inboxId, TestContext.getAppUser());
//
//        CaseIntakePageFactory.getWrappedInboxItemRecord()
//                .navigateToInboxById(inboxId)
//                .recordPageHeader()
//                .verifyInboxRecordStatus("In Progress");
//
//        // Process Document And Accept All Groups
//        List<String> intakeIds = CaseIntakePageFactory.getWrappedInboxItemRecord()
//                .processDocumentsAndAcceptAllGroups(emailAttachmentFileName);
//
//        // Change intake owner
//        APIPageFactory.getAPIUpdate()
//                .changeIntakeOwner(TestContext.getIntakeId(), TestContext.getAppUser());
//
//        CaseIntakePageFactory.getWrappedGlobalHeader()
//                .navigateToIntakeById(intakeIds.get(0));
    }

    @Override
    public void execute() {
        UnifiedPageFactory.getCaseDetailsPage()
                .verifyProductEncoding(productNameAsReported, shouldBeEncoded)
                .clickOnProductInGrid(productNameAsReported)
                .verifyProductNameAsReported(productNameAsReported)
                .verifyProductName(productName)
                .verifyGenericName(genericName)
                .verifyCountryWhereDrugobtained(countryWhereDrugWasObtained)
                .verifyDrugAuthorization(drugAuthorizationCountry)
                .clickAdditionalInfoSection()
                .verifyLicenseCountryRegion(licenseCountryRegion)
                .verifyMarketAuthorizationHolder(mah);

    }
}
