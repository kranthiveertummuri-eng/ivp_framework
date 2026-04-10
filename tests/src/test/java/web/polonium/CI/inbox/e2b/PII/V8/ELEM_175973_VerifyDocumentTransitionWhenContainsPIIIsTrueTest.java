package web.polonium.CI.inbox.e2b.PII.V8;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.SourceGroup;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.caseintake.attachment.VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseintake.StorageFileName.GERMAN_TRANSLATED;
import static utils.FileUtil.getSdModelByFileName;

public class ELEM_175973_VerifyDocumentTransitionWhenContainsPIIIsTrueTest extends NoLoginWebTest {
    SDDto sdDto;
    private AttachmentComponentModel attachmentOriginalComponentModel;
    SDDto getSdModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_175973_CI() {
        sdDto = getSdModelByFileName(GERMAN_TRANSLATED);
        attachmentOriginalComponentModel= AttachmentComponentModel.builder()
                .attachmentName(StringUtils.replace(GERMAN_TRANSLATED.getName(), ".pdf", "_"))
                .build();
        getSdModel = SDDto.builder()
                .translateLanguage("German")
                .build()
                .editOf(sdDto);
    }

    @TmsLinks(@TmsLink("ELEM-175973"))
    @Description("CI | Email Inbox | \"Contains PII\" = True | Documents transitioning from Inbox --> intake has correct value on \"Contains PII\" checkbox")
    @Test(groups = {"ELEM-175973", "FormalV8", "RegressionV8", "English", "V8"})
    public void ELEM_175973_VerifyDocumentTransitionWhenContainsPIIIsTrueTest() {
        InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(GERMAN_TRANSLATED, "application/pdf");

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new SendDocumentForProcessingAndTranslatingFeature(globalInbox, getSdModel)).trigger();
        add(new ClassifyDocumentInEphesoftFrameFeature(globalInbox, "Unidentified Form")).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(globalInbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        add(new AcceptSourceGroupFeature(globalInbox, SourceGroup.GROUP1)).trigger();
        add(new VerifyBoxPreviewerFeature(attachmentOriginalComponentModel.getAttachmentName(), false)).trigger();
        add(new VerifyPreviewAccessFeature(attachmentOriginalComponentModel.getAttachmentName(), false)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(globalInbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature(attachmentOriginalComponentModel.getAttachmentName(), true)).trigger();
        add(new Logout_Impl()).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInbox_Impl(globalInbox.getId())).trigger();
        add(new VerifyPreviewAccessFeature(attachmentOriginalComponentModel.getAttachmentName(), true)).trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(globalInbox, UserType.STANDARD_USER);
        add(new NavigateToIntake_Impl(intake.getId())).trigger();
        add(new VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature(attachmentOriginalComponentModel.getAttachmentName(), false)).trigger();
    }
}
