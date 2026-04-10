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

import static data.enums.caseintake.StorageFileName.FDANARRATIVESUMMARY;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class FDANarrativeSummaryMappingValidationTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;
    private File xmlFile;
    private Map<ReportSection, List<TableRowData>> resultMap;

    @TmsLinks({@TmsLink("ELEM-94242")})
    @Description("E2B | R2 FDA | Validation of Decoded Viewer Mapping for all fields of Narrative Summary and result of test section")
    @Test(groups = {"Regression"})
    public void fDANarrativeSummaryMappingValidationTest() {
        File file = getUniqueE2bR2Form(FDANARRATIVESUMMARY);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        xmlFile = new File(String.format("target/%s", inboxItemModel.getFileName().replaceAll("_utf8", "")));
        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(xmlFile);
        resultMap = E2BDataExtractor.extractDataFromObject(obj);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.SUMMARY)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.LAB_TEST_INFO), false))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-94242", pdfFile.getName());
        }
    }
        private SDDto getSDModel () {
            return SDDto.builder()
                    .storageFileType("XML")
                    .documentStatus("Extracted")
                    .build();
        }
    }
