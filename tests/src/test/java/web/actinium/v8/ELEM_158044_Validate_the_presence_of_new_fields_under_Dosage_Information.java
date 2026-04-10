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
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyParentAndRouteOfAdminEDQMLabelFieldStatusAndValue_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_158044_Validate_the_presence_of_new_fields_under_Dosage_Information extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private String drug = ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH;
    private String cosmetic = ProductEncodingTerms.CREAM;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158044_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158044")})
    @Test(description = " V8 | CI |Verify new fields added under Device details ",
            groups = {"Actinium_Sanity", "Actinium_Formal", "Actinium_v8"})

    public void ELEM_158044_Validate_the_presence_of_new_fields_under_Dosage_Information() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnter_Impl(drug)).trigger();
        add(new EncodeProductViaEnter_Impl(cosmetic)).trigger();
        add(new VerifyParentAndRouteOfAdminEDQMLabelFieldStatusAndValue_Impl(drug)).trigger();
        add(new VerifyParentAndRouteOfAdminEDQMLabelFieldStatusAndValue_Impl(cosmetic)).trigger();


    }
}
