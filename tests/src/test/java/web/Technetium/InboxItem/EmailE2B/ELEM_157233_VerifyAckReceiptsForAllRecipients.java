package web.Technetium.InboxItem.EmailE2B;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;


import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.IntakeComponentModel;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeByIdFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.technetium.caseintake.inboxitems.VerifyEmailContextImpl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static utils.E2bFormUtil.getUniqueEmailE2bForm;

public class ELEM_157233_VerifyAckReceiptsForAllRecipients extends NoLoginWebTest {

    private String emailSubject;
    InboxComponentModel inbox;

    private String subjectTemplate = "Receipt Confirmation of IVP Inbox %s: %s";
    private String bodyTemplateAck1 = "IVP Inbox %s has been created against your reported information and will be processed further.";
    private String bodyTemplateAck2 = "Your case has been successfully received with %s and same has been processed. Please find the acknowledgement attached";

    @TmsLink("ELEM-157233")
    @Description("CI | IVP Acknowledgement of receipts for all the recipients included in the Sender's Email for an E2B attachment (Scenario: Case Creation)")
    @Test(groups = {"Formal", "Smoke"})
    public void ELEM_157233_VerifyAckReceiptsForAllRecipients() {
        File file = getUniqueEmailE2bForm();
        emailSubject = "AE Report with scenario Case Creation" + "_" +System.currentTimeMillis();
        inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlowWithSubject(emailSubject, file);
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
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
        add(new CreateNewCaseFromIntakeFeature(intakeModel2)).trigger();
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        add(new VerifyEmailContextImpl(String.format(subjectTemplate, inboxNo, emailSubject), String.format(bodyTemplateAck2,inboxNo), false)).trigger();
    }
}
