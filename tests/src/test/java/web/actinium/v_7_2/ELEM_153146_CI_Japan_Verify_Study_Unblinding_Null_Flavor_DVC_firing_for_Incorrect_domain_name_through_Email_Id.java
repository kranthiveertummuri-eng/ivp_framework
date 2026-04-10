package web.actinium.v_7_2;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.reporter.ClickEditIconOnReporterInGridEnterInvalidEmailAndVerifyWarning_Impl;
import domain.web.featuresimpl.caseintake.reporter.CreateReporterThroughUI_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ReportersComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_153146_CI_Japan_Verify_Study_Unblinding_Null_Flavor_DVC_firing_for_Incorrect_domain_name_through_Email_Id extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;

    private ReportersComponentModel reporterModel;
    private String reporterName;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153146_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);


        reporterModel = ReportersComponentModel.builder()
                .title(LocalizationUtils.translate(UIStrings.MASKED))
                .titleNullFlavor(true)
                .firstName(LocalizationUtils.translate(UIStrings.MASKED))
                .firstNameNullFlavor(true)
                .middleName(LocalizationUtils.translate(UIStrings.MASKED))
                .middleNameNullFlavor(true)
                .lastName(LocalizationUtils.translate(UIStrings.MASKED))
                .lastNameNullFlavor(true)
                .build();

        reporterName = "伏せられている 伏せられている 伏せられている 伏せられている";

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-153146")})
    @Test(description = "Japan | Verify Study Unblinding/Null Flavor/DVC firing for Incorrect domain name through Email Id",
            groups = {"ELEM-153146", "Smoke", "Japan"})
    public void ELEM_153146_CI_Japan_Verify_Study_Unblinding_Null_Flavor_DVC_firing_for_Incorrect_domain_name_through_Email_Id() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new CreateReporterThroughUI_Impl(reporterModel)).trigger();
        add(new ClickEditIconOnReporterInGridEnterInvalidEmailAndVerifyWarning_Impl(reporterName)).trigger();

    }
}
