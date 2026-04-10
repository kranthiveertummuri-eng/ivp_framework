package web.beryllium.CI.whodd.v_8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.api.CreatePatientRecordWithEmptyDetailsToIntakeWithAPI_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientProductHistoryUsingSystemCodingFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.OpenPatientRelatedListFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnPatientProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Log
public class ELEM_161926_CI_EncodeViaEnterVerifyMPIDProductPopulatedUnderPatientProductHistorySection extends NoLoginWebTest {
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_161926_CI() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.ONE_DAY_2868578.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId()).build();
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-161926")})
    @Test(groups = {"Beryllium", "ELEM-161926", "Formal", "English", "V8"},
            alwaysRun = true, description = "V8 | CI/CP | WHODD | Autoencoding via Enter/Save | Verify user is able to see field labeled 'MPID' under Parent Product History section with value populated against it")
    public void ELEM_161926_CI_EncodeViaEnterVerifyMPIDProductPopulatedUnderPatientProductHistorySection() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new CreatePatientRecordWithEmptyDetailsToIntakeWithAPI_Impl()).trigger();
        add(new OpenPatientRelatedListFeature()).trigger();
        add(new FillPatientProductHistoryUsingSystemCodingFeature(productModel)).trigger();
        add(new VerifyProductOnPatientProductHistoryDetailsPageFeature(productModel)).trigger();
    }
}

