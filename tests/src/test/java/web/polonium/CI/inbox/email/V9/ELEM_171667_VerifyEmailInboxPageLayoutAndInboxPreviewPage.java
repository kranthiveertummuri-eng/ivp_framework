package web.polonium.CI.inbox.email.V9;

import data.constans.UIStrings;
import data.dto.EmailDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyBoxPreviewerFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyFieldsInDocumentViewerPageFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifySDTableColumnsFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.CreateEmailInboxThroughAPI;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.enums.caseintake.StorageFileName.CIOMS;

public class ELEM_171667_VerifyEmailInboxPageLayoutAndInboxPreviewPage extends NoLoginWebTest {
    private List<String> sdColumns;
    private List<String> inboxFields;
    private EmailDto emailDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171667_CI() {
        emailDto = EmailDto.builder().attachmentFileName(CIOMS.getName()).build();
        sdColumns = List.of(UIStrings.FILE_NAME,
                UIStrings.CREATED_DATE,
                UIStrings.DOCUMENT_STATUS);
        inboxFields = List.of(
                UiSheetLabelsFromSnowflake_D_L.FILE_NAME__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.CREATED_DATE__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel(),
                UIStrings.DVR_REPORT,
                UiSheetLabelsFromSnowflake_D_L.DOCUMENT_STATUS__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.CONTAINS_PII__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.ADD_TO_ALL_GROUPS__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.INVALID_JUSTIFICATION__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.IS_REDACTED__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.REASON__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.DOCUMENT_VALIDITY__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.STATUS_DESCRIPTION__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.E2B_FILE_TYPE__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.GROUP_NAME__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT_DETAILS.getLocalizedLabel()
        );
    }

    @TmsLinks({@TmsLink("ELEM-171667")})
    @Description("Full IVP - True | Email-inbox | Verify the email Inbox Landing page & inbox preview page Columns & Labels")
    @Test(groups = {"ELEM-171667", "SmokeV9", "V9", "Inbox", "English", "Regression"})
    public void verifyEmailInboxPageLayoutTest() {
        add(new CreateEmailInboxThroughAPI(emailDto)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInbox_Impl(emailDto.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifySDTableColumnsFeature(sdColumns)).trigger();
        add(new VerifyFieldsInDocumentViewerPageFeature(CIOMS.getName(), inboxFields)).trigger();
        add(new VerifyBoxPreviewerFeature(CIOMS.getName(), false)).trigger();
    }
}
