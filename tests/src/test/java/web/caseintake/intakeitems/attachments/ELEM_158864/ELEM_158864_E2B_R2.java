package web.caseintake.intakeitems.attachments.ELEM_158864;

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

public class ELEM_158864_E2B_R2 extends NoLoginWebTest {

    private AttachmentComponentModel attachmentUploadedOriginalComponentModel;
    private AttachmentComponentModel attachmentUploadedModifiedComponentModel;
    private AttachmentComponentModel attachmentSourceRedactedOriginalStateComponentModel;
    private AttachmentComponentModel attachmentSourceUnredactedOriginalStateComponentModel;
    private String attachmentFilePath;
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("ELEM-147080_E2B R2-1")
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

        attachmentSourceRedactedOriginalStateComponentModel = AttachmentComponentModel.builder()
                .attachmentName(UIStrings.REDACTED)
                .containsPII(false)
                .build();

        attachmentSourceUnredactedOriginalStateComponentModel = AttachmentComponentModel.builder()
                .attachmentName(UIStrings.UNREDACTED)
                .containsPII(true)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-158864")})
    @Test(groups = {"ELEM-158864", "SmokeV8", "English", "V8"},
            description = "[U]Intake | Attachments | Verify the SD grid and will no longer be available the source documents")
    public void ELEM158864_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();

        add(new VerifyIfSourceDocumentGridIsPresentFeature(false));

        // Source attachment
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(DocumentTypeSnowflake.SOURCE_ICSR_XML.getLabelLocalized(), false)).trigger();
        add(new VerifyIfAttachmentMarkAsInvalidAndEditButtonsAreAvailableFromCasePageFeature(UIStrings.REDACTED, true)).trigger();
        add(new VerifyIfAttachmentMarkAsInvalidAndEditButtonsAreAvailableFromCasePageFeature(UIStrings.UNREDACTED, true)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentSourceRedactedOriginalStateComponentModel)).trigger();
        add(new VerifyAttachmentFieldsFromCasePageFeature(attachmentSourceUnredactedOriginalStateComponentModel)).trigger();

        // Uploaded attachment
        add(new CreateAttachmentFromCasePageFeature(attachmentUploadedOriginalComponentModel, attachmentFilePath)).trigger();
        add(new VerifyIfAttachmentEditButtonsIsEnabledOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true)).trigger();
        add(new VerifyIfAttachmentDeleteButtonsIsEnabledOnCasePageFeature(attachmentUploadedOriginalComponentModel.getAttachmentName(), true)).trigger();

        add(new VerifyThatAttachmentCanBeMarkedAsInvalidFeature(attachmentUploadedModifiedComponentModel.getAttachmentName())).trigger();
    }

}