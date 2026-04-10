package domain.web.featuresimpl.whole_test.beryllium.cpd;

import domain.web.featuresimpl.Feature;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.CaseProcessingPageFactory;
import domain.web.pageobjects.pages.caseintake.inboxitemrecordpage.IInboxItemRecordPage;
import utils.TestContext;

public class ELEM_130533_Impl implements Feature {
    private final IInboxItemRecordPage inboxItemRecordPage = UnifiedPageFactory.getWrappedInboxItemRecord();
    private final String inboxId;
    private final String productName;
    private final boolean shouldBeEncoded;
    private final String substanceName;
    private final String genericName;
    private final String countryWhereDrugWasObtained;
    private final String drugAuthorizationCountry;
    private final String formulation;
    private final String licenseCountryRegion;

    public ELEM_130533_Impl(String inboxId, String productName, boolean shouldBeEncoded, String substanceName, String genericName, String countryWhereDrugWasObtained, String drugAuthorizationCountry, String formulation, String licenseCountryRegion) {
        this.inboxId = inboxId;
        this.productName = productName;
        this.shouldBeEncoded = shouldBeEncoded;
        this.substanceName = substanceName;
        this.genericName = genericName;
        this.countryWhereDrugWasObtained = countryWhereDrugWasObtained;
        this.drugAuthorizationCountry = drugAuthorizationCountry;
        this.formulation = formulation;
        this.licenseCountryRegion = licenseCountryRegion;
    }


    @Override
    public void init() {
        final String intakeId = inboxItemRecordPage
                .processE2BInboxToGetIntake(inboxId).get(0);

        APIPageFactory.getAPIUpdate()
                .changeIntakeOwner(intakeId, TestContext.getAppUser());

        CaseIntakePageFactory.getWrappedGlobalHeader()
                .navigateToIntakeById(intakeId);
    }

    @Override
    public void execute() {
        CaseProcessingPageFactory.getCaseDetailsPage()
                .verifyProductEncoding(substanceName, shouldBeEncoded)
                .clickOnProductInGrid(substanceName)
                .verifyProductNameAsReported(substanceName)
                .verifyProductName(productName)
                .verifyGenericName(genericName)
                .verifyFormulation(formulation)
//                .verifyCountryWhereDrugobtained(countryWhereDrugWasObtained)
                .verifyDrugAuthorization(drugAuthorizationCountry)
                .clickAdditionalInfoSection()
                .verifyLicenseCountryRegion(licenseCountryRegion);
    }

}
