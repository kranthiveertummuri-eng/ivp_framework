package web.Chromium.Intake.duplicate_search.ELEM_156307;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.chromium.dupsearch.ELEM_156307_CI_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_156307_CI extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseOverviewModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156307() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        caseOverviewModel = CaseComponentModel.builder()
                .caseType(CaseTypeSnowflake.SOLICITED)
                .build();

    }


    @TmsLinks({@TmsLink("ELEM-156307")})
    @Description("Dup Search Screen | Expand/Collapse | Verify 'Search Result' section is expanded/collapsed on duplicate screen when user clicks on \"CTRL+ E\" button")
    @Test(groups = {"ELEM-156307", "Smoke", "V8", "English", "CI", "Duplicate Search"})
    public void ELEM_156307_CI() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new ClickOnSimpleSearchCheckboxAndClearAllButton()).trigger();
        add(new FillCaseOverviewInfoOnDuplicateSearchFeature(caseOverviewModel)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new ELEM_156307_CI_Impl()).trigger();
    }
}
