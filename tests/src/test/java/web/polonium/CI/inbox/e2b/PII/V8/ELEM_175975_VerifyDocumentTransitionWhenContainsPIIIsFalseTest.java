package web.polonium.CI.inbox.e2b.PII.V8;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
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

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.FileUtil.getSdModelByFileName;

public class ELEM_175975_VerifyDocumentTransitionWhenContainsPIIIsFalseTest extends NoLoginWebTest {
    SDDto sdDto;
    private AttachmentComponentModel attachmentOriginalComponentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_175975_CI() {
        sdDto = getSdModelByFileName(CIOMS);
        attachmentOriginalComponentModel= AttachmentComponentModel.builder()
                .attachmentName(StringUtils.replace(CIOMS.getName(), ".pdf", "_"))
                .build();
    }

    @TmsLinks(@TmsLink("ELEM-175975"))
    @Description("CI | Email Inbox | \"Contains PII\" = False | Documents transitioning from Inbox --> intake has correct value on \"Contains PII\" checkbox")
    @Test(groups = {"ELEM-175975", "FormalV8", "RegressionV8", "English", "V8"})
    public void ELEM_175975_VerifyDocumentTransitionWhenContainsPIIIsFalseTest() {
        InboxComponentModel globalInbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromRecordFeature(globalInbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new ValidateDocumentInEphesoftFrameFeature(globalInbox, sdDto)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(globalInbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        add(new AcceptSourceGroupFeature(globalInbox, GROUP1)).trigger();
        add(new VerifyPreviewAccessFeature(attachmentOriginalComponentModel.getAttachmentName(), false)).trigger();
        add(new VerifyBoxPreviewerFeature(attachmentOriginalComponentModel.getAttachmentName(), false)).trigger();
        add(new ChangeOwnerFromIntakeRecordFeature(globalInbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName())).trigger();
        add(new VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature(attachmentOriginalComponentModel.getAttachmentName(), true)).trigger();
        add(new Logout_Impl()).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInbox_Impl(globalInbox.getId())).trigger();
        add(new VerifyPreviewAccessFeature(attachmentOriginalComponentModel.getAttachmentName(), false)).trigger();
        add(new VerifyBoxPreviewerFeature(attachmentOriginalComponentModel.getAttachmentName(), false)).trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(globalInbox, UserType.STANDARD_USER);
        add(new NavigateToIntake_Impl(intake.getId())).trigger();
        add(new VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature(attachmentOriginalComponentModel.getAttachmentName(), true)).trigger();
    }
}
