package web.beryllium.CI.queryletter.v_8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeIntakeOwnerFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.queryletter.SaveQueryLetterAndCloseQueryLetterTabFeature;
import domain.web.featuresimpl.caseintake.queryletter.VerifyQueryLetterCountInQlWidgetFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.QueryLetterComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_153897_CI extends NoLoginWebTest {
    private final int queryLetterExpectedCountBeforeCaseTransferring = 1;
    private final int queryLetterExpectedCountAfterCaseTransferring = 0;
    private IntakeComponentModel intakeModel;
    private QueryLetterComponentModel queryLetterModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153897_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-153897")})
    @Test(groups = {"Beryllium", "ELEM-153897", "English", "Formal", "V8"},
            alwaysRun = true, description = "CI | Query letter | Verify if ownership of the case gets transferred, then the saved query letter gets deleted")
    public void ELEM153897_CI() {
        queryLetterModel = QueryLetterComponentModel.builder()
                .from(APIPageFactory.getUserQuery().getUserEmail(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new SaveQueryLetterAndCloseQueryLetterTabFeature(queryLetterModel)).trigger();
        add(new VerifyQueryLetterCountInQlWidgetFeature(queryLetterExpectedCountBeforeCaseTransferring)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(InboxComponentModel.builder().id(TestContext.getIntakeId()).intakeItem(TestContext.getIntakeNumber()).build(), AppUser.US_GLOBAL_INTAKE_USER_1.getName())).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new VerifyQueryLetterCountInQlWidgetFeature(queryLetterExpectedCountAfterCaseTransferring)).trigger();
    }
}
