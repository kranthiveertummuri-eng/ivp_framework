package web.caseintake.inboxitems.ELEM_119582;

import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.UserType;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import helpers.E2BDataExtractor;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import data.dto.SDDto;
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

import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class FDASafetyReportMappingValidationInViewerTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;
    private File xmlFile;
    private Map<ReportSection, List<TableRowData>> resultMap;

    @BeforeClass(alwaysRun = true)
    public void createFDAInbox() {
        File inputfile = getUniqueE2bR2Form();
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        xmlFile = new File(String.format("target/%s", inboxItemModel.getFileName().replaceAll("_utf8", "")));
        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(xmlFile);
        resultMap = E2BDataExtractor.extractDataFromObject(obj);
    }

    @TmsLinks({@TmsLink("ELEM-94167")})
    @Description("E2B | R2 FDA | Validation of Decoded Viewer Mapping for all fields of Safety Report Elements section")
    @Test(groups = {"Regression"})
    public void FDASafetyReportMappingValidationInViewerTest() {
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.MESSAGE_HEADER)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.SAFETY_REPORT_INFO),false))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-94167", pdfFile.getName());
        }
    }
        private SDDto getSDModel () {
            return SDDto.builder()
                    .storageFileType("XML")
                    .documentStatus("Extracted")
                    .build();
        }
    }
