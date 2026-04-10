package web.polonium.CI.japan.inbox.V9;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.ItemsCategory;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyInboxListViewColumnsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ELEM_169873_VerifyRandomInboxSummaryJapaneseTranslationFeature;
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

import java.util.Collections;

public class ELEM_169873_CI_JP_InboxAndIntakeVerifyTheJapaneseTranslationIsCorrectlyDisplayedInTheUi2 extends NoLoginWebTest {

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169873_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
    }

    @TmsLinks({@TmsLink("ELEM-169873")})
    @Description("Inbox and Intake | Verify the Japanese translation is correctly displayed in the UI - 2")
    @Test(groups = {"ELEM-169873", "Japan", "V9", "Formal", "Polonium"})
    public void ELEM_169873_CI_JP_InboxAndIntakeVerifyTheJapaneseTranslationIsCorrectlyDisplayedInTheUi2() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();

        add(new VerifyInboxListViewColumnsFeature(ItemsCategory.GENERAL, Collections.singletonList(LocalizationUtils.translate(UIStrings.INBOX_ITEM_NO)))).trigger();
        add(new VerifyInboxListViewColumnsFeature(ItemsCategory.MY, Collections.singletonList(LocalizationUtils.translate(UIStrings.INBOX_ITEM_NO)))).trigger();
        add(new VerifyInboxListViewColumnsFeature(ItemsCategory.ACCEPTED, Collections.singletonList(LocalizationUtils.translate(UIStrings.INBOX_ITEM_NO)))).trigger();
        add(new VerifyInboxListViewColumnsFeature(ItemsCategory.TRIAGE, Collections.singletonList(LocalizationUtils.translate(UIStrings.INBOX_ITEM_NO)))).trigger();

        add(new ELEM_169873_VerifyRandomInboxSummaryJapaneseTranslationFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR)).trigger();

        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.GENERAL, Collections.singletonList(LocalizationUtils.translate(UIStrings.INTAKE_ITEM_NO)))).trigger();
        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.MY, Collections.singletonList(LocalizationUtils.translate(UIStrings.INTAKE_ITEM_NO)))).trigger();
        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.INVALID, Collections.singletonList(LocalizationUtils.translate(UIStrings.INTAKE_ITEM_NO)))).trigger();
        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.ARCHIVED, Collections.singletonList(LocalizationUtils.translate(UIStrings.INTAKE_ITEM_NO)))).trigger();
        add(new VerifyIntakeListViewColumnsFeature(ItemsCategory.COMPLETED, Collections.singletonList(LocalizationUtils.translate(UIStrings.INTAKE_ITEM_NO)))).trigger();

    }

}
