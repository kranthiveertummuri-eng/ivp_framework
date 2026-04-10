package web.caseintake.inboxitems;

import data.models.caseintake.*;
import data.picklists.DocumentExtractionStatusCIIB;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.chromium.OpenCaseIntakeAppAndOpenIntakeByIdFeature;
import helpers.E2BDataExtractor;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import repository.e2b.Ichicsr;
import repository.e2b.IntakeModelsFromIchicsrDataProvider;
import repository.e2b.ReportSection;
import repository.e2b.TableRowData;
import util.e2b.E2BXmlDeserializer;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.List;
import java.util.Map;

import static utils.E2bFormUtil.getUniqueE2bR2Form;

public class R2VerifyAllFieldsPopulatedOnIntakeTest extends CIBaseWebTest {

    private InboxComponentModel inboxItemModel;
    private Ichicsr obj;
    private Map<ReportSection, List<TableRowData>> resultMap;

    @BeforeClass(alwaysRun = true)
    public void createE2BInbox() {
        File file = getUniqueE2bR2Form(StorageFileName.E2B_R2_FUL_CASE);
        inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(file);
        File xmlFile = new File(String.format("target/%s", inboxItemModel.getFileName().replaceAll("_utf8", "")));
        obj = E2BXmlDeserializer.deserializeR2Xml(xmlFile);
        resultMap = E2BDataExtractor.extractDataFromObject(obj);
    }

    @TmsLinks({@TmsLink("ELEM-148281")})
    @Description("UAT | CI | Regression | R2 xml | Verify all relevant data in all section and subsection should display at CSR form Correctly")
    @Test(groups = {"UAT", "ELEM-148281"})
    public void r2VerifyAllFieldsPopulatedOnIntakeTest() {
        List<ProductComponentModel> products = IntakeModelsFromIchicsrDataProvider.getProductsListFromIchicsr(obj);
        List<EventComponentModel> events = IntakeModelsFromIchicsrDataProvider.getEventsFromIchicsr(obj);
        List<PatientLabTestComponentModel> labTests = IntakeModelsFromIchicsrDataProvider.getLabTestsFromIchicsr(obj);
        NarrativeCaseCommentsModel narrativeCaseComments = IntakeModelsFromIchicsrDataProvider.getNarrativeCaseCommentsFromIchicsr(obj);
        final PatientComponentModel patientComponentModel = IntakeModelsFromIchicsrDataProvider.getPatientFromIchicsr(obj);
        List<MedicalHistoryComponentModel> patientMedicalHistoryListFromIchicsr = IntakeModelsFromIchicsrDataProvider.getPatientMedicalHistoryListFromIchicsr(obj);
        List<ProductHistoryComponentModel> productHistoryComponentModels = IntakeModelsFromIchicsrDataProvider.getPatientProductHistoryListFromIchicsr(obj);
        List<MedicalHistoryComponentModel> parentMedicalHistoryListFromIchicsr = IntakeModelsFromIchicsrDataProvider.getParentMedicalHistoryListFromIchicsr(obj);
        List<ProductHistoryComponentModel> parentHistoryComponentModels = IntakeModelsFromIchicsrDataProvider.getParentProductHistoryListFromIchicsr(obj);
        ReportersComponentModel reportersModel = IntakeModelsFromIchicsrDataProvider.getReportersFromIchicsr(obj).get(0);
        StudyComponentModel study = IntakeModelsFromIchicsrDataProvider.getStudiesFromIchicsr(obj).get(0);
        LiteratureComponentModel literature = IntakeModelsFromIchicsrDataProvider.getLiteratureFromIchicsr(obj).get(0);

        ParentComponentModel parentModel = IntakeModelsFromIchicsrDataProvider.getParentFromIchicsr(obj);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER)).trigger();
        IntakeComponentModel intakeModel = SOQLHelpers.getIntakeModelByInboxId(inboxItemModel.getId(), UserType.STANDARD_USER);
        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(intakeModel.getIntakeId(), intakeModel))
                .add(new VerifyProductAllFieldsFeature(products))
                .add(new VerifyEventAllFieldsFeature(events))
                .add(new VerifyNarrativeAllFieldsFeature(narrativeCaseComments))
                .add(new CloseSection(inboxItemModel))
                .add(new OpenPatientRelatedListFeature(inboxItemModel))
                .add(new VerifyPatientLabTestsFieldsFeature(inboxItemModel, labTests, false))
                .add(new VerifyPatientAllFieldsFeature(inboxItemModel, patientComponentModel))
                .add(new VerifyPatientMedicalHistoryAllFieldsFeature(inboxItemModel, patientMedicalHistoryListFromIchicsr))
                .add(new VerifyPatientProductHistoryAllFieldsFeature(inboxItemModel, productHistoryComponentModels))
                .add(new CloseSection(inboxItemModel))
                .add(new VerifyParentAllFieldsFeature(inboxItemModel, parentModel))
                .add(new VerifyParentMedicalHistoryAllFieldsFeature(inboxItemModel, parentMedicalHistoryListFromIchicsr))
                .add(new VerifyParentProductHistoryAllFieldsFeature(inboxItemModel, parentHistoryComponentModels))
                .add(new VerifyReporterAllFieldsFeature(inboxItemModel, reportersModel))
                .add(new CloseSection(inboxItemModel))
                .add(new VerifyStudyAllFieldsFeature(inboxItemModel, study))
                .add(new CloseSection(inboxItemModel))
                .add(new VerifyLiteratureAllFieldsFeature(inboxItemModel, literature))
                .triggerWithoutLogin();
    }
}
