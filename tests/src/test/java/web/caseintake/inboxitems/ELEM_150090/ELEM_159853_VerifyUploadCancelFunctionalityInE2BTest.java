package web.caseintake.inboxitems.ELEM_150090;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.FileUtil;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.StorageFileName.CIOMS;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class ELEM_159853_VerifyUploadCancelFunctionalityInE2BTest extends NoLoginWebTest {
    File manualSdDto;
    InboxComponentModel inbox;

    @TmsLinks({@TmsLink("ELEM-159853")})
    @Description("E2B Flow | Inbox | Verify user is able to cancel upload of SD document to inbox")
    @Test(groups = {"ELEM-159853", "FormalV8", "RegressionV8"})
    public void eLEM_159853_VerifyUploadCancelFunctionalityInE2BTest() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        File file = getUniqueE2bR2Form();
        inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        manualSdDto = FileUtil.getFileFromEmailAttachmentsByName(CIOMS);
        TestContext.setAppUser(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId()))
                .add(new VerifyUploadFileCancelFeature(false, List.of(manualSdDto)))
                .trigger();
    }
}