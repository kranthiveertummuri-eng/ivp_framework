package web.Technetium.InboxItem.EmailE2B;

import data.dto.CaseCompareDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseprocessing.CaseMergeFeature;
import domain.web.featuresimpl.caseprocessing.ChangeOwnerFromCaseRecordFeature;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.featuresimpl.technetium.caseintake.inboxitems.VerifyEmailContextImpl;
import domain.web.pageobjects.pages.APIPageFactory;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static data.enums.caseintake.ItemStatus.PENDING_AS_FOLLOWUP;
import static utils.E2bFormUtil.getUniqueEmailE2bForm;

public class ELEM_157286_VerifyAckReceiptsForAllRecipients extends NoLoginWebTest {

    private String emailSubject;
    InboxComponentModel inbox, inboxDup;

    private String subjectTemplate = "Receipt Confirmation of IVP Inbox %s: %s";
    private String bodyTemplateAck1 = "IVP Inbox %s has been created against your reported information and will be processed further.";
    private String bodyTemplateAck2 = "Your case has been successfully received with %s and same has been processed. Please find the acknowledgement attached";

    @TmsLink("ELEM-157286")
    @Description("CI | IVP Acknowledgement of receipts for all the recipients included in the Sender's Email for an E2B attachment (Scenario: Follow-Up Case Creation)")
    @Test(groups = {"Formal", "Smoke"})
    public void ELEM_157286_VerifyAckReceiptsForAllRecipients() {
        File fileDup = getUniqueEmailE2bForm();
        inboxDup = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlow(fileDup);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inboxDup.getId())).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(inboxDup.getId())).trigger();
        String intakeDupId = APIPageFactory.getIntakeQuery().getIntakeIdByInboxId(inboxDup.getId());
        APIPageFactory.getAPIUpdate().changeIntakeOwner(intakeDupId, TestContext.getAppUser());
        IntakeComponentModel intakeModelDup = IntakeComponentModel.builder()
                .id(intakeDupId)
                .build();
        InboxComponentModel intakeModelDup2 = InboxComponentModel.builder()
                .id(intakeDupId)
                .intakeItem(APIPageFactory.getIntakeQuery().getIntakeNameById(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeDupId))
                .build();
        add(new OpenIntakeByIdFeature(intakeModelDup.getId(), intakeModelDup)).trigger();
        add(new CreateNewCaseFromIntakeFeature(intakeModelDup2)).trigger();
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intakeModelDup2.getId());

        File file = getUniqueEmailE2bForm();
        emailSubject = "AE Report with scenario Follow-Up Case Creation" + "_" +System.currentTimeMillis();
        inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlowWithSubject(emailSubject, file);
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        String inboxNo = APIPageFactory.getInboxQuery().getInboxById(inbox.getId());
        add(new VerifyEmailContextImpl(String.format(subjectTemplate, inboxNo, emailSubject), String.format(bodyTemplateAck1,inboxNo), false)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(inbox.getId())).trigger();
        String intakeId = APIPageFactory.getIntakeQuery().getIntakeIdByInboxId(inbox.getId());

        APIPageFactory.getAPIUpdate().changeIntakeOwner(intakeId, TestContext.getAppUser());
        IntakeComponentModel intakeModel = IntakeComponentModel.builder()
                .id(intakeId)
                .build();
        InboxComponentModel intakeModel2 = InboxComponentModel.builder()
                .id(intakeId)
                .intakeItem(APIPageFactory.getIntakeQuery().getIntakeNameById(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeId))
                .build();
        add(new OpenIntakeByIdFeature(intakeModel.getId(), intakeModel)).trigger();
        InboxComponentModel intake = getUpdatedIntakeModel();
        add(new UpdateCaseIntakeStatusFeature(intake, caseModel.getCaseNumber(), getCaseCompareModel())).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new CaseMergeFeature(caseModel)).trigger();
        try {
            Thread.sleep(150000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        add(new VerifyEmailContextImpl(String.format(subjectTemplate, inboxNo, emailSubject), String.format(bodyTemplateAck2,inboxNo), false)).trigger();
    }

    private CaseCompareDto getCaseCompareModel(){
        return CaseCompareDto.builder()
                .relationship("Suspected Follow Up")
                .justification("Incoming file is not related to existing case selected")
                .intakeStatus(PENDING_AS_FOLLOWUP)
                .build();
    }

}
