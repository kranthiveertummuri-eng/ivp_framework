package web.beryllium.CI.whodd.V_9;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.parent.NavigateToParentDetailsAndVerifyProductHistoryEncodingFeature;
import domain.web.featuresimpl.caseintake.patient.NavigateToPatientDetailsAndVerifyProductHistoryEncodingFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnParentProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnPatientProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_171968_CI_E2B_R3_VerifyMpidVersionDateNumberFormatForPatientParentProductHistorySection extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3_ELEM-171968")
            .build();
    private final String patientInitials = "MR";
    private final String parentInitials = "MRS";
    private VwRefWhodrugMpDetailsModel parentProductSnowflake;
    private VwRefWhodrugMpDetailsModel patientProductSnowflake;
    private ProductComponentModel parentProductModel;
    private ProductComponentModel patientProductModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171968_CI_E2B_R3_VerifyMpidVersionDateNumberFormatForPatientParentProductHistorySection() {
        parentProductSnowflake = WhoDrugSnowflake.DEXAMETHASONE_1325694.getProduct();
        patientProductSnowflake = WhoDrugSnowflake.WONDER_LEGS_3379935.getProduct();

        parentProductModel = ProductComponentModel.builder()
                .productNameAsReported(parentProductSnowflake.getProductName())
                .mpidVersionDateNumber(parentProductSnowflake.getWhoDrugDateVersion())
                .build();

        patientProductModel = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.DEXAMETHASONE)
                .mpidVersionDateNumber(patientProductSnowflake.getWhoDrugDateVersion())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-171968")})
    @Test(groups = {"Beryllium", "ELEM-171968", "Formal", "English", "V9"},
            description = "V9 | CI | E2B R3 | WHODD | Patient/Parent product history -> Verify MPID Version Date/Number field should be populated correctly when user encodes WHODD product having MPID value")
    public void ELEM_171968_CI_E2B_R3_VerifyMpidVersionDateNumberFormatForPatientParentProductHistorySection() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new NavigateToPatientDetailsAndVerifyProductHistoryEncodingFeature(patientInitials, patientProductModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnPatientProductHistoryDetailsPageFeature(patientProductModel)).trigger();
        add(new NavigateToParentDetailsAndVerifyProductHistoryEncodingFeature(parentInitials, parentProductModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnParentProductHistoryDetailsPageFeature(parentProductModel)).trigger();
    }

}
