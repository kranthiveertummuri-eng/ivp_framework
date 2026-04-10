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
import utils.RandomUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bPviNewForm;
import static utils.FileUtil.getFileByName;

public class E2BPartyIDForPVIDuplicateInboxTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-111056")})
    @Description("E2B Party ID| PVI | Duplicate Inbox")
    @Test(groups = {"Formal", "NACK", "Inbox", "Regression"})
    public void e2BPartyIDForPVIDuplicateInboxTest() {
        File inputFile = getUniqueE2bPviNewForm();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inboxItemModel.getFileName()).replace("_utf8", ""));
        File renamedFile = new File(String.format("target/%s.xml", RandomUtil.getRandomString()));
        file.renameTo(renamedFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);

        InboxComponentModel duplicateInbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(renamedFile);

        add(new VerifyAcknowledgementDataFeature(
                        duplicateInbox,
                        ACKStatus.NEGATIVE_ACK.getName(),
                        "R2 PVI",
                        expectedData(),
                        UserType.EU_STANDARD_USER)
                ).triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private Map<String, String> expectedData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("ichicsrmessageheader.messagereceiveridentifier", EnvironmentHelper.ENV.getPviNewSender());
        expectedData.put("ichicsrmessageheader.messagesenderidentifier", EnvironmentHelper.ENV.getPviNewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagereceiveridentifier", EnvironmentHelper.ENV.getPviNewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagesenderidentifier",  EnvironmentHelper.ENV.getPviNewSender());
        return expectedData;
    }
}
