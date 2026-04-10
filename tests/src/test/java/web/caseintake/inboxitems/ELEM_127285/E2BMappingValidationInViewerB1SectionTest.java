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

public class E2BMappingValidationInViewerB1SectionTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;
    private Ichicsr obj;
    private Map<ReportSection, List<TableRowData>> resultMap;

    @BeforeClass(alwaysRun = true)
    public void createE2BInbox() {
        File file = getUniqueE2bHaSwissMedicForm("ELEM-131095_B.1(all_elements_starts_with B.1).xml");
       inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        File xmlFile = new File(String.format("target/%s", inboxItemModel.getFileName().replaceAll("_utf8", "")));
        obj = E2BXmlDeserializer.deserializeR2Xml(xmlFile);
        resultMap = E2BDataExtractor.extractDataFromObject(obj);
    }

    @TmsLinks({@TmsLink("ELEM-131095")})
    @Description("CI | E2B | HA SwissMedic | Validate Mapping of B.1")
    @Test(groups = {"Formal", "ELEM-131095"})
    public void e2bMappingValidationForB1SectionTest() {
        final PatientComponentModel patientComponentModel = IntakeModelsFromIchicsrDataProvider.getPatientFromIchicsr(obj);
        List<MedicalHistoryComponentModel> patientMedicalHistoryListFromIchicsr = IntakeModelsFromIchicsrDataProvider.getPatientMedicalHistoryListFromIchicsr(obj);
        List<ProductHistoryComponentModel> productHistoryComponentModels = IntakeModelsFromIchicsrDataProvider.getPatientProductHistoryListFromIchicsr(obj);
        List<MedicalHistoryComponentModel> parentMedicalHistoryListFromIchicsr = IntakeModelsFromIchicsrDataProvider.getParentMedicalHistoryListFromIchicsr(obj);
        List<ProductHistoryComponentModel> parentHistoryComponentModels = IntakeModelsFromIchicsrDataProvider.getParentProductHistoryListFromIchicsr(obj);
        ParentComponentModel parentModel = IntakeModelsFromIchicsrDataProvider.getParentFromIchicsr(obj);
        add(new WaitUntilInboxProcessedFeature(inboxItemModel, getSDModel()))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.IN_CASE_OF_DEATH)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.PATIENT_INFO)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.RELEVANT_MEDICAL_HISTORY_OF_PARENT)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.MEDICAL_HISTORY)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.PARENT_INFO)))
                .add(new VerifyE2BBoxPreviewerDataFeature(inboxItemModel, getSDModel(), resultMap.get(ReportSection.DRUG_HISTORY)))
                .add(new VerifyPatientAllFieldsFeature(inboxItemModel, patientComponentModel))
                .add(new VerifyPatientMedicalHistoryAllFieldsFeature(inboxItemModel, patientMedicalHistoryListFromIchicsr))
                .add(new VerifyPatientProductHistoryAllFieldsFeature(inboxItemModel, productHistoryComponentModels))
                .add(new CloseSection(inboxItemModel))
                .add(new VerifyParentAllFieldsFeature(inboxItemModel, parentModel))
                .add(new VerifyParentMedicalHistoryAllFieldsFeature(inboxItemModel, parentMedicalHistoryListFromIchicsr))
                .add(new VerifyParentProductHistoryAllFieldsFeature(inboxItemModel, parentHistoryComponentModels))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-131095", pdfFile.getName());
        }
    }

    private SDDto getSDModel() {
        return SDDto.builder()
                .storageFileType("XML")
                .documentStatus("Extracted")
                .build();
    }
}
