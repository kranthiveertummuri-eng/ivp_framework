package web.caseintake.inboxitems.ELEM_102150;

import com.codeborne.selenide.Selenide;
import data.dto.CaseCompareDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAcknowledgementDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UpdateCaseIntakeStatusFeature;
import domain.web.featuresimpl.caseprocessing.CaseMergeFeature;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import helpers.EnvironmentHelper;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static data.enums.caseintake.ItemStatus.PENDING_AS_FOLLOWUP;
import static data.enums.caseintake.StorageFileName.R2_FDA_MULTIPLE_ICSR;
import static utils.E2bFormUtil.getUniqueE2bR2NewForm;

public class E2BPartyIDForR2FDACaseFollowUpCreationTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    List<InboxComponentModel> getIntakeList;

    @TmsLinks({@TmsLink("ELEM-111098"), @TmsLink("ELEM-167485")})
    @Description("E2B Party ID | R2 FDA | Case Follow Up Creation")
    @Test(groups = {"ELEM-167485", "ELEM-111098", "Regression", "SmokeV8", "V8", "FullIVP"})
    public void e2BPartyIDForR2FDACaseFollowUpCreationTest() {
        File inputFile = getUniqueE2bR2NewForm(R2_FDA_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger();
        Selenide.sleep(10000);
        getIntakeList = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId(), UserType.STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(0), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(getInboxModel(0)))
                .add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(1), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(getInboxModel(1)))
                .triggerWithoutLogin();
        Selenide.sleep(20000);
        InboxComponentModel intake = getUpdatedIntakeModel();
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        add(new ChangeOwnerFromIntakeRecordFeature(getInboxModel(2), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new UpdateCaseIntakeStatusFeature(getInboxModel(2), caseModel.getCaseNumber(), getCaseCompareModel()))
                .triggerWithoutLogin();
        UserModel userCP = new ConsumerUserDataRepo().getCPSupervisorUser();
        Selenide.sleep(20000);
        add(new ChangeCaseOwnerFeature(caseModel.getId(), AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new CaseMergeFeature(caseModel))
                .triggerCP(userCP);
        Selenide.sleep(20000);
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName()))
                .add(new VerifyAcknowledgementDataFeature(
                        inboxItemModel,
                        ACKStatus.POSITIVE_ACK.getName(),
                        "R2",
                        expectedData(),
                        UserType.STANDARD_USER))
                .triggerCI(AppUser.US_GLOBAL_INTAKE_USER_1);
    }

    private InboxComponentModel getInboxModel(int index) {
        return InboxComponentModel.builder()
                .id(getIntakeList.get(index).getId())
                .intakeItem(getIntakeList.get(index).getIntakeItem())
                .build();
    }

    private CaseCompareDto getCaseCompareModel() {
        return CaseCompareDto.builder()
                .relationship("Suspected Follow Up")
                .justification("Incoming file is not related to existing case selected")
                .intakeStatus(PENDING_AS_FOLLOWUP)
                .build();
    }

    private Map<String, String> expectedData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("ichicsrmessageheader.messagereceiveridentifier", EnvironmentHelper.ENV.getR2FDANewSender());
        expectedData.put("ichicsrmessageheader.messagesenderidentifier", EnvironmentHelper.ENV.getR2FDANewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagereceiveridentifier", EnvironmentHelper.ENV.getR2FDANewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagesenderidentifier", EnvironmentHelper.ENV.getR2FDANewSender());
        return expectedData;
    }
}
