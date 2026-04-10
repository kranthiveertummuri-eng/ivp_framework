package web.caseintake.inboxitems.ELEM_158969;

import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyInboxBulkChangeOwnerFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeInboxOwnerFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.ValidateDocumentInEphesoftFrameFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.featuresimpl.salesforce.login.SwitchAppFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR2PlusForm;
import static utils.E2bFormUtil.getUniqueE2bR3FormWithUniqueProduct;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyBulkOwnerAssignmentForInboxTest extends NoLoginWebTest {
    InboxComponentModel inboxItemModelFail;
    InboxComponentModel acceptedItemModelSuccess;
    InboxComponentModel inboxItemModelSuccess;
    InboxComponentModel inboxItemModelFailEmail;
    InboxComponentModel triageInboxSuccess;

    AppUser usUser = AppUser.US_GLOBAL_INTAKE_USER_1;
    AppUser euUser = AppUser.CASE_INTAKE_EU_SUPERVISOR;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_152228_CI() {
        inboxItemModelFail = InboxItemsHelper.InboxItemCompute.createE2BInbox(getUniqueE2bR2PlusForm());
        inboxItemModelSuccess = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        inboxItemModelFailEmail = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        File file = getUniqueE2bR3FormWithUniqueProduct(1, "R3.xml");
        triageInboxSuccess = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        usUser = AppUser.US_GLOBAL_INTAKE_USER_1;
        euUser = AppUser.CASE_INTAKE_EU_SUPERVISOR;
    }

    @TmsLinks({@TmsLink("ELEM-152228")})
    @Test(groups = {"ELEM-152228", "SmokeV8", "V8"},
            description = "CI | Inbox | Bulk Owner Assignment | Worklists -> Verify presence of button, Pop-up and error messages")
    public void ELEM_152228_VerifyBulkOwnerAssignmentForInboxTest() {
        add(new LoginAndSwitchApp_Impl(usUser, SfAppName.CASE_INTAKE)).trigger();
        acceptedItemModelSuccess = InboxItemsHelper.InboxItemCompute.createE2BInbox(getUniqueE2bR2PlusForm());
        add(new ChangeInboxOwnerFeature(acceptedItemModelSuccess.getId(), usUser)).trigger();
        add(new NavigateToInbox_Impl(inboxItemModelSuccess.getId())).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModelFail, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        add(new VerifyInboxBulkChangeOwnerFeature(ItemsCategory.GENERAL, inboxItemModelSuccess, inboxItemModelFail, usUser.getName())).trigger();
        add(new VerifyInboxBulkChangeOwnerFeature(ItemsCategory.RECENTLY_VIEWED, inboxItemModelSuccess, inboxItemModelFail, usUser.getName())).trigger();
        add(new ChangeInboxOwnerFeature(inboxItemModelFailEmail.getId(), usUser)).trigger();
        add(new ValidateDocumentInEphesoftFrameFeature(inboxItemModelFailEmail, getSdModelByFileName(StorageFileName.CIOMS))).trigger();
        add(new ChangeInboxOwnerFeature(inboxItemModelFailEmail.getId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new ChangeInboxOwnerFeature(inboxItemModelSuccess.getId(), usUser)).trigger();
        add(new ValidateDocumentInEphesoftFrameFeature(inboxItemModelSuccess, getSdModelByFileName(StorageFileName.CIOMS))).trigger();
        add(new VerifyInboxBulkChangeOwnerFeature(ItemsCategory.MY, inboxItemModelSuccess, inboxItemModelFailEmail, usUser.getName())).trigger();
        add(new VerifyInboxBulkChangeOwnerFeature(ItemsCategory.ACCEPTED, acceptedItemModelSuccess, inboxItemModelFail, usUser.getName())).trigger();
        add(new LoginAnotherUserFeature(euUser)).trigger();
        add(new SwitchAppFeature(SfAppName.CASE_INTAKE)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(triageInboxSuccess, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER)).trigger();
        File file3 = getUniqueE2bR3FormWithUniqueProduct(1, "R3.xml");
        InboxComponentModel triageInboxFail = InboxItemsHelper.InboxItemCompute.createE2BInbox(file3);
        add(new VerifyInboxBulkChangeOwnerFeature(ItemsCategory.TRIAGE, triageInboxSuccess, triageInboxFail, euUser.getName())).trigger();
    }
}
