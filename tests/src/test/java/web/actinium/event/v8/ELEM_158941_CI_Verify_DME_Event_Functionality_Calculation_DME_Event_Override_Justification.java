package web.actinium.event.v8;

import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.event.EncodeEventAndSaveFeature;
import domain.web.featuresimpl.caseintake.event.Verify_AESI_Event_Functionality_Calculation_AESI_Event_Override_Justification_Impl;
import domain.web.featuresimpl.caseintake.event.Verify_DME_Event_Functionality_Calculation_DME_Event_Override_Justification_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_158941_CI_Verify_DME_Event_Functionality_Calculation_DME_Event_Override_Justification extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private String hepatic_necrosis = EventEncodingTerms.HEPATIC_NECROSIS; //Acute hepatic failure, Angioedema
    private String rash = EventEncodingTerms.RASH;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

    }


    @TmsLinks({@TmsLink("ELEM-158941")})
    @Test(description = "V8 | CI | Verify the DME Event functionality calculation for DME Event Override Justification",
            groups = {"ELEM-158941", "Actinium_Formal","V8", "Actinium","Formal"})
    public void ELEM_158770_CI_Verify_AESI_Event_Functionality_Calculation_AESI_Event_Override_Justification() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeEventAndSaveFeature(hepatic_necrosis)).trigger();
        add(new EncodeEventAndSaveFeature(rash)).trigger();
        add(new Verify_DME_Event_Functionality_Calculation_DME_Event_Override_Justification_Impl(hepatic_necrosis,rash)).trigger();
    }

}
