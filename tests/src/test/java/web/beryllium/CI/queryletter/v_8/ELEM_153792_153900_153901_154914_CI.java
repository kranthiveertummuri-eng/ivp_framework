package web.beryllium.CI.queryletter.v_8;

import data.SystemProperties;
import data.enums.AppUser;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.queryletter.SaveQueryLetterAndCloseQueryLetterTabFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.query_letter.ELEM_153792_153900_153901_154914_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.QueryLetterComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_153792_153900_153901_154914_CI extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private QueryLetterComponentModel queryLetterModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_154914_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

    }


    @TmsLinks({@TmsLink("ELEM-153792"), @TmsLink("ELEM-153900"), @TmsLink("ELEM-153901"), @TmsLink("ELEM-154914")})
    @Test(groups = {"Beryllium", "ELEM-153792","ELEM-153900","ELEM-153901","ELEM-154914", "English", "V8", "Formal", "Sanity"},
            description = "CI | Query letter | Verify when user clicks on 'No' for confirmation of query letter draft deletion, then the confirmation window is closed and the saved draft is not deleted")
    public void ELEM_153792_153900_153901_154914_CI() {
        queryLetterModel = QueryLetterComponentModel.builder()
                .from(APIPageFactory.getUserQuery().getUserEmail(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .cc(SystemProperties.EMAILINTAKE_FROMEMAILADDRESS)
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new SaveQueryLetterAndCloseQueryLetterTabFeature(queryLetterModel)).trigger();
        add(new ELEM_153792_153900_153901_154914_Impl()).trigger();
    }

}