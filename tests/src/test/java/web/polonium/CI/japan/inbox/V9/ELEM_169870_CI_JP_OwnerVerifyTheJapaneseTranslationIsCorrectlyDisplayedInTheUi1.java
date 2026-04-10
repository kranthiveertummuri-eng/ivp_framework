package web.polonium.CI.japan.inbox.V9;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.ItemsCategory;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.api.FindAndRememberInvalidIntakeFeature;
import domain.web.featuresimpl.api.FindAndRememberRandomInboxFeature;
import domain.web.featuresimpl.api.FindAndRememberRandomIntakeFeature;
import domain.web.featuresimpl.caseintake.inboxitems.*;
import domain.web.featuresimpl.caseintake.intakeitems.ELEM_169870_VerifyOwnerJapaneseTranslationsOnIntakeListFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeWorklistFeature;
import domain.web.featuresimpl.caseintake.intakeitems.SearchForIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeListViewColumnsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.Collections;
import java.util.List;

public class ELEM_169870_CI_JP_OwnerVerifyTheJapaneseTranslationIsCorrectlyDisplayedInTheUi1 extends NoLoginWebTest {

    private final String worklistName = "ELEM_169870_Worklist";
    private List<String> columnsToVerify;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169870_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        columnsToVerify = List.of(
                LocalizationUtils.translate(UIStrings.OWNER_FIRST_NAME),
                LocalizationUtils.translate(UIStrings.OWNER_LAST_NAME),
                LocalizationUtils.translate(UIStrings.OWNER_FULL_NAME),
                LocalizationUtils.translate(UIStrings.OWNER_ALIAS));
    }

    @TmsLinks({@TmsLink("ELEM-169870")})
    @Description("CI | JP | Owner | Verify the Japanese translation is correctly displayed in the UI - 1")
    @Test(enabled = true, groups = {"ELEM-169870", "Japan", "V9", "Formal", "Polonium"})
    public void ELEM_169870_CI_JP_OwnerVerifyTheJapaneseTranslationIsCorrectlyDisplayedInTheUi1() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new OpenInboxWorklistFeature(ItemsCategory.GENERAL.getCategory())).trigger();
        add(new CreateWorklistFeature(worklistName)).trigger();
        add(new AddFieldsToDisplayInWorklistFeature(columnsToVerify)).trigger();
        add(new VerifyInboxListViewColumnsFeature(worklistName, columnsToVerify)).trigger();

        add(new FindAndRememberRandomInboxFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR)).trigger();
        add(new SearchForInboxFeature(InboxComponentModel.builder().inboxItem(TestContext.getInboxNumber()).build())).trigger();
        add(new ELEM_169870_VerifyOwnerJapaneseTranslationsOnInboxListFeature(TestContext.getInboxNumber(), TestContext.getInboxId())).trigger();

        add(new OpenIntakeWorklistFeature(ItemsCategory.GENERAL.getCategory())).trigger();
        add(new CreateWorklistFeature(worklistName)).trigger();
        add(new AddFieldsToDisplayInWorklistFeature(columnsToVerify)).trigger();
        add(new VerifyIntakeListViewColumnsFeature(worklistName, columnsToVerify)).trigger();

        add(new FindAndRememberRandomIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR)).trigger();
        add(new SearchForIntakeFeature(InboxComponentModel.builder().intakeItem(TestContext.getIntakeNumber()).build())).trigger();
        add(new ELEM_169870_VerifyOwnerJapaneseTranslationsOnIntakeListFeature(TestContext.getIntakeNumber(), TestContext.getIntakeId())).trigger();

    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod_ELEM_169870_CI() {
        add(new OpenInboxWorklistFeature(worklistName)).trigger();
        add(new DeleteWorklistFeature()).trigger();

        add(new OpenIntakeWorklistFeature(worklistName)).trigger();
        add(new DeleteWorklistFeature()).trigger();
    }

}
