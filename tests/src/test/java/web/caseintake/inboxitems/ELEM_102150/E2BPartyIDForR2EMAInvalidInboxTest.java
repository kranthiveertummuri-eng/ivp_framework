package web.caseintake.inboxitems.ELEM_102150;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.MarkInboxInvalidFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAcknowledgementDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import helpers.EnvironmentHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static data.enums.caseintake.StorageFileName.E2B_R2_EMA;
import static utils.E2bFormUtil.getUniqueE2bR2EmaNewForm;

public class E2BPartyIDForR2EMAInvalidInboxTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-111016")})
    @Description("E2B Party ID | R2 EMA | Inbox invalid")
    @Test(groups = {"Formal", "NACK", "Inbox"}, enabled = false)
    public void e2BPartyIDForR2EMAInvalidInboxTest() {
        File file = getUniqueE2bR2EmaNewForm(E2B_R2_EMA);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new MarkInboxInvalidFeature(inboxItemModel, InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new VerifyAcknowledgementDataFeature(
                        inboxItemModel,
                        ACKStatus.NEGATIVE_ACK.getName(),
                        "R2 EMA",
                        expectedData(),
                        UserType.EU_STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private Map<String, String> expectedData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("ichicsrmessageheader.messagereceiveridentifier", EnvironmentHelper.ENV.getR2EmaNewSender());
        expectedData.put("ichicsrmessageheader.messagesenderidentifier", EnvironmentHelper.ENV.getR2EmaNewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagereceiveridentifier", EnvironmentHelper.ENV.getR2EmaNewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagesenderidentifier",  EnvironmentHelper.ENV.getR2EmaNewSender());
        return expectedData;
    }
}
