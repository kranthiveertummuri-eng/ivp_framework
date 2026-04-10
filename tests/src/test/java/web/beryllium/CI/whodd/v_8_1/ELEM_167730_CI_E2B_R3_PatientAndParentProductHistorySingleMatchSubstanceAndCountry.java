package web.beryllium.CI.whodd.v_8_1;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.parent.NavigateToParentDetailsAndVerifyProductHistoryEncodingFeature;
import domain.web.featuresimpl.caseintake.patient.NavigateToPatientDetailsAndVerifyProductHistoryEncodingFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnParentProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnPatientProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_167730_CI_E2B_R3_PatientAndParentProductHistorySingleMatchSubstanceAndCountry extends NoLoginWebTest {
    private final String patientInitials = "";
    private final String parentInitials = "Mrs";
    public static final String A = "A";
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3_ELEM-167730")
            .build();

     private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167730_CI_E2B_R3() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.DERIVA_C_4442967.getProduct();

        productModel = ProductComponentModel.builder()
                .productNameAsReported(A)
                .productName(vwRefWhodrugMpDetailsModel.getProductName())
                .genericName(vwRefWhodrugMpDetailsModel.getGenericName())
                .licenseCountryRegion(vwRefWhodrugMpDetailsModel.getCountyName())
                .marketAuthorizationHolder(vwRefWhodrugMpDetailsModel.getMah())
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167730")})
    @Test(groups = {"Beryllium", "ELEM-167730", "Formal",  "English", "V8.1"},
            description = "V8.1 | WHODD | E2B R3 | 9th step ->Patient & Parent Product History -> Actual Substance Name (multiple substance) + Country | Single match is found -> Verify product encoding")
    public void ELEM_167730_CI_E2B_R3_PatientAndParentProductHistorySingleMatchSubstanceAndCountry() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new NavigateToPatientDetailsAndVerifyProductHistoryEncodingFeature(patientInitials, productModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnPatientProductHistoryDetailsPageFeature(productModel)).trigger();
        add(new NavigateToParentDetailsAndVerifyProductHistoryEncodingFeature(parentInitials, productModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnParentProductHistoryDetailsPageFeature(productModel)).trigger();

    }

}