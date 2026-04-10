package web.caseintake.inboxitems.ELEM_118936;

import data.dto.SDDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ACKStatus;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ClickACKAndVerifyACKFormPreviewFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang.StringUtils;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import repository.e2b.Ichicsr;
import synapsert.models.TestArtifactsCollection;
import util.e2b.E2BXmlDeserializer;
import utils.RandomUtil;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static data.enums.caseintake.StorageFileName.R2_EMA_NEW_PARTY_ID_MULTIPLE_ICSR;
import static utils.E2bFormUtil.getUniqueE2bR2EmaNewForm;
import static utils.FileUtil.getFileByName;

public class NewAckDecodedViewerR2EMADuplicateTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-121449")})
    @Description("E2B New Ack Decoded Viewer | R2 EMA Multiple ICSR | Duplicate -> NACK")
    @Test(groups = {"ELEM-121449","Formal", "Regression"})
    public void newAckDecodedViewerR2EMADuplicateTest() {
        File inputFile = getUniqueE2bR2EmaNewForm(R2_EMA_NEW_PARTY_ID_MULTIPLE_ICSR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inboxItemModel.getFileName()).replace("_utf8", ""));
        File renamedFile = new File(String.format("target/%s.xml", RandomUtil.getRandomString()));
        file.renameTo(renamedFile);
        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(renamedFile);

        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel(inboxItemModel)))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);

        InboxComponentModel duplicateInbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(renamedFile);

        add(new ClickACKAndVerifyACKFormPreviewFeature(duplicateInbox, ACKStatus.NEGATIVE_ACK.getName(), expectedE2BData(obj), UserType.EU_STANDARD_USER))
                .triggerWithoutLogin();
       List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
       for(File pdfFile: pdfFiles) {
           DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
           TestArtifactsCollection.addingArtifact("ELEM-121449", pdfFile.getName());
       }
    }

    private SDDto getSDModel(InboxComponentModel inboxItemModel) {
        return SDDto.builder()
                .fileName(StringUtils.substringBeforeLast(inboxItemModel.getFileName(), ".") + "_001.xml")
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }

    private List<Map<String, String>> expectedE2BData(Ichicsr ichicsr) {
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
        messageAcknowledgement.put("A.1.6", "Parsing error, no ICSR loaded into");
        messageAcknowledgement.put("A.1.7", "SGML parsing error, no data extracted");
        expectedData.add(messageAcknowledgement);

        return expectedData;
    }

}
