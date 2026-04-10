package web.caseintake.inboxitems.ELEM_150175;

import data.constans.UIErrors;
import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyBulkOwnerChangeErrorFeature;
import domain.web.featuresimpl.caseintake.inboxitems.VerifyMultipleInboxBulkOwnerChangeFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.listviews.VerifyInvalidJustificationColumnValueFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.RandomUtil;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import static utils.E2bFormUtil.*;
import static utils.FileUtil.getFileByName;

public class ELEM_152325_VerifyBulkOwnerAssignmentForInboxInDifferentStatusesTest extends NoLoginWebTest {
    InboxComponentModel invalidInboxItemModel;
    InboxComponentModel acceptedItemModel;
    InboxComponentModel newInboxItemModel;
    InboxComponentModel inProgressInboxItemModel;
    InboxComponentModel duplicateInboxItemModel;
    InboxComponentModel inboxItemModel;
    AppUser usIntakeUser = AppUser.US_GLOBAL_INTAKE_USER_1;
    AppUser usSupUser = AppUser.CASE_INTAKE_US_SUPERVISOR;
    File renamedFile;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_152325_CI() {
        invalidInboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(getUniqueE2bR2PlusForm(StorageFileName.R2_PLUS_DTD_XSD_EXCEPTION));
        File inputFile = getUniqueE2bR2NewForm();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName(inputFile.getName());
        renamedFile = new File(String.format("target/%s.xml", RandomUtil.getRandomString()));
        file.renameTo(renamedFile);
        acceptedItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(getUniqueE2bR2PlusForm());
        newInboxItemModel = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        inProgressInboxItemModel = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
    }

    @TmsLinks({@TmsLink("ELEM-152325")})
    @Test(groups = {"ELEM-152325", "SanityV8", "V8"},
            description = "CI | Inbox | Email & E2B | Bulk Owner Assignment | Inbox Status | Verify Bulk owner change with different Inbox statuses")
    public void ELEM_152325_CI() {
        add(new LoginAndSwitchApp_Impl(usIntakeUser, SfAppName.CASE_INTAKE)).trigger();
        add(new ChangeOwnerFromRecordFeature(inProgressInboxItemModel, usIntakeUser.getName())).trigger();
        add(new NavigateToInbox_Impl(newInboxItemModel.getId())).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(invalidInboxItemModel, DocumentExtractionStatusCIIB.XML_VAL_FAILED, UserType.STANDARD_USER)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(acceptedItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        add(new AcceptAllGroupsFeature(acceptedItemModel)).trigger();
        duplicateInboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(renamedFile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(duplicateInboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        add(new Logout_Impl()).trigger();
        add(new LoginAndSwitchApp_Impl(usSupUser, SfAppName.CASE_INTAKE)).trigger();
        add(new VerifyMultipleInboxBulkOwnerChangeFeature(ItemsCategory.GENERAL, inboxList(), usSupUser.getName())).trigger();
        add(new VerifyBulkOwnerChangeErrorFeature(verificationModel(), 3)).trigger();
        add(new VerifyInvalidJustificationColumnValueFeature(newInboxItemModel.getInboxItem(), "Assignee", usSupUser.getName())).trigger();
        add(new VerifyInvalidJustificationColumnValueFeature(inProgressInboxItemModel.getInboxItem(), "Assignee", usSupUser.getName())).trigger();
    }
    public List<InboxComponentModel> inboxList() {
        List<InboxComponentModel> inboxList = new ArrayList<>();
        inboxList.add(invalidInboxItemModel);
        inboxList.add(duplicateInboxItemModel);
        inboxList.add(acceptedItemModel);
        inboxList.add(newInboxItemModel);
        inboxList.add(inProgressInboxItemModel);
        return inboxList;
    }
private Map<String, String> verificationModel(){
    Map<String,String> verificationMap = new HashMap<>();
    verificationMap.put(acceptedItemModel.getInboxItem(), UIErrors.OWNER_CANNOT_BE_CHANGED_FOR_BULK_ACCEPTED_INBOX_STATUS);
    verificationMap.put(invalidInboxItemModel.getInboxItem(),UIErrors.OWNER_CANNOT_BE_CHANGED_FOR_BULK_INVALID_INBOX_STATUS);
    verificationMap.put(duplicateInboxItemModel.getInboxItem(), UIErrors.OWNER_CANNOT_BE_CHANGED_FOR_BULK_DUPLICATE_INBOX_STATUS);
    return verificationMap;
}
}
