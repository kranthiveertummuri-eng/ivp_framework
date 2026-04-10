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
import repository.e2b.Ichicsr;
import util.e2b.E2BXmlDeserializer;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bPviNewForm;
import static utils.FileUtil.getFileByName;

public class NewAckDecodedViewerPVIDataValidationFailedTest extends CIBaseWebTest {


    @TmsLinks({@TmsLink("ELEM-121422")})
    @Description("E2B New Ack Decoded Viewer | PVI | Data Validation Failed -> NACK")
    @Test(groups = {"ELEM-121422","Formal", "PVI", "NACK"})
    public void newAckDecodedViewerPVIDataValidationFailedTest() {
        File inputFile = getUniqueE2bPviNewForm(StorageFileName.E2B_R2_PVI_DVR_FAILURE);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inboxItemModel.getFileName()).replace("_utf8", ""));

        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(file);
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName(), expectedAckData(obj), UserType.EU_STANDARD_USER))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
    }

    private List<Map<String, String>> expectedAckData(Ichicsr ichicsr) {
        List<Map<String, String>> expectedData = new ArrayList<>();
        Map<String, String> icsrMessageHeader = new HashMap<>();
        icsrMessageHeader.put("M.1.1", "ichicsrack");
        icsrMessageHeader.put("M.1.2", "1.1");
        icsrMessageHeader.put("M.1.3", "1.0");
        icsrMessageHeader.put("M.1.4", "#");
        icsrMessageHeader.put("M.1.5", ichicsr.getIchicsrmessageheader().getMessagereceiveridentifier());
        icsrMessageHeader.put("M.1.6", ichicsr.getIchicsrmessageheader().getMessagesenderidentifier());
        icsrMessageHeader.put("M.1.7a", "204");
        icsrMessageHeader.put("M.1.7b", "#");
        expectedData.add(icsrMessageHeader);

        Map<String, String> messageAcknowledgement = new HashMap<>();
        messageAcknowledgement.put("A.1.1", ichicsr.getIchicsrmessageheader().getMessagenumb());
        messageAcknowledgement.put("A.1.2", "#");
        messageAcknowledgement.put("A.1.3", ichicsr.getIchicsrmessageheader().getMessagesenderidentifier());
        messageAcknowledgement.put("A.1.4", ichicsr.getIchicsrmessageheader().getMessagereceiveridentifier());
        messageAcknowledgement.put("A.1.5a", "#");
        messageAcknowledgement.put("A.1.5b", "#");
        messageAcknowledgement.put("A.1.6", "Partial acceptance, not all ICSR loaded into the system");
        expectedData.add(messageAcknowledgement);

        Map<String, String> reportAcknowledgementFirst = new HashMap<>();
        reportAcknowledgementFirst.put("B.1.1", ichicsr.getSafetyReport().get(0).getSafetyreportid());
        reportAcknowledgementFirst.put("B.1.2", ichicsr.getSafetyReport().get(0).getSafetyreportversion());
        reportAcknowledgementFirst.put("B.1.4", ichicsr.getSafetyReport().get(0).getAuthoritynumb());
        reportAcknowledgementFirst.put("B.1.5", ichicsr.getSafetyReport().get(0).getCompanynumb());
        reportAcknowledgementFirst.put("B.1.7a", "102");
        reportAcknowledgementFirst.put("B.1.8", "Partial acceptance, not all ICSR loaded");
        reportAcknowledgementFirst.put("B.1.9", "A.3.2.2b");
        expectedData.add(reportAcknowledgementFirst);

        return expectedData;
    }
}
