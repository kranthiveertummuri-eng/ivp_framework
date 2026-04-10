package web.caseintake.inboxitems.ELEM_156556;

import data.dto.E2bDto;
import data.dto.RecordPageHeaderDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.MDNStatusSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.NavigateToInbox_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.inboxrecord.SendAndValidateMDNStatusFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyMDNReceivedDateGmtFormatFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyRecordPageHeaderFields;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;

public class ELEM_156556_E2B_R2 extends NoLoginWebTest {

    private final DateTimeFormatter expectedFormat = new DateTimeFormatterBuilder().parseCaseInsensitive().appendPattern("dd-MMM-yyyy hh:mm a").toFormatter();
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("ELEM-147080_E2B R2-1")
            .build();

    @TmsLinks({@TmsLink("ELEM-156556")})
    @Test(groups = {"ELEM-156556", "Smoke", "English", "V8", "SmokeV8"},
            description = "Full IVP | E2B Inbox |Verify MDN Date field renamed to MDN Received Date (GMT) and also displaying GMT date format")
    public void ELEM156556_CI_E2B_R2() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyRecordPageHeaderFields(RecordPageHeaderDto.builder().mdnStatus(MDNStatusSnowflake.PENDING_MDN.getLabelLocalized()).ackStatus(ACKStatus.PENDING_ACK.getName()).build())).trigger();
        add(new NavigateToInbox_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyRecordPageHeaderFields(RecordPageHeaderDto.builder().mdnStatus(MDNStatusSnowflake.PENDING_MDN.getLabelLocalized()).ackStatus(ACKStatus.PENDING_ACK.getName()).build())).trigger();
        add(new SendAndValidateMDNStatusFeature(InboxComponentModel.builder().id(e2bDto.getInboxId()).inboxItem(APIPageFactory.getInboxQuery().getInboxNameByInboxID(e2bDto.getInboxId())).build(), MDNStatusSnowflake.MDN_RECEIVED)).trigger();
        add(new VerifyMDNReceivedDateGmtFormatFeature(expectedFormat)).trigger();
        add(new VerifyRecordPageHeaderFields(RecordPageHeaderDto.builder().mdnStatus(MDNStatusSnowflake.MDN_RECEIVED.getLabelLocalized()).build())).trigger();

    }
}
