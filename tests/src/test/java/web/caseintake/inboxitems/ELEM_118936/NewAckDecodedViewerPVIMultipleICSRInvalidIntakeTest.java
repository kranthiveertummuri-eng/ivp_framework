package web.caseintake.inboxitems.ELEM_118936;

import com.codeborne.selenide.Selenide;
import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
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

import static utils.E2bFormUtil.getUniqueE2bPviNewForm;
import static utils.FileUtil.getFileByName;

public class NewAckDecodedViewerPVIMultipleICSRInvalidIntakeTest extends CIBaseWebTest {


    @TmsLinks({@TmsLink("ELEM-121425")})
    @Description("E2B New Ack Decoded Viewer | PVI Multiple ICSR | Intake Invalid -> NACK")
    @Test(groups = {"ELEM-121425","Sanity"})
    public void newAckDecodedViewerPVIMultipleICSRInvalidIntakeTest() {
        File inputFile = getUniqueE2bPviNewForm(StorageFileName.R2_PVI_MULTIPLE_ICSR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inboxItemModel.getFileName()).replace("_utf8", ""));

        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(file);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel(inboxItemModel)))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        List<InboxComponentModel> intakes = SOQLHelpers.getIntakesFromInbox(inboxItemModel, UserType.EU_STANDARD_USER);
        Assert.assertEquals(intakes.size(), 2, "Expected 2 intakes, but found " + intakes.size());
        Selenide.sleep(60000);
        add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(0), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new MarkIntakeInvalidFeature(intakes.get(0), InboxInvalidReason.PATIENT_INFORMATION_MISSING))
                .add(new ChangeOwnerFromIntakeRecordFeature(intakes.get(1), AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new MarkIntakeInvalidFeature(intakes.get(1), InboxInvalidReason.EVENT_INFORMATION_MISSING))
                .add(new ClickACKAndVerifyACKFormPreviewFeature(inboxItemModel, ACKStatus.NEGATIVE_ACK.getName(), expectedAckData(obj), UserType.EU_STANDARD_USER))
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
        messageAcknowledgement.put("A.1.6", "Partial acceptance, not all ICSR loaded");
        expectedData.add(messageAcknowledgement);

        Map<String, String> reportAcknowledgementFirst = new HashMap<>();
        reportAcknowledgementFirst.put("B.1.1", ichicsr.getSafetyReport().get(0).getSafetyreportid());
        reportAcknowledgementFirst.put("B.1.2", "0");
        reportAcknowledgementFirst.put("B.1.5", ichicsr.getSafetyReport().get(0).getCompanynumb());
        reportAcknowledgementFirst.put("B.1.7a", "#");
        reportAcknowledgementFirst.put("B.1.7b", "#");
        reportAcknowledgementFirst.put("B.1.8", "Partial acceptance, not all ICSR loaded");
        reportAcknowledgementFirst.put("B.1.9", "Information missing");
        expectedData.add(reportAcknowledgementFirst);

        Map<String, String> reportAcknowledgementSecond = new HashMap<>();
        reportAcknowledgementSecond.put("B.1.1", ichicsr.getSafetyReport().get(1).getSafetyreportid());
        reportAcknowledgementSecond.put("B.1.2", "0");
        reportAcknowledgementSecond.put("B.1.5", ichicsr.getSafetyReport().get(1).getCompanynumb());
        reportAcknowledgementSecond.put("B.1.7a", "#");
        reportAcknowledgementSecond.put("B.1.7b", "#");
        reportAcknowledgementSecond.put("B.1.8", "Partial acceptance, not all ICSR loaded");
        reportAcknowledgementSecond.put("B.1.9", "Information missing");
        expectedData.add(reportAcknowledgementSecond);

        return expectedData;
    }
}
