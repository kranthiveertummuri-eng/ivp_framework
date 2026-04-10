package web.beryllium.CI.reporter.v_7;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.beryllium.reporter.ELEM_121510_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_121510_CI_SearchPanelVerifyThatTheUserCanChooseAPreviouslySavedReporter extends NoLoginWebTest {
    private ReportersComponentModel reporterModel;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_121510_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        reporterModel = ReportersComponentModel.builder()
                .contactForCorrespondence("ある")
                .title("Dr")
                //unique First Name is required to get single result when Reporter searching
                .firstName(String.valueOf(System.currentTimeMillis()))
                .middleName("JaneMiddle")
                .lastName("JaneLas")
                .organizationInstitution("JaneOrg")
                .department("JaneDep")
                .streetAddress1("JaneAddr1")
                .streetAddress2("JaneAddr2")
                .city("JaneCity")
                .countryString(CountrySnowflake.JP.getLabelLocalized())
                .stateOfProvince("東京")
                .county("JaneCounty")
                .postalCode("JaneP")
                .qualification("不明")
                .qualificationDetail("不明")
                // unique email is required to find this reporter for deletion
                .email(System.currentTimeMillis() + "@gmail.com")
                .reporterId("RepId")
                .phoneNumber("098")
                .faxNumber("0958")
                .institutionId("21081998")
                .reportSentToHaByReporter("不明")
                .build();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-121510")})
    @Test(groups = {"Beryllium", "ELEM-121510", "Formal", "Regression", "Smoke", "Japan", "V7"},
            description = "CI | Japan - Reporter Browser | Search panel-> Verify that the user can choose a previously saved Reporter")
    public void ELEM_121510_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM_121510_Impl(reporterModel)).trigger();
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod_ELEM_121510_CI() {
        String reporterID = APIPageFactory.getCSRReporterQuery().getReporterIdByEmailAddress(reporterModel.getEmail());
        APIPageFactory.getAPIDelete().deleteSObjectsByListOfIds(List.of(reporterID), TestContext.getAppUser());
    }

}
