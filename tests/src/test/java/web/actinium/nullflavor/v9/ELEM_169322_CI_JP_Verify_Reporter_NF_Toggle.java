package web.actinium.nullflavor.v9;

import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.*;
import domain.web.featuresimpl.whole_test.actinium.v9.ELEM_169315_CP_Verify_NF_Toggle_button_Event_Hospitalization_UI_Impl;
import domain.web.featuresimpl.whole_test.actinium.v9.ELEM_169322_JP_CI_Verify_NF_Toggle_button_Reporter_UI_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_169322_CI_JP_Verify_Reporter_NF_Toggle extends NoLoginWebTest{

    private IntakeComponentModel intakeModel;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169322_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-169322")})
    @Test(description = "V9 | Japan - CI | Reporter | Verify null flavor toggle button on the UI",
            groups = {"ELEM-169322","Actinium_Formal","Actinium_Japan","v9"})
    public void ELEM_169322_Verify_Reporter_Browser_icon_disabled_upon_NF_Toggle_For_Reporter_Institution_Organization_field() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ELEM_169322_JP_CI_Verify_NF_Toggle_button_Reporter_UI_Impl()).trigger();

    }
}
