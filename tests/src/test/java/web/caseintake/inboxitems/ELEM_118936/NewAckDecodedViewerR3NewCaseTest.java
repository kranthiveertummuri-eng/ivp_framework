package web.caseintake.inboxitems.ELEM_118936;

import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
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

public class NewAckDecodedViewerR3NewCaseTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121467"), @TmsLink("ELEM-167479")})
    @Description("E2B New Ack Decoded Viewer | R3 | Create new case for intake -> ACK")
    @Test(groups = {"ELEM-167479", "ELEM-121467", "Formal", "SmokeV8", "ACK", "R3"})
    public void newAckDecodedViewerR3NewCaseTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.E2B_R3_EMA);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName(inputFile.getName());
        E2BR3 r3 = E2BXmlDeserializer.deserializeR3Xml(file);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.EU_STANDARD_USER);
        Assert.assertEquals(intakes.size(), 1, "Expected 1 intake, but found " + intakes.size());
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intakes.get(0)))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedAckData(r3), UserType.EU_STANDARD_USER))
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

        Map<String, String> messageAckFirst  = new HashMap<>();
        messageAckFirst.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(0).getId().getExtension());
        messageAckFirst.put("ACK.B.r.2", "#");
        messageAckFirst.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAckFirst.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAckFirst.put("ACK.B.r.5", "#");
        messageAckFirst.put("ACK.B.r.6", "ICSR message successfully loaded");
        messageAckFirst.put("ACK.B.r.7", "#");
        expectedData.add(messageAckFirst);

        return expectedData;
    }
}
