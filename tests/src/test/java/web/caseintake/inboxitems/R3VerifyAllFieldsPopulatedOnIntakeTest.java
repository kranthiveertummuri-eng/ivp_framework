package web.caseintake.inboxitems;

import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.*;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.chromium.OpenCaseIntakeAppAndOpenIntakeByIdFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import repository.e2b.E2BR3;
import repository.e2b.IntakeModelsFromE2BR3DataProvider;
import util.e2b.E2BXmlDeserializer;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.Collections;
import java.util.List;

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;
import static utils.FileUtil.getFileByName;

public class R3VerifyAllFieldsPopulatedOnIntakeTest extends CIBaseWebTest {

    private InboxComponentModel inbox;
    private E2BR3 r3;

    @TmsLinks({@TmsLink("ELEM-148283")})
    @Description("UAT | CI | Regression | R3 xml | Verify all relevant data in all section and subsection should display at CSR form Correctly")
    @Test(groups = {"UAT", "ELEM-148283"})
    public void r2VerifyAllFieldsPopulatedOnIntakeTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.E2B_R3_FUL_CASE);
        inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        File file = getFileByName((inbox.getFileName()).replace("_utf8", ""));
        r3 = E2BXmlDeserializer.deserializeR3Xml(file);

        PatientComponentModel patient = IntakeModelsFromE2BR3DataProvider.getPatientFromE2BR3(r3);
        StudyComponentModel study = IntakeModelsFromE2BR3DataProvider.getStudyFromE2BR3(r3);
        ParentComponentModel parent = IntakeModelsFromE2BR3DataProvider.getParentFromE2BR3(r3);
        List<ProductHistoryComponentModel> patientProductHistoryModels = Collections.singletonList(IntakeModelsFromE2BR3DataProvider.getPatientProductHistoryListFromE2BR3(r3));
        List<MedicalHistoryComponentModel> patientMedicalHistoryModels = Collections.singletonList(IntakeModelsFromE2BR3DataProvider.getPatientMedicalHistoryListFromE2BR3(r3));
        List<MedicalHistoryComponentModel> parentMedicalHistoryModels = Collections.singletonList(IntakeModelsFromE2BR3DataProvider.getParentMedicalHistoryFromE2BR3(r3));
        List<ProductHistoryComponentModel> parentProductHistoryModels = Collections.singletonList(IntakeModelsFromE2BR3DataProvider.getParentProductHistoryListFromE2BR3(r3));
        List<EventComponentModel> events = Collections.singletonList(IntakeModelsFromE2BR3DataProvider.getEventsFromE2BR3(r3));
        List<PatientLabTestComponentModel> labTestModels = Collections.singletonList(IntakeModelsFromE2BR3DataProvider.getLabTestsFromE2BR3(r3));
        List<ProductComponentModel> products = IntakeModelsFromE2BR3DataProvider.getProductsListFromE2BR3(r3);
        ReportersComponentModel reporter = IntakeModelsFromE2BR3DataProvider.getReporterFromE2BR3(r3);

        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER)).trigger(AppUser.CASE_INTAKE_EU_USER1);
        IntakeComponentModel intakeModel = SOQLHelpers.getIntakeModelByInboxId(inbox.getId(), UserType.STANDARD_USER);
        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(intakeModel.getIntakeId(), intakeModel))
                .add(new VerifyProductAllFieldsFeature(products))
                .add(new VerifyEventAllFieldsFeature(events))
                .add(new OpenPatientRelatedListFeature(inbox))
                .add(new VerifyPatientLabTestsFieldsFeature(inbox, labTestModels, false))
                .add(new VerifyPatientAllFieldsFeature(inbox, patient))
                .add(new VerifyPatientMedicalHistoryAllFieldsFeature(inbox, patientMedicalHistoryModels))
                .add(new VerifyPatientProductHistoryAllFieldsFeature(inbox, patientProductHistoryModels))
                .add(new CloseSection(inbox))
                .add(new VerifyParentAllFieldsFeature(inbox, parent))
                .add(new VerifyParentMedicalHistoryAllFieldsFeature(inbox, parentMedicalHistoryModels))
                .add(new VerifyParentProductHistoryAllFieldsFeature(inbox, parentProductHistoryModels))
                .add(new VerifyReporterAllFieldsFeature(inbox, reporter))
                .add(new CloseSection(inbox))
                .add(new VerifyStudyAllFieldsFeature(inbox, study))
                .triggerWithoutLogin();
    }
}
