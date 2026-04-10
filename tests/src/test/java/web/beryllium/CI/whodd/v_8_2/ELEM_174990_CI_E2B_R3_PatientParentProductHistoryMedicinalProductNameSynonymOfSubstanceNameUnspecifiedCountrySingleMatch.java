package web.beryllium.CI.whodd.v_8_2;

import data.constans.UIStrings;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.StorageFileName;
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
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_174990_CI_E2B_R3_PatientParentProductHistoryMedicinalProductNameSynonymOfSubstanceNameUnspecifiedCountrySingleMatch extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName(StorageFileName.R3_ELEM_174990.getName())
            .build();
    private ProductComponentModel productModel;
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174990_CI_E2B_R3() {

        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.ASAWIN_565727.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productName(vwRefWhodrugMpDetailsModel.getProductName())
                .genericName(vwRefWhodrugMpDetailsModel.getGenericName())
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174990")})
    @Test(groups = {"Beryllium", "ELEM-174990", "Formal", "English", "V8.2"},
            alwaysRun = true, description = "v8.2 | CI | E2B R3 | WHODD | 8th step -> Patient & Parent Product History -> Medicinal Product Name + Synonym of Substance Name + 'Unspecified' country | Single match is found -> Verify product encoding")
    public void ELEM_174990_CI_E2B_R3_PatientParentProductHistoryMedicinalProductNameSynonymOfSubstanceNameUnspecifiedCountrySingleMatch() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new NavigateToPatientDetailsAndVerifyProductHistoryEncodingFeature(UIStrings.EMPTY_STRING, productModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnPatientProductHistoryDetailsPageFeature(productModel)).trigger();
        add(new NavigateToParentDetailsAndVerifyProductHistoryEncodingFeature(UIStrings.EMPTY_STRING, productModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnParentProductHistoryDetailsPageFeature(productModel)).trigger();
    }
}

