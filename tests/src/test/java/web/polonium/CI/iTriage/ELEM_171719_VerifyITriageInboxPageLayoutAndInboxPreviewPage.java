package web.polonium.CI.iTriage;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static utils.E2bFormUtil.getUniqueE2bR3Form;

public class ELEM_171719_VerifyITriageInboxPageLayoutAndInboxPreviewPage extends NoLoginWebTest {
    private List<String> sdColumns;
    private List<String> inboxFields;
    private InboxComponentModel iTriageInboxItemModel;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_171719_CI() {

        File file = getUniqueE2bR3Form("R3-ITriage.xml");
        iTriageInboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        sdColumns = List.of(UIStrings.FILE_NAME,
                UIStrings.SAFETY_REPORT_ID,
                UIStrings.COMPANY_NUMBER,
                UIStrings.PRIMARY_EVENT,
                UIStrings.PRIMARY_SUSPECT_PRODUCT,
                UIStrings.FORMULATION,
                UIStrings.GENERIC_NAME,
                UIStrings.PRIMARY_REPORTER_COUNTRY,
                UIStrings.DOCUMENT_STATUS,
                UIStrings.TRIAGE_STATUS);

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
                UiSheetLabelsFromSnowflake_D_L.GROUP_NAME__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT_DETAILS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.STORAGE_FILE_TYPE__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.SAFETY_REPORT_ID__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.COMPANY_NUMBER__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.PRIMARY_EVENT__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.PRIMARY_SUSPECT_PRODUCT__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.FORMULATION__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_D_L.GENERIC_NAME__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.PRIMARY_REPORTER_COUNTRY__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel(),
                UIStrings.AUTO_REJECT_REASON,
                UiSheetLabelsFromSnowflake_M_Z.REJECTION_JUSTIFICATION__INBOX_NUMBER_SD_SCREENGLOBAL__REJECTION_JUSTIFICATION.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_M_Z.TRIAGE_STATUS__INBOX_NUMBER_SD_SCREENGLOBAL__SOURCE_DOCUMENT.getLocalizedLabel());
    }

    @TmsLinks({@TmsLink("ELEM-171719")})
    @Description("Full IVP - True | iTriage-iTriageInboxItemModel | Verify the iTriage Inbox Landing page & iTriageInboxItemModel preview page Columns & Labels")
    @Test(groups = {"ELEM-171719", "Formal", "V9", "Inbox", "English"})
    public void verifyITriageInboxPageLayoutTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_USER1, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInbox_Impl(iTriageInboxItemModel.getId())).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(iTriageInboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER)).trigger();
        add(new VerifySDTableColumnsFeature(sdColumns)).trigger();
        add(new VerifyFieldsInDocumentViewerPageFeature(iTriageInboxItemModel.getFileName(), inboxFields)).trigger();
        add(new VerifyBoxPreviewerFeature(iTriageInboxItemModel.getFileName(), false)).trigger();
    }
}
