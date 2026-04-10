package web.caseintake.inboxitems.ELEM_118936;

import data.enums.AppUser;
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
import org.apache.commons.lang3.StringUtils;
import org.testng.Assert;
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

import static data.enums.caseintake.StorageFileName.R2_FDA_MULTIPLE_ICSR;
import static utils.E2bFormUtil.getUniqueE2bR2NewForm;
import static utils.FileUtil.getFileByName;

public class NewAckDecodedViewerR2FDAMultipleICSRNewCaseTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-120504"), @TmsLink("ELEM-123456")})
    @Description("E2B New Ack Decoded Viewer | R2 FDA Multiple ICSR | New Case -> ACK")
    @Test(groups = {"ELEM-120504", "ELEM-123456", "Formal", "Regression", "Smoke", "SmokeV7", "ACK", "R2FDA", "SanityV7"})
    public void newAckDecodedViewerR2FDAMultipleICSRNewCaseTest() {
        File inputfile = getUniqueE2bR2NewForm(R2_FDA_MULTIPLE_ICSR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        File file = getFileByName((inboxItemModel.getFileName()).replaceAll("_utf8_\\d*", StringUtils.EMPTY));
        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(file);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.US_SUPERVISOR_USER);
        Assert.assertTrue(intakes.size() >= 3, "Expected >= 3 intakes, but found " + intakes.size());

        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intakes.get(0)))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intakes.get(1)))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(2), AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new CreateNewCaseFromIntakeFeature(intakes.get(2)))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.POSITIVE_ACK.getName(), expectedAckData(obj), UserType.STANDARD_USER))
                .triggerWithoutLogin();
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
        messageAcknowledgement.put("A.1.6", "All ICSR loaded into system");
        expectedData.add(messageAcknowledgement);

        Map<String, String> reportAcknowledgementFirst = new HashMap<>();
        reportAcknowledgementFirst.put("B.1.1", ichicsr.getSafetyReport().get(0).getSafetyreportid());
        reportAcknowledgementFirst.put("B.1.2", ichicsr.getSafetyReport().get(0).getSafetyreportversion());
        reportAcknowledgementFirst.put("B.1.5", ichicsr.getSafetyReport().get(0).getCompanynumb());
        reportAcknowledgementFirst.put("B.1.7a", "#");
        reportAcknowledgementFirst.put("B.1.7b", "#");
        reportAcknowledgementFirst.put("B.1.8", "ICSR message successfully loaded");
        reportAcknowledgementFirst.put("B.1.9", "#");
        expectedData.add(reportAcknowledgementFirst);

        Map<String, String> reportAcknowledgementSecond = new HashMap<>();
        reportAcknowledgementSecond.put("B.1.1", ichicsr.getSafetyReport().get(1).getSafetyreportid());
        reportAcknowledgementSecond.put("B.1.2", ichicsr.getSafetyReport().get(1).getSafetyreportversion());
        reportAcknowledgementSecond.put("B.1.5", ichicsr.getSafetyReport().get(1).getCompanynumb());
        reportAcknowledgementSecond.put("B.1.7a", "#");
        reportAcknowledgementSecond.put("B.1.7b", "#");
        reportAcknowledgementSecond.put("B.1.8", "ICSR message successfully loaded");
        reportAcknowledgementSecond.put("B.1.9", "#");
        expectedData.add(reportAcknowledgementSecond);

        return expectedData;
    }

}
