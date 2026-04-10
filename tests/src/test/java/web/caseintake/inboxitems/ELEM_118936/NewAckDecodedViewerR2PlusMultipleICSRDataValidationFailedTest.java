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

import static utils.E2bFormUtil.getUniqueE2bR2PlusNewForm;


public class NewAckDecodedViewerR2PlusMultipleICSRDataValidationFailedTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121457")})
    @Description("E2B New Ack Decoded Viewer | R2 Plus Multiple ICSR | Data Validation Failed -> NACK")
    @Test(groups = {"Formal", "ACK", "R2EMA", "Regression"})
    public void newAckDecodedViewerR2PlusMultipleICSRDataValidationFailedTest() {
        File file = getUniqueE2bR2PlusNewForm(StorageFileName.R2_PLUS_DATA_VALIDATION_ERROR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        File xmlFile = new File(String.format("target/%s", inboxItemModel.getFileName().replaceAll("_utf8", "")));
        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(xmlFile);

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
        messageAcknowledgement.put("A.1.5a", "204");
        messageAcknowledgement.put("A.1.5b", "#");
        messageAcknowledgement.put("A.1.6", "Partial acceptance, not all ICSR loaded into the system");
        expectedData.add(messageAcknowledgement);

        Map<String, String> reportAcknowledgementFirst = new HashMap<>();
        reportAcknowledgementFirst.put("B.1.1", ichicsr.getSafetyReport().get(0).getSafetyreportid());
        reportAcknowledgementFirst.put("B.1.2", ichicsr.getSafetyReport().get(0).getSafetyreportversion());
        reportAcknowledgementFirst.put("B.1.5", ichicsr.getSafetyReport().get(0).getCompanynumb());
        reportAcknowledgementFirst.put("B.1.7a", "102");
        reportAcknowledgementFirst.put("B.1.8", "Partial acceptance, not all ICSR loaded into the system");
        reportAcknowledgementFirst.put("B.1.9", "A.1.7b ");
        expectedData.add(reportAcknowledgementFirst);

        Map<String, String> reportAcknowledgementSecond = new HashMap<>();
        reportAcknowledgementSecond.put("B.1.1", ichicsr.getSafetyReport().get(1).getSafetyreportid());
        reportAcknowledgementSecond.put("B.1.2", ichicsr.getSafetyReport().get(1).getSafetyreportversion());
        reportAcknowledgementSecond.put("B.1.5", ichicsr.getSafetyReport().get(1).getCompanynumb());
        reportAcknowledgementSecond.put("B.1.7a", "102");
        reportAcknowledgementSecond.put("B.1.8", "Partial acceptance, not all ICSR loaded into the system");
        reportAcknowledgementSecond.put("B.1.9", "Generic ");
        expectedData.add(reportAcknowledgementSecond);

        return expectedData;
    }

}
