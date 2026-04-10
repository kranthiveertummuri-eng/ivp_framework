package web.caseintake.inboxitems.ELEM_149423;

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

public class ELEM_149423_CI extends NoLoginWebTest {

    private static final String ATTACHMENT_FILE_NAME = "ELEM-122802.pdf";
    private final String noCompanyProductSignal = "無効な会社の製品シグナルがありません";
    private final String noDeviceVarLicensed = "デバイス変数が無効です。 認可済み。";
    private final String compoundedNonValid = "無効な複合無効。";
    private final String notValidAEInformation = "Translation Needed";
    private final String other = "その他";
    private final Map<String, String> inboxInvalidReasons = new HashMap<>();
    private InboxComponentModel inbox;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_149423_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
    }

    @TmsLinks({@TmsLink("ELEM-149423")})
    @Test(groups = {"ELEM-149423", "Japan", "Regression", "Formal", "V7.2"},
            description = "CI | Inbox| Invalid Justification - 3 | Verify whether the Invalid Justification values displays in Japanese in the Invalid Inbox Worklist.")
    public void ELEM_149423_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();

        inbox = InboxItemsHelper.InboxItem.createRealJpEmailInboxItem(ciomsAttachment());
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_COMPANY_PRODUCT_SIGNAL, noCompanyProductSignal, String.format("There is no invalid justification %s on UI", noCompanyProductSignal))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_COMPANY_PRODUCT_SIGNAL)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(inbox.getId()), noCompanyProductSignal);

        inbox = InboxItemsHelper.InboxItem.createRealJpEmailInboxItem(ciomsAttachment());
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NO_DEVICE_VAR_LICENSED, noDeviceVarLicensed, String.format("There is no invalid justification %s on UI", noDeviceVarLicensed))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NO_DEVICE_VAR_LICENSED)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(inbox.getId()), noDeviceVarLicensed);

        inbox = InboxItemsHelper.InboxItem.createRealJpEmailInboxItem(ciomsAttachment());
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.COMPOUNDED_NON_VALID, compoundedNonValid, String.format("There is no invalid justification %s on UI", compoundedNonValid))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.COMPOUNDED_NON_VALID)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(inbox.getId()), compoundedNonValid);

        inbox = InboxItemsHelper.InboxItem.createRealJpEmailInboxItem(ciomsAttachment());
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.NOT_VALID_AE_INFORMATION, notValidAEInformation, String.format("There is no invalid justification %s on UI", notValidAEInformation))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.NOT_VALID_AE_INFORMATION)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(inbox.getId()), notValidAEInformation);

        inbox = InboxItemsHelper.InboxItem.createRealJpEmailInboxItem(ciomsAttachment());
        add(new VerifySnowflakePicklistValueFeature(InvalidJustificationSnowflake.OTHER, other, String.format("There is no invalid justification %s on UI", other))).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new MarkItemAsInvalidAndSaveChangesFeature(InvalidJustificationSnowflake.OTHER, notValidAEInformation)).trigger();
        add(new VerifyInboxStatus(LocalizationUtils.translate(INVALID.getCategory()))).trigger();
        inboxInvalidReasons.put(APIPageFactory.getInboxQuery().getInboxNameByInboxID(inbox.getId()), notValidAEInformation);

        add(new NavigateToWorkListForInbox(GENERAL)).trigger();
        add(new VerifyInvalidJustificationColumnValue(inboxInvalidReasons)).trigger();

    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(ATTACHMENT_FILE_NAME), "application/pdf");
        return ciomsAttachment;
    }
}
