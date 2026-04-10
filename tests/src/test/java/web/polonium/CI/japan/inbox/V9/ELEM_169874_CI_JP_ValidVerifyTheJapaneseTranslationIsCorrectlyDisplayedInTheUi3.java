package web.polonium.CI.japan.inbox.V9;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.ItemsCategory;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.api.FindAndRememberInvalidIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ELEM_169874_MarkIntakeValidVerifyJapaneseTranslationsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntakeAndAssignToSelfItemFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToWorkListForIntake;
import domain.web.featuresimpl.caseintake.listviews.ELEM_169874_VerifyMarkAsValidTranslationToJapaneseOnInvalidIntakesListFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_169874_CI_JP_ValidVerifyTheJapaneseTranslationIsCorrectlyDisplayedInTheUi3 extends NoLoginWebTest {


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169874_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
    }

    @TmsLinks({@TmsLink("ELEM-169874")})
    @Description("CI | JP | Valid | Verify the Japanese translation is correctly displayed in the UI - 3")
    @Test(groups = {"ELEM-169874", "Japan", "V9", "Formal", "Polonium"})
    public void ELEM_169874_CI_JP_InvalidVerifyTheJapaneseTranslationIsCorrectlyDisplayedInTheUi4() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new FindAndRememberInvalidIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR)).trigger();
        add(new NavigateToIntakeAndAssignToSelfItemFeature(TestContext.getIntakeId())).trigger();
        add(new ELEM_169874_MarkIntakeValidVerifyJapaneseTranslationsFeature()).trigger();
        add(new NavigateToWorkListForIntake(ItemsCategory.INVALID)).trigger();
        add(new ELEM_169874_VerifyMarkAsValidTranslationToJapaneseOnInvalidIntakesListFeature()).trigger();

    }
}