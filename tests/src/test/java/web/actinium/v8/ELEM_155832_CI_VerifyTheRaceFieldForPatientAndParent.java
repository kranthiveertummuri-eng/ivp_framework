package web.actinium.v8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.parent.ELEM_155832_VerifyRaceDetailsForParent_Impl;
import domain.web.featuresimpl.caseintake.patient.ELEM_155832_VerifyRaceDetailsForPatient_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_155832_CI_VerifyTheRaceFieldForPatientAndParent extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_155832_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

    }


    @TmsLinks({@TmsLink("ELEM-155832")})
    @Test(description = "V8 | CI | Verify the Race field for Patient and Parent",
            groups = {"ELEM-155832", "Actinium_Sanity", "Sanity", "V8", "Actinium"})
    public void ELEM_155832_CI_VerifyTheRaceFieldForPatientAndParent() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM_155832_VerifyRaceDetailsForPatient_Impl()).trigger();
        add(new ELEM_155832_VerifyRaceDetailsForParent_Impl()).trigger();

    }

}
