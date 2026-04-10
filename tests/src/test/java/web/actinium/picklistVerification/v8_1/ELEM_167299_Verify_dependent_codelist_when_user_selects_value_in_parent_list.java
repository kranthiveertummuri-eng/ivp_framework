package web.actinium.picklistVerification.v8_1;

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
import domain.web.featuresimpl.whole_test.actinium.ELEM_166808_Validate_the_presence_of_field_Gender_Identification_Patient_In_Audit_Trail_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM_167299_Verify_dependent_codelist_when_user_selects_value_in_parent_list_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_167299_Verify_dependent_codelist_when_user_selects_value_in_parent_list extends NoLoginWebTest {
    private  IntakeComponentModel intakeModel;


    @TmsLinks({@TmsLink("ELEM-167299")})
    @Test(description = " v8.1 | CI - Verify Dependent codelist when user selects a value in parent list ",
            groups = {"Actinium", "ELEM-167299", "Formal","V8"})
    public void ELEM_167299_Verify_dependent_codelist_when_user_selects_value_in_parent_list() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ELEM_167299_Verify_dependent_codelist_when_user_selects_value_in_parent_list_Impl()).trigger();
    }
}
