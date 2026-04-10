package web.caseintake.intakeitems.ELEM_106797;

import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.caseintake.StorageFileName;
import data.enums.caseintake.UserType;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientLabTestComponentModel;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseprocessing.ClosePrintReportWindowFeature;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static utils.E2bFormUtil.getUniqueE2bR3NewForm;

public class VerifyR3LabTestResultsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-108013")})
    @Description("E2B R3 || Lab Test Results Null Flavor Update || Verify the Test Results on Intake and E2B Viewer")
    @Test(groups = {"Regression"})
    public void verifyR3LabTestResultsTest() {
        File inputFile = getUniqueE2bR3NewForm(StorageFileName.R3_NULLFLAVOUR);
        InboxComponentModel inboxItemModel = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputFile);
        add(new ChangeOwnerFromRecordFeature(inboxItemModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inboxItemModel, DocumentExtractionStatusCIIB.COMPLETE, UserType.EU_STANDARD_USER))
                .add(new AcceptAllGroupsFeature(inboxItemModel))
                .trigger(AppUser.CASE_INTAKE_EU_USER1);
        InboxComponentModel intakeModel = SOQLHelpers.getIntakeFromInboxId(inboxItemModel, UserType.EU_STANDARD_USER);
        add(new ChangeOwnerFromIntakeRecordFeature(intakeModel, AppUser.CASE_INTAKE_EU_USER1.getName()))
                .add(new OpenPatientRelatedListFeature(intakeModel))
                .add(new VerifyPatientLabTestsFieldsFeature(intakeModel, getLabTestModels(), true))
                .add(new CloseSection(intakeModel))
                .add(new GeneratePrintReportFeature(intakeModel, true))
                .add(new VerifyPrintReportNotificationFeature(intakeModel))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel()))
                .add(new ClosePrintReportWindowFeature())
                .triggerWithoutLogin();
    }

    private List<PatientLabTestComponentModel> getLabTestModels() {
        List<PatientLabTestComponentModel> models = new ArrayList<>();
        models.add(getLabTestModel1());
        models.add(getLabTestModel2());
        models.add(getLabTestModel3());
        models.add(getLabTestModel4());
        models.add(getLabTestModel5());
        models.add(getLabTestModel6());
        return models;
    }

    private PatientLabTestComponentModel getLabTestModel1() {
        return PatientLabTestComponentModel.builder()
                .labTestAsReported("Blood pressure")
                .result(">=4")
                .labTestUnit("#/HPF")
                .build();
    }

    private PatientLabTestComponentModel getLabTestModel2() {
        return PatientLabTestComponentModel.builder()
                .labTestAsReported("TSH")
                .result("<=4")
                .labTestUnit("#/HPF")
                .build();
    }

    private PatientLabTestComponentModel getLabTestModel3() {
        return PatientLabTestComponentModel.builder()
                .labTestAsReported("anti-thyroid peroxidase antibody")
                .result("<4")
                .labTestUnit("#/HPF")
                .build();
    }

    private PatientLabTestComponentModel getLabTestModel4() {
        return PatientLabTestComponentModel.builder()
                .labTestAsReported("calcium")
                .result("<=4")
                .labTestUnit("#/HPF")
                .build();
    }

    private PatientLabTestComponentModel getLabTestModel5() {
        return PatientLabTestComponentModel.builder()
                .labTestAsReported("Tri-iodothyronine free")
                .result("<=4")
                .labTestUnit("#/HPF")
                .build();
    }

    private PatientLabTestComponentModel getLabTestModel6() {
        return PatientLabTestComponentModel.builder()
                .labTestAsReported("TSH")
                .result(">4")
                .labTestUnit("#/HPF")
                .build();
    }

    private List<PrintDto> getVerifyPrintModel() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Patient > Lab Results - 1", "Lab Test Reported", "Blood pressure"));
        model.add(new PrintDto("Patient > Lab Results - 1", "Lab Test Unit", "#/HPF"));
        model.add(new PrintDto("Patient > Lab Results - 1", "Result", ">=4"));
        model.add(new PrintDto("Patient > Lab Results - 2", "Lab Test Reported", "TSH"));
        model.add(new PrintDto("Patient > Lab Results - 2", "Lab Test Unit", "#/HPF"));
        model.add(new PrintDto("Patient > Lab Results - 2", "Result", "<=4"));
        model.add(new PrintDto("Patient > Lab Results - 3", "Lab Test Reported", "anti-thyroid peroxidase"));
        model.add(new PrintDto("Patient > Lab Results - 3", "Lab Test Unit", "#/HPF"));
        model.add(new PrintDto("Patient > Lab Results - 3", "Result", "<4"));
        model.add(new PrintDto("Patient > Lab Results - 4", "Lab Test Reported", "calcium"));
        model.add(new PrintDto("Patient > Lab Results - 4", "Lab Test Unit", "#/HPF"));
        model.add(new PrintDto("Patient > Lab Results - 4", "Result", "<=4"));
        model.add(new PrintDto("Patient > Lab Results - 5", "Lab Test Reported", "Tri-iodothyronine free"));
        model.add(new PrintDto("Patient > Lab Results - 5", "Lab Test Unit", "#/HPF"));
        model.add(new PrintDto("Patient > Lab Results - 5", "Result", "<=4"));
        model.add(new PrintDto("Patient > Lab Results - 6", "Lab Test Reported", "TSH"));
        model.add(new PrintDto("Patient > Lab Results - 6", "Lab Test Unit", "#/HPF"));
        model.add(new PrintDto("Patient > Lab Results - 6", "Result", ">4"));
   return model;
    }
}
