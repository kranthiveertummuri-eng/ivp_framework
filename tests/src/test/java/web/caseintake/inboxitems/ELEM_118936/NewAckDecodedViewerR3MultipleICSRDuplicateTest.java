package web.caseintake.inboxitems.ELEM_118936;

import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.Test;
import repository.e2b.E2BR3;
import util.e2b.E2BXmlDeserializer;
import utils.RandomUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static data.enums.caseintake.StorageFileName.R3_EMA_NEW_PARTY_ID_MULTIPLE_ICSR;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;
import static utils.FileUtil.getFileByName;

public class NewAckDecodedViewerR3MultipleICSRDuplicateTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121440")})
    @Description("E2B New Ack Decoded Viewer | R3 Multiple ICSR | Duplicate -> NACK")
    @Test(groups = {"ELEM-121440", "Formal", "Regression", "Smoke", "NACK", "R3", "SanityV7", "SmokeV7"})
    public void newAckDecodedViewerR3MultipleICSRDuplicateTest() {
        File inputFile = getUniqueE2bR3NewForm(R3_EMA_NEW_PARTY_ID_MULTIPLE_ICSR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inboxItemModel.getFileName()).replaceAll("_utf8_\\d*", StringUtils.EMPTY));
        File renamedFile = new File(String.format("target/%s.xml", RandomUtil.getRandomString()));
        file.renameTo(renamedFile);
        E2BR3 r3 = E2BXmlDeserializer.deserializeR3Xml(renamedFile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);

        InboxComponentModel duplicateInbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(renamedFile);

        add(new ClickACKAndVerifyACKFormPreviewFeature(duplicateInbox, ACKStatus.NEGATIVE_ACK.getName(), expectedAckData(r3), UserType.EU_STANDARD_USER))
                .triggerWithoutLogin();
    }

    private List<Map<String, String>> expectedAckData(E2BR3 e2BR3) {
        List<Map<String, String>> expectedData = new ArrayList<>();
        Map<String, String> batchAckData = new HashMap<>();
        batchAckData.put("ACK.M.1", "#");
        batchAckData.put("ACK.M.2", e2BR3.getReceiver().getDevice().getId().getExtension());
        batchAckData.put("ACK.M.3", e2BR3.getSender().getDevice().getId().getExtension());
        batchAckData.put("ACK.M.4", "#");
        batchAckData.put("ACK.A.1", e2BR3.getId().getExtension());
        batchAckData.put("ACK.A.2", "#");
        batchAckData.put("ACK.A.3", "#");
        batchAckData.put("ACK.A.4", "#");
        batchAckData.put("ACK.A.5", "Message with " + e2BR3.getId().getExtension());
        expectedData.add(batchAckData);

        Map<String, String> messageAck1  = new HashMap<>();
        messageAck1.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(0).getId().getExtension());
        messageAck1.put("ACK.B.r.2", "#");
        messageAck1.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAck1.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAck1.put("ACK.B.r.5", "#");
        messageAck1.put("ACK.B.r.6", "ICSR message contains fatal error");
        expectedData.add(messageAck1);

        Map<String, String> messageAck2  = new HashMap<>();
        messageAck2.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(1).getId().getExtension());
        messageAck2.put("ACK.B.r.2", "#");
        messageAck2.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAck2.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAck2.put("ACK.B.r.5", "#");
        messageAck2.put("ACK.B.r.6", "ICSR message contains fatal error");
        expectedData.add(messageAck2);

        Map<String, String> messageAck3  = new HashMap<>();
        messageAck3.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(2).getId().getExtension());
        messageAck3.put("ACK.B.r.2", "#");
        messageAck3.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAck3.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAck3.put("ACK.B.r.5", "#");
        messageAck3.put("ACK.B.r.6", "ICSR message contains fatal error");
        expectedData.add(messageAck3);

        return expectedData;
    }
}
