package web.caseintake.inboxitems.ELEM_118936;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import domain.web.featuresimpl.caseintake.intakeitems.MarkIntakeInvalidFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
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

public class NewAckDecodedViewerR2FDAMultipleICSRIntakeInvalidTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121204")})
    @Description("E2B New Ack Decoded Viewer | R2 FDA Multiple ICSR | Intake Invalid -> NACK")
    @Test(groups = {"ELEM-121204","Formal", "Regression", "Sanity"})
    public void newAckDecodedViewerR2FDAMultipleICSRIntakeInvalidTest() {
        File inputFile = getUniqueE2bR2NewForm(R2_FDA_MULTIPLE_ICSR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inboxItemModel.getFileName()).replace("_utf8", ""));
        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(file);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel(inboxItemModel)))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger();

        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.STANDARD_USER);
        Assert.assertEquals(intakes.size(), 3, "Expected 3 intakes, but found " + intakes.size());

        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkIntakeInvalidFeature(intakes.get(0), InboxInvalidReason.PATIENT_INFORMATION_MISSING))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkIntakeInvalidFeature(intakes.get(1), InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(2), AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new MarkIntakeInvalidFeature(intakes.get(2), InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName(), expectedAckData(obj)))
                .triggerWithoutLogin();
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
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
        icsrMessageHeader.put("M.1.7a", "#");
        icsrMessageHeader.put("M.1.7b", "#");
        expectedData.add(icsrMessageHeader);

        Map<String, String> messageAcknowledgement = new HashMap<>();
        messageAcknowledgement.put("A.1.1", ichicsr.getIchicsrmessageheader().getMessagenumb());
        messageAcknowledgement.put("A.1.2", "#");
        messageAcknowledgement.put("A.1.3", ichicsr.getIchicsrmessageheader().getMessagesenderidentifier());
        messageAcknowledgement.put("A.1.4", ichicsr.getIchicsrmessageheader().getMessagereceiveridentifier());
        messageAcknowledgement.put("A.1.5a", "#");
        messageAcknowledgement.put("A.1.5b", "#");
        messageAcknowledgement.put("A.1.6", "Partial acceptance");
        expectedData.add(messageAcknowledgement);

        Map<String, String> firstReportAcknowledgement = new HashMap<>();
        Ichicsr.SafetyReport safetyReport = ichicsr.getSafetyReport().get(0);
        firstReportAcknowledgement.put("B.1.1", safetyReport.getSafetyreportid());
        firstReportAcknowledgement.put("B.1.2", safetyReport.getSafetyreportversion());
        firstReportAcknowledgement.put("B.1.5", safetyReport.getCompanynumb());
        firstReportAcknowledgement.put("B.1.7a", "102");
        firstReportAcknowledgement.put("B.1.7b", "#");
        firstReportAcknowledgement.put("B.1.8", "Partial acceptance");
        firstReportAcknowledgement.put("B.1.9", "Patient Information missing");
        expectedData.add(firstReportAcknowledgement);

        Map<String, String> secondReportAcknowledgement = new HashMap<>();
        Ichicsr.SafetyReport safetyReportSecond = ichicsr.getSafetyReport().get(1);
        secondReportAcknowledgement.put("B.1.1", safetyReportSecond.getSafetyreportid());
        secondReportAcknowledgement.put("B.1.2", safetyReportSecond.getSafetyreportversion());
        secondReportAcknowledgement.put("B.1.5", safetyReportSecond.getCompanynumb());
        secondReportAcknowledgement.put("B.1.7a", "102");
        secondReportAcknowledgement.put("B.1.7b", "#");
        secondReportAcknowledgement.put("B.1.8", "Partial acceptance");
        secondReportAcknowledgement.put("B.1.9", "Event Information missing");
        expectedData.add(secondReportAcknowledgement);

        Map<String, String> thirdReportAcknowledgement = new HashMap<>();
        Ichicsr.SafetyReport safetyReportThird = ichicsr.getSafetyReport().get(2);
        thirdReportAcknowledgement.put("B.1.1", safetyReportThird.getSafetyreportid());
        thirdReportAcknowledgement.put("B.1.2", safetyReportThird.getSafetyreportversion());
        thirdReportAcknowledgement.put("B.1.5", safetyReportThird.getCompanynumb());
        thirdReportAcknowledgement.put("B.1.7a", "102");
        thirdReportAcknowledgement.put("B.1.7b", "#");
        thirdReportAcknowledgement.put("B.1.8", "Partial acceptance");
        thirdReportAcknowledgement.put("B.1.9", "Event Information missing");
        expectedData.add(thirdReportAcknowledgement);

        return expectedData;
    }

}
