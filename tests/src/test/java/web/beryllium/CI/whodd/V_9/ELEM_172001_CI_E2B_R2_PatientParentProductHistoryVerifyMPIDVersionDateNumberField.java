package web.beryllium.CI.whodd.V_9;

import data.constans.UIStrings;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.parent.NavigateToParentDetailsAndVerifyProductHistoryEncodingFeature;
import domain.web.featuresimpl.caseintake.patient.NavigateToPatientDetailsAndVerifyProductHistoryEncodingFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnParentProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnPatientProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_172001_CI_E2B_R2_PatientParentProductHistoryVerifyMPIDVersionDateNumberField extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM__172001")
            .build();

    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_172001() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.PARACETAMOL_1477712.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId())
                .mpidVersionDateNumber(vwRefWhodrugMpDetailsModel.getWhoDrugDateVersion())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-172001")})
    @Test(groups = {"Beryllium", "ELEM-172001", "Formal", "English", "V9"},
            description = "V9 | CI | E2B R2 | WHODD | Product section -> Verify MPID Version Date/Number field should be populated correctly when user encodes WHODD product having MPID value")
    public void ELEM_172001_CI_E2B_R2_PatientParentProductHistoryVerifyMPIDVersionDateNumberField() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new NavigateToPatientDetailsAndVerifyProductHistoryEncodingFeature(UIStrings.EMPTY_STRING, productModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnPatientProductHistoryDetailsPageFeature(productModel)).trigger();
        add(new NavigateToParentDetailsAndVerifyProductHistoryEncodingFeature(UIStrings.EMPTY_STRING, productModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnParentProductHistoryDetailsPageFeature(productModel)).trigger();

    }

}