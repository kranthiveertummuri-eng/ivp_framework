package web.caseintake.inboxitems.ELEM_102150;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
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

import static data.enums.caseintake.StorageFileName.E2B_R2_DVR_FAILURE;
import static utils.E2bFormUtil.getUniqueE2bR2NewForm;

public class E2BPartyIDForR2FDADataValidationFailedTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-111074")})
    @Description("E2B Party ID | R2 FDA | Data Validation Failed")
    @Test(groups = {"Formal", "NACK", "Inbox"})
    public void e2BPartyIDForR2FDADataValidationFailedTest() {
        File inputFile = getUniqueE2bR2NewForm(E2B_R2_DVR_FAILURE);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new VerifyAcknowledgementDataFeature(
                        inboxItemModel,
                        ACKStatus.NEGATIVE_ACK.getName(),
                        "R2", expectedData(),
                        UserType.STANDARD_USER))
                .trigger(AppUser.US_GLOBAL_INTAKE_USER_1);
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Data Validation Failed")
                .build();
    }

    private Map<String, String> expectedData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("ichicsrmessageheader.messagereceiveridentifier", EnvironmentHelper.ENV.getR2FDANewSender());
        expectedData.put("ichicsrmessageheader.messagesenderidentifier",EnvironmentHelper.ENV.getR2FDANewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagereceiveridentifier", EnvironmentHelper.ENV.getR2FDANewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagesenderidentifier", EnvironmentHelper.ENV.getR2FDANewSender());
        return expectedData;
    }
}
