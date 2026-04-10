package web.caseintake.inboxitems.ELEM_118936;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.Assert;
import org.testng.annotations.Test;
import repository.e2b.E2BR3;
import util.e2b.E2BXmlDeserializer;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;
import static utils.FileUtil.getFileByName;

public class NewAckDecodedViewerR3MultipleICSRIntakeInvalidTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121439")})
    @Description("E2B New Ack Decoded Viewer | R3 Multiple ICSR | Intake Invalid -> NACK")
    @Test(groups = {"ELEM-121439", "Formal", "Regression", "NACK", "R3", "SanityV7"})
    public void newAckDecodedViewerR3MultipleICSRIntakeInvalidTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_EMA_NEW_PARTY_ID_MULTIPLE_ICSR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName(inputFile.getName());
        E2BR3 e2BR3 = E2BXmlDeserializer.deserializeR3Xml(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.EU_STANDARD_USER);
        Assert.assertEquals(intakes.size(), 3, "Expected 3 intakes, but found " + intakes.size());
        Selenide.sleep(60000);
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new MarkIntakeInvalidFeature(intakes.get(0), InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new MarkIntakeInvalidFeature(intakes.get(1), InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(2), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new MarkIntakeInvalidFeature(intakes.get(2), InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedAckData(e2BR3), UserType.EU_STANDARD_USER))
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
        batchAckData.put("ACK.A.4", "All ICSR loaded into system");
        expectedData.add(batchAckData);

        Map<String, String> messageAck = new HashMap<>();
        messageAck.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(0).getId().getExtension());
        messageAck.put("ACK.B.r.2", "#");
        messageAck.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAck.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAck.put("ACK.B.r.5", "#");
        messageAck.put("ACK.B.r.6", "ICSR message successfully loaded");
        messageAck.put("ACK.B.r.7", "Safety Report Loaded. Report was invalidated due tothe following reason: Event Information missing");
        expectedData.add(messageAck);

        Map<String, String> messageAck2  = new HashMap<>();
        messageAck2.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(1).getId().getExtension());
        messageAck2.put("ACK.B.r.2", "#");
        messageAck2.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAck2.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAck2.put("ACK.B.r.5", "#");
        messageAck2.put("ACK.B.r.6", "ICSR message successfully loaded");
        messageAck2.put("ACK.B.r.7", "Safety Report Loaded. Report was invalidated due tothe following reason: Event Information missing");
        expectedData.add(messageAck2);

        Map<String, String> messageAck3 = new HashMap<>();
        messageAck3.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(2).getId().getExtension());
        messageAck3.put("ACK.B.r.2", "#");
        messageAck3.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAck3.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAck3.put("ACK.B.r.5", "#");
        messageAck3.put("ACK.B.r.6", "ICSR message successfully loaded");
        messageAck3.put("ACK.B.r.7", "Safety Report Loaded. Report was invalidated due tothe following reason: Event Information missing");
        expectedData.add(messageAck3);

        return expectedData;
    }
}
