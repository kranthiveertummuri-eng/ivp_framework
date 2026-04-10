package web.caseintake.inboxitems.ELEM_118936;

import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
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

public class NewAckDecodedViewerR3MultipleICSRDataValidationFailedTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121432")})
    @Description("E2B New Ack Decoded Viewer | R3 Multiple ICSR | Data Validation Failed -> NACK")
    @Test(groups = {"Formal", "NACK", "R3", "Regression"})
    public void newAckDecodedViewerR3MultipleICSRDTDExceptionTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_MULTIPLE_ICSR_DATA_VALIDATION_FAILED);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inboxItemModel.getFileName()).replace("_utf8", ""));
        E2BR3 r3 = E2BXmlDeserializer.deserializeR3Xml(file);
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName(), expectedAckData(r3), UserType.EU_STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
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
        batchAckData.put("ACK.A.4", "Partial acceptance, not all ICSR loaded into the system");
        expectedData.add(batchAckData);

        Map<String, String> messageAckFirst = new HashMap<>();
        messageAckFirst.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(0).getId().getExtension());
        messageAckFirst.put("ACK.B.r.2", "#");
        messageAckFirst.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAckFirst.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAckFirst.put("ACK.B.r.5", "#");
        messageAckFirst.put("ACK.B.r.6", "Partial acceptance, not all ICSR loaded into the system");
        messageAckFirst.put("ACK.B.r.7", "G.k.9.i.2.r.3");
        expectedData.add(messageAckFirst);

        Map<String, String> messageAckSecond = new HashMap<>();
        messageAckSecond.put("ACK.B.r.1", e2BR3.getPorrIn049016UV().get(1).getId().getExtension());
        messageAckSecond.put("ACK.B.r.2", "#");
        messageAckSecond.put("ACK.B.r.3", e2BR3.getSender().getDevice().getId().getExtension());
        messageAckSecond.put("ACK.B.r.4", e2BR3.getReceiver().getDevice().getId().getExtension());
        messageAckSecond.put("ACK.B.r.5", "#");
        messageAckSecond.put("ACK.B.r.6", "Partial acceptance, not all ICSR loaded into the system");
        messageAckSecond.put("ACK.B.r.7", "G.k.9.i.2.r.3");

        expectedData.add(messageAckSecond);
        return expectedData;
    }
}
