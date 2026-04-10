package web.caseintake.inboxitems.ELEM_149421;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import data.picklists.InvalidJustificationSnowflake;
import domain.web.featuresimpl.caseintake.inboxitems.NavigateToWorkListForInbox;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxStatus;
import domain.web.featuresimpl.caseintake.intakeitems.MarkItemAsInvalidAndSaveChangesFeature;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValue;
import domain.web.featuresimpl.db.VerifySnowflakePicklistValueFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.FileUtil;
import utils.LocalizationUtils;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.ItemsCategory.GENERAL;
import static data.enums.caseintake.ItemsCategory.INVALID;

public class ELEM_149421_CI extends NoLoginWebTest {
    private static final String ATTACHMENT_FILE_NAME = "ELEM-122802.pdf";
    private final String noReporter = "報告者が無効です";
    private final String noPatient = "無効な患者なし";
    private final String noAuthorLitOnly = "無効な作成者なし";
    private final String noLitMetaAnalysis = "無効な Lit メタ分析";
    private final String noAEwSpecialSituation = "特殊な状況を伴う無効な有害事象なし";
    private final Map<String, String> inboxInvalidReasons = new HashMap<>();

    private InboxComponentModel inbox;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_149421_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
    }

    @TmsLinks({@TmsLink("ELEM-149421")})
    @Test(groups = {"ELEM-149421", "Japan", "Regression", "Formal", "V7.2"},
            description = "CI | Inbox| Invalid Justification - 2 | Verify whether the Invalid Justification values displays in Japanese in the Invalid Inbox Worklist.")
    public void ELEM_149421_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();

        inbox = InboxItemsHelper.InboxItem.createRealJpEmailInboxItem(ciomsAttachment());
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_REPORTER, noReporter, String.format("There is no invalid justification %s on UI", noReporter))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_REPORTER)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(inbox.getId()), noReporter);

        inbox = InboxItemsHelper.InboxItem.createRealJpEmailInboxItem(ciomsAttachment());
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_PATIENT, noPatient, String.format("There is no invalid justification %s on UI", noPatient))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_PATIENT)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(inbox.getId()), noPatient);

        inbox = InboxItemsHelper.InboxItem.createRealJpEmailInboxItem(ciomsAttachment());
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_AUTHOR_LIT_ONLY, noAuthorLitOnly, String.format("There is no invalid justification %s on UI", noAuthorLitOnly))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_AUTHOR_LIT_ONLY)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(inbox.getId()), noAuthorLitOnly);

        inbox = InboxItemsHelper.InboxItem.createRealJpEmailInboxItem(ciomsAttachment());
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_LIT_META_ANALYSIS, noLitMetaAnalysis, String.format("There is no invalid justification %s on UI", noLitMetaAnalysis))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_LIT_META_ANALYSIS)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(inbox.getId()), noLitMetaAnalysis);

        inbox = InboxItemsHelper.InboxItem.createRealJpEmailInboxItem(ciomsAttachment());
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_AE_W_SPECIAL_SITUATION, noAEwSpecialSituation, String.format("There is no invalid justification %s on UI", noAEwSpecialSituation))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_AE_W_SPECIAL_SITUATION)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(inbox.getId()), noAEwSpecialSituation);


        add(new NavigateToWorkListForInbox(GENERAL)).trigger();
        add(new VerifyInvalidJustificationColumnValue(inboxInvalidReasons)).trigger();
    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(ATTACHMENT_FILE_NAME), "application/pdf");
        return ciomsAttachment;
    }
}
