package web.caseintake.intakeitems.ELEM_100089;

import com.codeborne.selenide.Selenide;
import data.dto.CaseCompareDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.UpdateCaseIntakeStatusFeature;
import domain.web.featuresimpl.caseprocessing.CaseMergeFeature;
import domain.web.featuresimpl.caseprocessing.ChangeOwnerFromCaseRecordFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import repository.user.ConsumerUserDataRepo;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;

import static data.enums.caseintake.ItemStatus.PENDING_AS_FOLLOWUP;
import static data.enums.caseintake.StorageFileName.R2_FDA_MULTIPLE_ICSR;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class MarkingR2FDAMultipleIcsrAsSuspectedFollowUpTest extends CIBaseWebTest {
    InboxComponentModel inboxItemModel;
    List<InboxComponentModel> intakeList;
    @TmsLinks({@TmsLink("ELEM-104597")})
    @Description("E2B R2 | Multiple ICSR - Verify Positive ACK generation when marking third intake as 'Create Follow up' on FCCM (CP) screen (Full IVP)")
    @Test(groups= {"Regression"})
    public void markingR2FDAMultipleIcsrAsSuspectedFollowUpTest() {
        File file = getUniqueE2bR2Form(R2_FDA_MULTIPLE_ICSR);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger();
        Selenide.sleep(10000);
        intakeList = SOQLHelpers.getIntakesByInboxId(inboxItemModel.getId());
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
        add(new ChangeOwnerFromCaseRecordFeature(caseModel, AppUser.CASE_PROCESSING_SUPERVISOR.getName()))
                .add(new CaseMergeFeature(caseModel))
                .triggerCP(userCP);
        Selenide.sleep(20000);
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName()))
                .triggerCI(AppUser.US_GLOBAL_INTAKE_USER_1);
    }

    private InboxComponentModel getInboxModel(int index) {
        return InboxComponentModel.builder()
                .id(intakeList.get(index).getId())
                .intakeItem(intakeList.get(index).getIntakeItem())
                .build();
    }
    private CaseCompareDto getCaseCompareModel(){
        return CaseCompareDto.builder()
                .relationship("Suspected Follow Up")
                .justification("Incoming file is not related to existing case selected")
                .intakeStatus(PENDING_AS_FOLLOWUP)
                .build();
    }
}
