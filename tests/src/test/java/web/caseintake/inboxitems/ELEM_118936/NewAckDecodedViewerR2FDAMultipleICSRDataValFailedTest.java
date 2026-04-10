package web.caseintake.inboxitems.ELEM_118936;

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

import static data.enums.caseintake.StorageFileName.R2_DATA_VALIDATION_ERROR;
import static utils.E2bFormUtil.getUniqueE2bR2NewForm;
import static utils.FileUtil.getFileByName;

public class NewAckDecodedViewerR2FDAMultipleICSRDataValFailedTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-120539")})
    @Description("E2B New Ack Decoded Viewer | R2 FDA Multiple ICSR | Data Validation Failed -> NACK")
    @Test(groups = {"ELEM-120539", "Formal", "Regression", "SanityV7", "R2", "NACK"})
    public void newAckDecodedViewerR2FDAMultipleICSRDataValFailedTest() {
        File inputFile = getUniqueE2bR2NewForm(R2_DATA_VALIDATION_ERROR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName(inputFile.getName());
        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(file);
        add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName(), expectedAckData(obj)))
                .trigger();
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
        messageAcknowledgement.put("A.1.5a", "204");
        messageAcknowledgement.put("A.1.5b", "#");
        messageAcknowledgement.put("A.1.6", "Partial acceptance, not all ICSR loaded into the system");
        expectedData.add(messageAcknowledgement);

        Map<String, String> firstReportAcknowledgement = new HashMap<>();
        Ichicsr.SafetyReport safetyReport = ichicsr.getSafetyReport().get(0);
        firstReportAcknowledgement.put("B.1.1", safetyReport.getSafetyreportid());
        firstReportAcknowledgement.put("B.1.2", safetyReport.getSafetyreportversion());
        firstReportAcknowledgement.put("B.1.5", safetyReport.getCompanynumb());
        firstReportAcknowledgement.put("B.1.7a", "102");
        firstReportAcknowledgement.put("B.1.8", "Partial acceptance, not all ICSR loaded into the system");
        firstReportAcknowledgement.put("B.1.9", "A.1.7");
        expectedData.add(firstReportAcknowledgement);

        Map<String, String> secondReportAcknowledgement = new HashMap<>();
        Ichicsr.SafetyReport safetyReportSecond = ichicsr.getSafetyReport().get(1);
        secondReportAcknowledgement.put("B.1.1", safetyReportSecond.getSafetyreportid());
        secondReportAcknowledgement.put("B.1.2", safetyReportSecond.getSafetyreportversion());
        secondReportAcknowledgement.put("B.1.5", safetyReportSecond.getCompanynumb());
        secondReportAcknowledgement.put("B.1.7a", "102");
        secondReportAcknowledgement.put("B.1.8", "Partial acceptance, not all ICSR loaded into the system");
        secondReportAcknowledgement.put("B.1.9", "A.1.7");
        expectedData.add(secondReportAcknowledgement);

        return expectedData;
    }

}
