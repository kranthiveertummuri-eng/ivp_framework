package web.caseintake.inboxitems.ELEM_119582;

import data.dto.SDDto;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import helpers.E2BDataExtractor;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import repository.e2b.Ichicsr;
import repository.e2b.ReportSection;
import repository.e2b.TableRowData;
import synapsert.models.TestArtifactsCollection;
import util.e2b.E2BXmlDeserializer;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;
import java.util.Map;

import static data.enums.caseintake.StorageFileName.E2B_PVI_FULL;
import static utils.E2bFormUtil.getUniqueE2bPviForm;

public class PVIMappingValidationInViewerTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;
    private File xmlFile;
    private Map<ReportSection, List<TableRowData>> resultMap;

    @BeforeClass(alwaysRun = true)
    public void createPVIInbox() {
        File file = getUniqueE2bPviForm(E2B_PVI_FULL);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        xmlFile = new File(String.format("target/%s", inboxItemModel.getFileName().replaceAll("_utf8", "")));
        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(xmlFile);
        resultMap = E2BDataExtractor.extractDataFromObject(obj);
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Message Header using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 1)
    public void pviMappingValidationForMessageHeaderSectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.MESSAGE_HEADER)))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-112123,ELEM-103138,ELEM-103154", pdfFile.getName());
        }
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Safety Report Info using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 2)
    public void pviMappingValidationForSafetyReportInfoSectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.SAFETY_REPORT_INFO), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Primary Source Info using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 3)
    public void pviMappingValidationForPrimarySourceInfoSectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.PRIMARY_SOURCE_INFO), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Lab Test Info using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 4, enabled = false)
    public void pviMappingValidationForLabTestInfoSectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.LAB_TEST_INFO), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Drug History using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 5)
    public void pviMappingValidationForDrugHistorySectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.DRUG_HISTORY), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Parent Info section using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 6)
    public void pviMappingValidationForParentInfoSectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.PARENT_INFO), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Patient Info section using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 7)
    public void pviMappingValidationForPatientInfoSectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.PATIENT_INFO), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Reaction Info section using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 8)
    public void pviMappingValidationForReactionInfoSectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.REACTION_INFO), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Drug Info section using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 9)
    public void pviMappingValidationForDrugInfoSectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.DRUG_INFO), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Receiver Info section using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 10)
    public void pviMappingValidationForReceiverInfoSectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.RECEIVER_INFO), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Sender Info section using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 11)
    public void pviMappingValidationForSenderInfoSectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.SENDER_INFO), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Summary section using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 12)
    public void pviMappingValidationForSummarySectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.SUMMARY), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Relevant Medical History of Parent section using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 13)
    public void pviMappingValidationForRelevantMedicalHistoryOfParentSectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.RELEVANT_MEDICAL_HISTORY_OF_PARENT), false))
                .trigger();
    }

    @TmsLinks({@TmsLink("ELEM-112123"),@TmsLink("ELEM-103138"),@TmsLink("ELEM-103154")})
    @Description("E2B | PVI | Validation of Decoded Viewer Mapping for all fields of Relevant Medical History section using PDF file")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 14)
    public void pviMappingValidationForRelevantMedicalHistorySectionTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.MEDICAL_HISTORY), false))
                .trigger();
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
