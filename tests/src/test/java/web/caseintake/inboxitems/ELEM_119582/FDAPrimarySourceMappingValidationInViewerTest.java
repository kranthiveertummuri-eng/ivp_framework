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

import static data.enums.caseintake.StorageFileName.PRIMARYSOURCE_FDA;
import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class FDAPrimarySourceMappingValidationInViewerTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;
    private Map<ReportSection, List<TableRowData>> resultMap;

    @TmsLinks({@TmsLink("ELEM-94028")})
    @Description("E2B | R2 FDA |Validation of Decoded Viewer Mapping for all fields of Reporter section")
    @Test(groups = {"ELEM-94028", "Regression","SmokeV7"})
    public void FDAPrimarySourceMappingValidationInViewerTest() {
        File file = getUniqueE2bR2Form(PRIMARYSOURCE_FDA);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        File xmlFile = new File(String.format("target/%s", file.getName()));
        Ichicsr obj = E2BXmlDeserializer.deserializeR2Xml(xmlFile);
        resultMap = E2BDataExtractor.extractDataFromObject(obj);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE,  UserType.STANDARD_USER))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.PRIMARY_SOURCE_INFO)))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-94028", pdfFile.getName());
        }
    }
        private SDDto getSDModel () {
            return SDDto.builder()
                    .fileName("Unredacted_"+inboxItemModel.getFileName().replace(".xml", "_001.xml"))
                    .storageFileType("XML")
                    .documentStatus("Extracted")
                    .build();
        }
    }
