package web.caseintake.inboxitems.ELEM_102150;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyAcknowledgementDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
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

import static utils.E2bFormUtil.getUniqueE2bR2NewForm;
import static utils.FileUtil.getFileByName;

public class E2BPartyIDForFDADuplicateInboxTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-111053")})
    @Description("E2B Party ID| R2 FDA | Duplicate Inbox")
    @Test(groups = {"Formal", "NACK", "Inbox", "Regression"})
    public void e2BPartyIDForFDADuplicateInboxTest() {
        File inputFile = getUniqueE2bR2NewForm();
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName(inputFile.getName());
        File renamedFile = new File(String.format("target/%s.xml", RandomUtil.getRandomString()));
        file.renameTo(renamedFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .trigger();

        Selenide.sleep(40000);
        InboxComponentModel duplicateInbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(renamedFile);

        add(new VerifyAcknowledgementDataFeature(
                        duplicateInbox,
                        ACKStatus.NEGATIVE_ACK.getName(),
                        "R2 FDA",
                        expectedData(),
                        UserType.STANDARD_USER)
                ).triggerWithoutLogin();
    }

    private Map<String, String> expectedData() {
        Map<String, String> expectedData = new HashMap<>();
        expectedData.put("ichicsrmessageheader.messagereceiveridentifier", EnvironmentHelper.ENV.getR2FDANewSender());
        expectedData.put("ichicsrmessageheader.messagesenderidentifier", EnvironmentHelper.ENV.getR2FDANewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagereceiveridentifier", EnvironmentHelper.ENV.getR2FDANewReceiver());
        expectedData.put("acknowledgment.messageacknowledgment.icsrmessagesenderidentifier",  EnvironmentHelper.ENV.getR2FDANewSender());
        return expectedData;
    }
}
