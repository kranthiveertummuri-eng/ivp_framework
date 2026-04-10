package web.caseintake.inboxitems.ELEM_118936;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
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

public class NewAckDecodedViewerR3MultipleICSRNewCaseTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121431")})
    @Description("E2B New Ack Decoded Viewer | R3 Multiple ICSR | Create new case for intake -> ACK")
    @Test(groups = {"ELEM-121431", "Formal", "Regression", "ACK", "R3", "SanityV7"})
    public void newAckDecodedViewerR3MultipleICSRNewCaseTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_EMA_NEW_PARTY_ID_MULTIPLE_ICSR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName(inputFile.getName());
        E2BR3 r3 = E2BXmlDeserializer.deserializeR3Xml(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.EU_STANDARD_USER);
        Assert.assertEquals(intakes.size(), 3, "Expected 3 intakes, but found " + intakes.size());
        Selenide.sleep(40000);
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intakes.get(0)))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intakes.get(1)))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(2), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intakes.get(2)))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedAckData(r3), UserType.EU_STANDARD_USER))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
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

        Map<String, String> messageAckSecond  = new HashMap<>();
        messageAckSecond.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(1).getId().getExtension());
        messageAckSecond.put("ACK.B.r.2", "#");
        messageAckSecond.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAckSecond.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAckSecond.put("ACK.B.r.5", "#");
        messageAckSecond.put("ACK.B.r.6", "ICSR message successfully loaded");
        messageAckSecond.put("ACK.B.r.7", "#");
        expectedData.add(messageAckSecond);

        Map<String, String> messageAckThird  = new HashMap<>();
        messageAckThird.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(2).getId().getExtension());
        messageAckThird.put("ACK.B.r.2", "#");
        messageAckThird.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAckThird.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAckThird.put("ACK.B.r.5", "#");
        messageAckThird.put("ACK.B.r.6", "ICSR message successfully loaded");
        messageAckThird.put("ACK.B.r.7", "#");
        expectedData.add(messageAckThird);

        return expectedData;
    }
}
