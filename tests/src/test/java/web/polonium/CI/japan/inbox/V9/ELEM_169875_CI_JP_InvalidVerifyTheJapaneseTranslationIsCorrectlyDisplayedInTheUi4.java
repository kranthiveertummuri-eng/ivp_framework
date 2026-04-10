package web.polonium.CI.japan.inbox.V9;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.ItemsCategory;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ELEM_169875_MarkIntakeInvalidVerifyJapaneseTranslationsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntakeAndAssignToSelfItemFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.Collections;

public class ELEM_169875_CI_JP_InvalidVerifyTheJapaneseTranslationIsCorrectlyDisplayedInTheUi4 extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169875_CI() {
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

    @TmsLinks({@TmsLink("ELEM-169875")})
    @Description("CI | JP | Invalid | Verify the Japanese translation is correctly displayed in the UI - 4")
    @Test(groups = {"ELEM-169875", "Japan", "V9", "Formal", "Polonium"})
    public void ELEM_169875_CI_JP_InvalidVerifyTheJapaneseTranslationIsCorrectlyDisplayedInTheUi4() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntakeAndAssignToSelfItemFeature(intakeModel.getIntakeId())).trigger();
        add(new ELEM_169875_MarkIntakeInvalidVerifyJapaneseTranslationsFeature()).trigger();
        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.INVALID, Collections.singletonList(LocalizationUtils.translate(UIStrings.JUSTIFICATION)))).trigger();

    }
}