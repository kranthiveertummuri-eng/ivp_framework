package web.caseintake.inboxitems.ELEM_119582;

import data.dto.SDDto;
import data.enums.AppUser;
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

import static data.enums.caseintake.StorageFileName.NARRATIVE_SUMMARY_EMA;
import static utils.E2bFormUtil.getUniqueE2bR2EmaNewForm;

public class R2EMAMappingValidationInViewerTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;
    private File xmlFile;
    private Map<ReportSection, List<TableRowData>> resultMap;

    @BeforeClass(alwaysRun = true)
    public void createR2EMAInbox() {
        File inputFile = getUniqueE2bR2EmaNewForm(NARRATIVE_SUMMARY_EMA);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        xmlFile = new File(String.format("target/%s", inboxItemModel.getFileName().replaceAll("_utf8", "")));
        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(xmlFile);
        resultMap = E2BDataExtractor.extractDataFromObject(obj);
    }

    @TmsLinks({@TmsLink("ELEM-94166")})
    @Description("E2B | R2 EMA | Validation of Decoded Viewer Mapping for all fields of Safety Report Elements section for R2 EMA")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 1)
    public void r2EMASafetyReportMappingValidationInViewerTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.MESSAGE_HEADER)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.SAFETY_REPORT_INFO), false))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-94166", pdfFile.getName());
        }
    }
    @TmsLinks({@TmsLink("ELEM-94241")})
    @Description("E2B | R2 EMA | Validation of Decoded Viewer Mapping for all fields of Narrative Summary and result of test section")
    @Test(groups = {"Regression", "E2B", "E2BViewer"}, priority = 2)
    public void r2EMANarrativeMappingValidationInViewerTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.LAB_TEST_INFO)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.SUMMARY), false))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-94241", pdfFile.getName());
        }
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
