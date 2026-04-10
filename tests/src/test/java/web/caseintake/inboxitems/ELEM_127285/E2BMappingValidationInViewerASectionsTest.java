package web.caseintake.inboxitems.ELEM_127285;

import data.dto.SDDto;
import data.models.caseintake.*;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.VerifyE2BBoxPreviewerDataFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import helpers.E2BDataExtractor;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import repository.e2b.Ichicsr;
import repository.e2b.IntakeModelsFromIchicsrDataProvider;
import repository.e2b.ReportSection;
import repository.e2b.TableRowData;
import synapsert.models.TestArtifactsCollection;
import util.e2b.E2BXmlDeserializer;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bHaSwissMedicForm;

public class E2BMappingValidationInViewerASectionsTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;
    private Ichicsr obj;
    private Map<ReportSection, List<TableRowData>> resultMap;

    @BeforeClass(alwaysRun = true)
    public void createE2BInbox() {
        File file = getUniqueE2bHaSwissMedicForm("ELEM-131094_SwissMedic.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        File xmlFile = new File(String.format("target/%s", inboxItemModel.getFileName().replaceAll("_utf8", "")));
        obj = E2BXmlDeserializer.deserializeR2Xml(file);
        resultMap = E2BDataExtractor.extractDataFromObject(obj);
    }

    @TmsLinks({@TmsLink("ELEM-131094")})
    @Description("CI | E2B | HA SwissMedic | Validate Mapping of A.1 , A.1.11, A.2, A.3.1 & A.3.2")
    @Test(groups = {"Formal", "ELEM-131094"})
    public void mappingValidationForASectionsTest() {
        List<ReferenceComponentModel> references = IntakeModelsFromIchicsrDataProvider.getReferencesFromIchicsr(obj);
        ReportersComponentModel model = IntakeModelsFromIchicsrDataProvider.getReportersFromIchicsr(obj).get(0);
        StudyComponentModel study = IntakeModelsFromIchicsrDataProvider.getStudiesFromIchicsr(obj).get(0);
        LiteratureComponentModel literature = IntakeModelsFromIchicsrDataProvider.getLiteratureFromIchicsr(obj).get(0);

        add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.SAFETY_REPORT_INFO)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.DUPLICATE_REPORT_INFORMATION)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.SENDER_INFO)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.RECEIVER_INFO)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.PRIMARY_SOURCE_INFO)))
                .add(new VerifyReferenceRecordsFeature(inboxItemModel, references))
                .add(new VerifyReporterAllFieldsFeature(inboxItemModel, model))
                .add(new CloseSection(inboxItemModel))
                .add(new VerifyStudyAllFieldsFeature(inboxItemModel, study))
                .add(new CloseSection(inboxItemModel))
                .add(new VerifyLiteratureAllFieldsFeature(inboxItemModel, literature))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-131094", pdfFile.getName());
        }
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
