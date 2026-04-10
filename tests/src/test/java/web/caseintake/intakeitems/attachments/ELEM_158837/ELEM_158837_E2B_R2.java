package web.caseintake.intakeitems.attachments.ELEM_158837;

import data.SystemProperties;
import data.constans.UIStrings;
import data.dto.AttachmentFieldsBooleanDto;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.AttachmentComponentModel;
import data.picklists.DocumentTypeSnowflake;
import domain.web.featuresimpl.caseintake.attachment.*;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_158837_E2B_R2 extends NoLoginWebTest {

    private AttachmentComponentModel attachmentUploadedOriginalComponentModel;
    private AttachmentComponentModel attachmentUploadedModifiedComponentModel;
    private String attachmentFilePath;
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2-FDA-ELEM-111845")
            .build();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158856_CI() {
        attachmentFilePath = SystemProperties.EMAIL_ATTACHMENTS_FOLDER_PATH + StorageFileName.CIOMS.getName();

        attachmentUploadedOriginalComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .containsPII(false)
                .build();

        attachmentUploadedModifiedComponentModel = AttachmentComponentModel.builder()
                .attachmentName(StorageFileName.CIOMS.getName())
                .containsPII(true)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-158837")})
    @Test(groups = {"ELEM-158837", "Smoke", "English", "V8"},
            description = "[U]Intake | Attachments | Verify the PII restricted user for the attachments section")
    public void ELEM_158837_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new ChangeOwnerFromRecordFeature(AppUser.US_GLOBAL_INTAKE_USER_2.getName()));
        add(new LoginAnotherUserFeature(AppUser.US_GLOBAL_INTAKE_USER_2));
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();

        // Uploaded attachment
        add(new CreateAttachmentFromCasePageFeature(attachmentUploadedOriginalComponentModel, attachmentFilePath)).trigger();
        add(new VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true)).trigger();

        add(new EditAttachmentFromCasePageFeature(attachmentUploadedModifiedComponentModel)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), false)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), false)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentUploadedModifiedComponentModel)).trigger();
        add(new VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), false)).trigger();

        // Source attachment
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(UIStrings.REDACTED, true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(UIStrings.REDACTED, false)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(UIStrings.UNREDACTED, false)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(UIStrings.UNREDACTED, false)).trigger();
        add(new VerifyIfAttachmentMarkAsInvalidAndEditButtonsAreAvailableFromCasePageFeature(UIStrings.REDACTED, true)).trigger();
        add(new VerifyIfAttachmentMarkAsInvalidAndEditButtonsAreAvailableFromCasePageFeature(UIStrings.UNREDACTED, false)).trigger();
        add(new VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature(UIStrings.REDACTED, true)).trigger();
        add(new VerifyIfAttachmentPreviewIsAvailableFromCasePageFeature(UIStrings.UNREDACTED, false)).trigger();

    }

}