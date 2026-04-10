package web.beryllium.CI.auto_narrative.v_7;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.auto_narrative.ELEM128008_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.SneakyThrows;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.DateUtil;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_128008_CI_VerifyUserIsAbleToAppendTheNewlyGeneratedNarrativeToTheEndOfTheExistingCaseNarrative extends NoLoginWebTest {
    private final String caseNarrativeInitial = "Initial Case Narrative";
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_128008_CI() {

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-128008")})
    @SneakyThrows
    @Test(groups = {"Beryllium", "ELEM-128008", "English", "Sanity", "Smoke", "V7"},
            alwaysRun = true, description = "CI/CP | Narrative and Case Comment -> Verify user is able to append the newly generated narrative to the end of the existing Case Narrative")
    public void ELEM_128008_CI_VerifyUserIsAbleToAppendTheNewlyGeneratedNarrativeToTheEndOfTheExistingCaseNarrative() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();

        String mrd = DateUtil.convertLocalDateToStringFullDate(intakeModel.getManufacturerReceiptDate()).toUpperCase();
        String caseNarrative = String.format(System.lineSeparator() + System.lineSeparator() + "This clinical trial case "
                + "(with an unknown case) received on %s"
                + " was reported by a reporter (qualification unknown), and concerned a patient in United States."
                + System.lineSeparator() + System.lineSeparator()
                + "The case concerned a patient of unknown age and gender."
                + System.lineSeparator() + System.lineSeparator()
                + "This case was deemed not serious.", mrd);

        add(new ELEM128008_Impl(
                UIStrings.SPONTANEOUS_NARRATIVE,
                caseNarrativeInitial,
                caseNarrative))
                .trigger();
    }
}
