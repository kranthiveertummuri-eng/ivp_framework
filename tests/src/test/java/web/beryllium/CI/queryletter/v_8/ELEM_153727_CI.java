package web.beryllium.CI.queryletter.v_8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.queryletter.SaveQueryLetterAndCloseQueryLetterTabFeature;
import domain.web.featuresimpl.caseintake.queryletter.VerifyQueryLetterDetailsInQlDetailsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.QueryLetterComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_153727_CI extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private QueryLetterComponentModel queryLetterModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153727_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-153727")})
    @Test(groups = {"Beryllium", "ELEM-153727", "English", "Formal", "V8"},
            alwaysRun = true, description = "CI | Query letter | Verify when user navigates to the query letter interface, the previously saved details will populate along with timestamp at which it got saved")
    public void ELEM153727_CI() {
        queryLetterModel = QueryLetterComponentModel.builder()
                .from(APIPageFactory.getUserQuery().getUserEmail(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .status(QueryLetterStatusSnowflake.DRAFT.getLabelLocalized())
                .build();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new SaveQueryLetterAndCloseQueryLetterTabFeature(queryLetterModel)).trigger();
        add(new VerifyQueryLetterDetailsInQlDetailsFeature(queryLetterModel)).trigger();
    }
}
