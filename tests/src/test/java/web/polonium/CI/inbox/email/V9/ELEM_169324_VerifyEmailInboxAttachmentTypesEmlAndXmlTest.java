package web.polonium.CI.inbox.email.V9;

import data.dto.EmailDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.UploadUniqueFileFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.helpers.CreateEmailInboxThroughAPI;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.StorageFileName.*;

public class ELEM_169324_VerifyEmailInboxAttachmentTypesEmlAndXmlTest extends NoLoginWebTest {
    private EmailDto emailDto;
    File emlFile;
    File xmlFile;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_169324_CI() {
        emailDto = EmailDto.builder().attachmentFileName(CIOMS.getName()).build();
        emlFile = FileUtil.getFileFromEmailAttachmentsByName(EML_FILE);
        xmlFile = FileUtil.getE2BFileByName(R2_FDA);
    }

    @TmsLinks({@TmsLink("ELEM-169324")})
    @Description("[U] Email inbox | Attachment | Verify that Email inbox Allow File Types as .EML & .XML for Manual Upload")
    @Test(groups = {"ELEM-169324", "SmokeV9", "V9", "Inbox", "English", "Regression"})
    public void verifyEmailInboxPageLayoutTest() {
        add(new CreateEmailInboxThroughAPI(emailDto)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInbox_Impl(emailDto.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new UploadUniqueFileFeature(List.of(emlFile, xmlFile))).trigger();
    }
}
