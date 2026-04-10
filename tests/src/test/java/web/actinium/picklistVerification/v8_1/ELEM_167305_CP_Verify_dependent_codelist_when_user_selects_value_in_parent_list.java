package web.actinium.picklistVerification.v8_1;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithProceedAnywayFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM_167299_Verify_dependent_codelist_when_user_selects_value_in_parent_list_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM_167305_CP_Verify_dependent_codelist_when_user_selects_value_in_parent_list_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_167305_CP_Verify_dependent_codelist_when_user_selects_value_in_parent_list extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167305_CI() {

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-167305")})
    @Test(description = " v8.1 | CP - Verify Dependent codelist when user selects a value in parent list ",
            groups = {"Actinium_Formal"})

    public void ELEM_167305_CP_Verify_dependent_codelist_when_user_selects_value_in_parent_list() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new ELEM_167305_CP_Verify_dependent_codelist_when_user_selects_value_in_parent_list_Impl()).trigger();


    }
}
