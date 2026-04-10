package web.caseintake.inboxitems.ELEM_118936;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.SourceGroup;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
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

public class NewAckDecodedViewerR3MultipleICSRSDInvalidTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121441")})
    @Description("E2B New Ack Decoded Viewer | R3 Multiple ICSR | Source Document Invalid -> NACK")
    @Test(groups = {"Formal", "NACK", "R3"}, enabled = false)
    public void newAckDecodedViewerR3MultipleICSRSDInvalidTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_MULTIPLE_ICSR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inboxItemModel.getFileName()).replace("_utf8", ""));
        E2BR3 r3 = E2BXmlDeserializer.deserializeR3Xml(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, sdModel()))
                .add(new DeleteSourceGroupFeature(inboxItemModel, SourceGroup.GROUP2))
                .add(new DeleteSourceGroupFeature(inboxItemModel, SourceGroup.GROUP1))
                .add(new MarkSDAsInvalidFromSDGridFeature(inboxItemModel, getSDModelOne(file), "Manually marked as invalid"))
                .add(new MarkSDAsInvalidFromSDGridFeature(inboxItemModel, getSDModelTwo(file), "Manually marked as invalid"))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName(), expectedAckData(r3), UserType.EU_STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
    }

    private SDDto sdModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private SDDto getSDModelOne(File file) {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(file.getName().replace(".xml", "_utf8_001.xml"))
                .build();
    }

    private SDDto getSDModelTwo(File file) {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .fileName(file.getName().replace(".xml", "_utf8_002.xml"))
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
        expectedData.add(batchAckData);

        Map<String, String> messageAckFirst = new HashMap<>();
        messageAckFirst.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(0).getId().getExtension());
        messageAckFirst.put("ACK.B.r.2", "#");
        messageAckFirst.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAckFirst.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAckFirst.put("ACK.B.r.5", "#");
        messageAckFirst.put("ACK.B.r.7", "Manually marked as invalid");
        expectedData.add(messageAckFirst);

        Map<String, String> messageAckSecond = new HashMap<>();
        messageAckSecond.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(1).getId().getExtension());
        messageAckSecond.put("ACK.B.r.2", "#");
        messageAckSecond.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAckSecond.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAckSecond.put("ACK.B.r.5", "#");
        messageAckSecond.put("ACK.B.r.7", "Manually marked as invalid");

        expectedData.add(messageAckSecond);
        return expectedData;
    }
}
