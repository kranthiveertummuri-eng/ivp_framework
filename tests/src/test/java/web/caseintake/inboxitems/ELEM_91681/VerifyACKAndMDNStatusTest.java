package web.caseintake.inboxitems.ELEM_91681;

import com.codeborne.selenide.Selenide;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.DocumentExtractionStatusCIIB;
import data.picklists.MDNStatusSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.*;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.CreateNewCaseFromIntakeFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import repository.e2b.E2BR3;
import repository.e2b.Ichicsr;
import util.e2b.E2BXmlDeserializer;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.picklists.ACKStatus.PENDING_ACK;
import static utils.E2bFormUtil.getUniqueE2bR2Form;
import static utils.E2bFormUtil.getUniqueE2bR3NewForm;
import static utils.FileUtil.getFileByName;

public class VerifyACKAndMDNStatusTest extends CIBaseWebTest {
    InboxComponentModel r2InboxItemModel;
    InboxComponentModel r3InboxItemModel;

    @TmsLinks({@TmsLink("ELEM-102855")})
    @Description("PdM UAT v6 Decoded View of ACK Status & MDN on Intake- Case Creation Successful")
    @Test(groups = {"ELEM-102855", "V7.2", "UAT"})
    public void verifyACKAndMDNStatusTest() {
        File inputfile = getUniqueE2bR2Form();
        r2InboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        File file = getFileByName((r2InboxItemModel.getFileName()).replace("_utf8", ""));
        Ichicsr r2Obj = E2BXmlDeserializer.deserializeR2Xml(file);

        add(new ChangeOwnerFromRecordFeature(r2InboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel(r2InboxItemModel)))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(r2InboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptSourceGroupFeature(r2InboxItemModel, GROUP1))
                .add(new VerifyInboxHeaderFeature(getExpectedModel(r2InboxItemModel)))
                .add(new ChangeOwnerFromIntakeRecordFeature(r2InboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(r2InboxItemModel))
                .add(new SendAndValidateMDNStatusFeature(r2InboxItemModel, MDNStatusSnowflake.MDN_RECEIVED))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(r2InboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedR2Data(r2Obj)))
                .trigger();

        logOut();
        Selenide.closeWebDriver();
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.E2B_R3_EMA);
        r3InboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File fileR3 = getFileByName((r3InboxItemModel.getFileName()).replace("_utf8", ""));
        E2BR3 r3Obj = E2BXmlDeserializer.deserializeR3Xml(fileR3);

        add(new ChangeOwnerFromRecordFeature(r3InboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new VerifyInboxHeaderFeature(getExpectedModel(r3InboxItemModel)))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(r3InboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new AcceptSourceGroupFeature(r3InboxItemModel, GROUP1))
                .add(new VerifyInboxHeaderFeature(getExpectedModel(r3InboxItemModel)))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel r3Intake = SOQLHelpers.getIntakeFromInboxId(r3InboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(r3Intake, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new CreateNewCaseFromIntakeFeature(r3Intake))
                .add(new SendAndValidateMDNStatusFeature(r3InboxItemModel, MDNStatusSnowflake.MDN_RECEIVED))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(r3InboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedR3AckData(r3Obj), UserType.EU_STANDARD_USER))
                .triggerWithoutLogin();
    }

    private InboxComponentModel getExpectedModel(InboxComponentModel inbox) {
        return InboxComponentModel.builder()
                .ackStatus(PENDING_ACK)
                .mdnStatus("Pending MDN")
                .build()
                .editOf(inbox);
    }
    private List<Map<String, String>> expectedR2Data(Ichicsr ichicsr) {
        List<Map<String, String>> expectedR2Data = new ArrayList<>();
        Map<String, String> icsrMessageHeader = new HashMap<>();
        icsrMessageHeader.put("M.1.1", "ichicsrack");
        icsrMessageHeader.put("M.1.2", "1.1");
        icsrMessageHeader.put("M.1.3", "1.0");
        icsrMessageHeader.put("M.1.4", "#");
        icsrMessageHeader.put("M.1.5", ichicsr.getIchicsrmessageheader().getMessagereceiveridentifier());
        icsrMessageHeader.put("M.1.6", ichicsr.getIchicsrmessageheader().getMessagesenderidentifier());
        icsrMessageHeader.put("M.1.7a", "204");
        icsrMessageHeader.put("M.1.7b", "#");
        expectedR2Data.add(icsrMessageHeader);

        Map<String, String> messageAcknowledgement = new HashMap<>();
        messageAcknowledgement.put("A.1.1", ichicsr.getIchicsrmessageheader().getMessagenumb());
        messageAcknowledgement.put("A.1.2", "#");
        messageAcknowledgement.put("A.1.3", ichicsr.getIchicsrmessageheader().getMessagesenderidentifier());
        messageAcknowledgement.put("A.1.4", ichicsr.getIchicsrmessageheader().getMessagereceiveridentifier());
        messageAcknowledgement.put("A.1.5a", "#");
        messageAcknowledgement.put("A.1.5b", "#");
        messageAcknowledgement.put("A.1.6", "All ICSR loaded into system");
        expectedR2Data.add(messageAcknowledgement);

        Map<String, String> reportAcknowledgementFirst = new HashMap<>();
        reportAcknowledgementFirst.put("B.1.1", ichicsr.getSafetyReport().get(0).getSafetyreportid());
        reportAcknowledgementFirst.put("B.1.2", ichicsr.getSafetyReport().get(0).getSafetyreportversion());
        reportAcknowledgementFirst.put("B.1.5", ichicsr.getSafetyReport().get(0).getCompanynumb());
        reportAcknowledgementFirst.put("B.1.7a", "#");
        reportAcknowledgementFirst.put("B.1.7b", "#");
        reportAcknowledgementFirst.put("B.1.8", "All ICSR loaded into system");
        reportAcknowledgementFirst.put("B.1.9", "#");
        expectedR2Data.add(reportAcknowledgementFirst);
        return expectedR2Data;
    }
    private List<Map<String, String>> expectedR3AckData(E2BR3 e2BR3) {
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
        messageAckFirst.put("ACK.B.r.6", "All ICSR loaded into system");
        messageAckFirst.put("ACK.B.r.7", "#");
        expectedData.add(messageAckFirst);

        return expectedData;
    }
}
