package web.beryllium.CI.queryletter.v_8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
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

public class ELEM_153894_CI extends NoLoginWebTest {
    private final String toEmail = "toemail@gmail.com";
    private final String ccEmail = "ccemail@gmail.com";
    private final String bccEmail = "bccemail@gmail.com";
    private final String emailBody = "Body";
    private final String emailSubject = "Subject";
    private IntakeComponentModel intakeModel;
    private QueryLetterComponentModel queryLetterModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153894_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-153894")})
    @Test(groups = {"Beryllium", "ELEM-153894", "English", "Formal", "V8"},
            alwaysRun = true, description = "CI | Query letter | Verify user is able to see correct details saved in query letter draft")
    public void ELEM153894_CI() {
        queryLetterModel = QueryLetterComponentModel.builder()
                .from(APIPageFactory.getUserQuery().getUserEmail(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .to(toEmail)
                .cc(ccEmail)
                .bcc(bccEmail)
                .subject(emailSubject)
                .emailBody(emailBody)
                .build();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new SaveQueryLetterAndCloseQueryLetterTabFeature(queryLetterModel)).trigger();
        add(new VerifyQueryLetterDetailsInQlDetailsFeature(queryLetterModel)).trigger();
    }
}
