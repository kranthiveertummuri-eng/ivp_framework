package web.Technetium.InboxItem.EmailE2B;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInboxAndAssignToSelfFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyInboxHeaderFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.technetium.caseintake.inboxitems.VerifyEmailContextImpl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import web.caseintake.helpers.InboxItemsHelper;
import web.salesforce.NoLoginWebTest;

import java.io.File;

import static utils.E2bFormUtil.getUniqueEmailE2bForm;

public class ELEM_157295_VerifyAckReceiptsForAllRecipients extends NoLoginWebTest {

    private String emailSubject;
    InboxComponentModel inbox;

    String inboxNo;

    private String subjectTemplate = "Receipt Confirmation of IVP Inbox %s: %s";
    private String bodyTemplateAck1 = "IVP Inbox %s has been created against your reported information and will be processed further.";
    private String bodyTemplateAck2 = "Your case has been successfully received with %s and same has been processed. Please find the acknowledgement attached";


    @TmsLink("ELEM-157295")
    @Description("CI | IVP Acknowledgement of receipts for all the recipients included in the Sender's Email for an E2B attachment (Scenario: Data Validation Failed)")
    @Test(groups = {"Formal", "Sanity"})
    public void ELEM_157233_VerifyAckReceiptsForAllRecipients() {
        File file = getUniqueEmailE2bForm("Email_e2b_Invalid.xml");
        emailSubject = "AE Report with scenario Data Validation Failed" + "_" +System.currentTimeMillis();
        inbox = InboxItemsHelper.InboxItem.createEmailInboxItemRealFlowWithSubject(emailSubject, file);
        inboxNo = APIPageFactory.getInboxQuery().getInboxById(inbox.getId());
        Selenide.sleep(12000);
        add(new VerifyEmailContextImpl(String.format(subjectTemplate, inboxNo, emailSubject), String.format(bodyTemplateAck1,inboxNo), false)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToInboxAndAssignToSelfFeature(inbox.getId())).trigger();
        add(new VerifyInboxHeaderFeature(getExpectedModel())).trigger();
        add(new VerifyEmailContextImpl(String.format(subjectTemplate, inboxNo, emailSubject), String.format(bodyTemplateAck2,inboxNo), false)).trigger();
    }

    private InboxComponentModel getExpectedModel() {
        return InboxComponentModel.builder()
                .ackStatus(ACKStatus.NEGATIVE_ACK)
                .documentProcessingStatus(DocumentExtractionStatusCIIB.E2B_DTD_XSD_VALIDATION_FAILED)
                .build().editOf(getInitialModel());

    }

    private InboxComponentModel getInitialModel() {
        return InboxComponentModel.builder()
                .inboxItem(inboxNo)
                .itemStatus(ItemStatus.INVALID)
                .build();
    }
}
