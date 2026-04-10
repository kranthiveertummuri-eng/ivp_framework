package domain.web.featuresimpl.whole_test.beryllium.cpd;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.TestContext;

public class ELEM_111730_Impl implements Feature {
    private final IInboxItemRecordPage inboxItemRecordPage = CaseIntakePageFactory.getWrappedInboxItemRecord();
    private final String inboxId;
    private final String productName;
    private final String genericName;
    private final String productNameAsReported;
    private final boolean shouldBeEncoded;
    private final String countryWhereDrugWasObtained;
    private final String drugAuthorizationCountry;
    private final String formulation;
    private final String licenseCountryRegion;
    private final String mah;

    public ELEM_111730_Impl(String inboxId, String productNameAsReported, String productName, String genericName, boolean shouldBeEncoded, String countryWhereDrugWasObtained, String drugAuthorizationCountry, String formulation, String licenseCountryRegion, String mah) {
        this.inboxId = inboxId;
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
        final String intakeId = inboxItemRecordPage
                .processE2BInboxToGetIntake(inboxId).get(0);

        APIPageFactory.getAPIUpdate()
                .changeIntakeOwner(intakeId, TestContext.getAppUser());

        CaseIntakePageFactory.getWrappedGlobalHeader()
                .navigateToIntakeById(intakeId)
                .expandProducts();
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
                .verifyFormulation(formulation)
                .clickAdditionalInfoSection()
                .verifyLicenseCountryRegion(licenseCountryRegion)
                .verifyMarketAuthorizationHolder(mah);
    }

}
