package web.actinium.v8;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.api.CreatePatientRecordWithEmptyDetailsToIntakeWithAPI_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM158454_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_158454_Verify_UI_Label_Changes_For_Fields_Related_To_Vaccine_Product extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private String vaccine = ProductEncodingTerms.COVISHIELD;
    private String drug = ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH;
    private String cosmetic = ProductEncodingTerms.WONDER_MASCARA;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158454_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158454")})
    @Test(description = "V8 | CI | Verify UI Label changes for fields related to vaccine product",
            groups = { "Actinium_Smoke", "Actinium_Formal", "Actinium_v8"})
    public void ELEM_158454_Verify_UI_Label_Changes_For_Fields_Related_To_Vaccine_Product() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new CreatePatientRecordWithEmptyDetailsToIntakeWithAPI_Impl()).trigger();
        add(new EncodeProductViaEnter_Impl(vaccine)).trigger();
        add(new EncodeProductViaEnter_Impl(drug)).trigger();
        add(new EncodeProductViaEnter_Impl(cosmetic)).trigger();
        add(new ELEM158454_Impl(drug,vaccine,cosmetic)).trigger();


    }

}
