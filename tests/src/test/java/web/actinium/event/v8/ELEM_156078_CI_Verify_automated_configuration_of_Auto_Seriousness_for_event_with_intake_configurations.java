package web.actinium.event.v8;

import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.EventComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.event.EncodeEventAndSaveFeature;
import domain.web.featuresimpl.caseintake.event.Verify_AESI_Event_Functionality_Calculation_AESI_Event_Override_Justification_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyEventAllFieldsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

@Listeners(utils.TestListener.class)
public class ELEM_156078_CI_Verify_automated_configuration_of_Auto_Seriousness_for_event_with_intake_configurations extends NoLoginWebTest {

    private IntakeComponentModel intakeModel_1, intakeModel_2, intakeModel_3;

    private String event = EventEncodingTerms.COLITIS_EROSIVE;
    private EventComponentModel eventModel_NonSerious, eventModel_Serious;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_CI() {
        intakeModel_1 = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL_COMPANY.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        intakeModel_2 = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        intakeModel_3 = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.UNSOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        eventModel_NonSerious = EventComponentModel.builder()
                .eventAsReported(event)
                .alwaysSerious(false)
                .medicallySignificantBoolean(false)
                .build();


        eventModel_Serious = EventComponentModel.builder()
                .eventAsReported(event)
                .alwaysSerious(true)
                .medicallySignificantBoolean(true)
                .build();


    }


    @TmsLinks({@TmsLink("ELEM-156078")})
    @Test(description = "V8 | CI | Verify automated configuration of Auto-Seriousness when an event is manually encoded and for all intake configurations",
            groups = {"ELEM-156078", "Actinium_Formal", "V8", "Actinium","Formal"})
    public void ELEM_158770_CI_Verify_AESI_Event_Functionality_Calculation_AESI_Event_Override_Justification() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel_1)).trigger();
        add(new NavigateToIntake_Impl(intakeModel_1.getIntakeId())).trigger();
        add(new EncodeEventAndSaveFeature(event)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_NonSerious))).trigger();

        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel_2)).trigger();
        add(new NavigateToIntake_Impl(intakeModel_2.getIntakeId())).trigger();
        add(new EncodeEventAndSaveFeature(event)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_Serious))).trigger();

        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel_3)).trigger();
        add(new NavigateToIntake_Impl(intakeModel_3.getIntakeId())).trigger();
        add(new EncodeEventAndSaveFeature(event)).trigger();
        add(new VerifyEventAllFieldsFeature(List.of(eventModel_Serious))).trigger();

    }

}
