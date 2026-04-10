package web.polonium.CI.attachments.V9;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.FileUtil;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.StorageFileName.*;
import static utils.E2bFormUtil.getUniqueE2bPviForm;

public class ELEM_169349_VerifyEMLAndXMLFileUploadE2BTest extends NoLoginWebTest {
    File emlSdDto;
    File xmlSdDto;
    InboxComponentModel inbox;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169349_CI() {
        emlSdDto = FileUtil.getFileFromEmailAttachmentsByName(EML_FILE);
        xmlSdDto = FileUtil.getE2BFileByName(R2_FDA);
    }
    @TmsLinks({@TmsLink("ELEM-169349")})
    @Description("[U] E2B inbox | Attachment | Verify that E2B inbox Allow File Types as .EML & .XML for Manual Upload")
    @Test(groups = {"ELEM-169349", "SanityV9", "English"})
    public void eLEM_169349_VerifyEMLAndXMLFileUploadE2BTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        File file = getUniqueE2bPviForm(E2B_PVI_FULL);
        inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        TestContext.setAppUser(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId()))
                .add(new UploadUniqueFileFeature(List.of(emlSdDto, xmlSdDto)))
                .trigger();
    }
}