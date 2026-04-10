package web.beryllium.CI.auto_narrative.v_7;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.auto_narrative.ELEM130178_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.SneakyThrows;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.DateUtil;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_130178_CI_VerifyUserIsAbleToReplaceTheNarrativeByClickingOnReplaceButton extends NoLoginWebTest {
    private final String caseNarrativeInitial = "Initial Case Narrative";
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_130178_CI() {

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-130178")})
    @SneakyThrows
    @Test(groups = {"Beryllium", "ELEM-130178", "English", "Sanity", "Smoke", "V7"},
            alwaysRun = true, description = "CI/CP | Narrative and Case Comment -> Verify user is able to replace the narrative by clicking on Replace button")
    public void ELEM_130178_CI_VerifyUserIsAbleToReplaceTheNarrativeByClickingOnReplaceButton() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();

        String mrd = DateUtil.convertLocalDateToStringFullDate(intakeModel.getManufacturerReceiptDate()).toUpperCase();

        String caseNarrative = "This clinical trial case "
                + "(with an unknown case) received on " + mrd
                + " was reported by a reporter (qualification unknown), and concerned a patient in United States."
                + System.lineSeparator() + System.lineSeparator()
                + "The case concerned a patient of unknown age and gender."
                + System.lineSeparator() + System.lineSeparator()
                + "This case was deemed not serious.";

        add(new ELEM130178_Impl(UIStrings.SPONTANEOUS_NARRATIVE,
                caseNarrativeInitial,
                caseNarrative))
                .trigger();
    }

}
