package web.caseintake.inboxitems.ELEM_102150;

import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.chromium.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class CIOnlyR3EMACaseFollowUpCreationTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    InboxComponentModel intake;
    @TmsLinks({@TmsLink("ELEM-152634")})
    @Description("UAT | CI Only | Inbox-Case creation/Follow Up | Verify case and Followup has been created for e2b intake which is having no External id")
    @Test(groups= {"ELEM-152634", "V7.2", "UAT"})
    public void cIOnlyR3EMACaseFollowUpCreationTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.E2B_R3_EMA);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_1);
        intake = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new VerifyCaseMergeScreenDisplayedFeature())
                .add(new ExpandAllSectionsOnCaseCompareFeature())
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .triggerWithoutLogin();
        //Compute API scripts need to be implemented to update the case status
    }
    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-152634-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-152634-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }
    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .itemStatus(ItemStatus.PENDING_AS_FOLLOWUP)
                .build()
                .editOf(intake);
    }
}