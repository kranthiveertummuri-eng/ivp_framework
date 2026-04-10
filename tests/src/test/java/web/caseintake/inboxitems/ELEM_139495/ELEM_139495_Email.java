package web.caseintake.inboxitems.ELEM_139495;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.polonium.ELEM_139495_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static utils.FileUtil.getSdModelByFileName;

public class ELEM_139495_Email extends NoLoginWebTest {

    SDDto sdDto;

    @TmsLinks({@TmsLink("ELEM-139495")})
    @Description("Email Inbox | Inbox Date Received- Enhancement | Verify Date Received field renamed to Date Received (GMT) and also displaying GMT date format")
    @Test(groups = {"ELEM-139495", "Smoke", "English", "V8", "SmokeV8"})
    public void ELEM_139495_Email() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem(ciomsAttachment());
        sdDto = getSdModelByFileName(StorageFileName.CIOMS);

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInbox_Impl(inbox.getId())).trigger();
        add(new ELEM_139495_Impl()).trigger();
    }

    private Map<File, String> ciomsAttachment() {
        Map<File, String> ciomsAttachment = new HashMap<>();
        ciomsAttachment.put(FileUtil.getFileFromEmailAttachmentsByName(StorageFileName.CIOMS.getName()), "application/pdf");
        return ciomsAttachment;
    }

}
