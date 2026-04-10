package web.caseintake.inboxitems.ELEM_127285;

import data.dto.SDDto;
import data.enums.AppUser;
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

public class E2BMappingValidationInViewerB2toB5SectionTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;
    private Ichicsr obj;
    private Map<ReportSection, List<TableRowData>> resultMap;

    @BeforeClass(alwaysRun = true)
    public void createE2BInbox() {
        File file = getUniqueE2bHaSwissMedicForm("ELEM-131096 B2_to_B5_SwissMedic.xml");
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        File xmlFile = new File(String.format("target/%s", inboxItemModel.getFileName().replaceAll("_utf8", "")));
        obj = E2BXmlDeserializer.deserializeR2Xml(xmlFile);
        resultMap = E2BDataExtractor.extractDataFromObject(obj);
    }

    @TmsLinks({@TmsLink("ELEM-131096")})
    @Description("CI | E2B | HA SwissMedic | Validate Mapping of B.2, B.3, B.4 & B.5")
    @Test(groups = {"Formal", "ELEM-131096"})
    public void e2bMappingValidationForB2toB6SectionsTest() {
        List<ProductComponentModel> products = IntakeModelsFromIchicsrDataProvider.getProductsListFromIchicsr(obj);
        List<EventComponentModel> events = IntakeModelsFromIchicsrDataProvider.getEventsFromIchicsr(obj);
        List<PatientLabTestComponentModel> labTests = IntakeModelsFromIchicsrDataProvider.getLabTestsFromIchicsr(obj);
        NarrativeCaseCommentsModel narrativeCaseComments = IntakeModelsFromIchicsrDataProvider.getNarrativeCaseCommentsFromIchicsr(obj);
        add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.REACTION_INFO)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.DRUG_INFO)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.RELATEDNESS_OF_DRUG_REACTION)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.ACTIVE_SUBSTANCE)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.LAB_TEST_INFO)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.SUMMARY)))
                .add(new ChangeOwnerFromIntakeRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_JAPAN_SUPERVISOR.getName()))
                .add(new VerifyProductAllFieldsFeature(products))
                .add(new VerifyEventAllFieldsFeature(events))
                .add(new VerifyNarrativeAllFieldsFeature(narrativeCaseComments))
                .add(new CloseSection(inboxItemModel))
                .add(new OpenPatientRelatedListFeature(inboxItemModel))
                .add(new VerifyPatientLabTestsFieldsFeature(inboxItemModel, labTests, true))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-131096", pdfFile.getName());
        }
    }


    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
