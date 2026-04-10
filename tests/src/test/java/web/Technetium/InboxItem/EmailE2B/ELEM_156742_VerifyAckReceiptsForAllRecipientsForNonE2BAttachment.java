package web.Technetium.InboxItem.EmailE2B;

import data.dto.EmailDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.salesforce.login.LoginAndSendEmailWithSubject_Impl;
import domain.web.featuresimpl.technetium.caseintake.inboxitems.VerifyEmailContextImpl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_156742_VerifyAckReceiptsForAllRecipientsForNonE2BAttachment extends NoLoginWebTest {

    private EmailDto emailDto;
    private String emailSubject;

    private String subjectTemplate = "Receipt Confirmation of IVP Inbox %s: %s";
    private String bodyTemplateAck1 = "IVP Inbox %s has been created against your reported information and will be processed further.";

    @TmsLink("ELEM-156742")
    @Description("CI | IVP Acknowledgement of receipts for all the recipients included in the Sender's Email for non-E2B attachment")
    @Test(groups = {"Formal", "Sanity"})
    public void ELEM_156742_VerifyAckReceiptsForAllRecipientsForNonE2BAttachment() {
        emailDto = EmailDto.builder().attachmentFileName("CIOMS.pdf").build();
        emailSubject = "Valid AE Report" + "_" +System.currentTimeMillis();
        add(new LoginAndSendEmailWithSubject_Impl(emailDto, emailSubject, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        String inboxNo = APIPageFactory.getInboxQuery().getInboxById(emailDto.getInboxId());
        add(new VerifyEmailContextImpl(String.format(subjectTemplate, inboxNo, emailSubject), String.format(bodyTemplateAck1,inboxNo), false)).trigger();
    }
}
