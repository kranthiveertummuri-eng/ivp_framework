package web.caseintake.intakeitems.ELEM_128503;

import com.codeborne.selenide.Selenide;
import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.caseintake.UserType;
import data.models.CaseClassificationModel;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import data.picklists.CaseClassificationValues;
import data.picklists.DocumentExtractionStatusCIIB;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptAllGroupsFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxDocumentProcessingStatusEqualsFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseprocessing.*;
import helpers.SOQLHelpers;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import repository.user.ConsumerUserDataRepo;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.CIBaseWebTest;
import web.caseintake.helpers.InboxItemsHelper;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static utils.E2bFormUtil.getUniqueE2bR2Form;

    public class VerifyE2BInboxCaseClassificationPrintTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-129692")})
    @Description("US | CI&CP | Bulk Print | Case Classification field Validation")
    @Test(groups = {"Formal","Regression"})
    public void verifyE2BInboxCaseClassificationPrintTest() {
        File inputfile = getUniqueE2bR2Form();
        InboxComponentModel inbox = InboxItemsHelper.InboxItemCompute.createE2BInbox(inputfile);
        add(new WaitUntilInboxDocumentProcessingStatusEqualsFeature(inbox, DocumentExtractionStatusCIIB.COMPLETE, UserType.STANDARD_USER))
                .add(new AcceptAllGroupsFeature(inbox))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.US_GLOBAL_INTAKE_USER_1.getName()))
                .add(new VerifyCICaseClassificationFeature(inbox, dropDownValues1(), caseClassificationModel1()))
                .trigger();
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inbox);
        add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel1()))
                .add(new ClosePrintReportWindowFeature())
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();
        Selenide.sleep(10000);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId(), UserType.CI_CP_US_GLOBAL);
        UserModel userCP = new ConsumerUserDataRepo().getCPSupervisorUser();
        add(new ChangeOwnerFromCaseRecordFeature(caseModel, userCP.getUserFullName()))
                .add(new GenerateCaseBulkPrintWithSingleCaseFeature(caseModel, true, true))
                .add(new VerifyCaseBulkPrintBellNotificationMessage(caseModel.getCaseNumber(), true))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel1()))
                .add(new ClosePrintReportWindowFeature())
                .add(new VerifyCPCaseClassificationFeature(caseModel, dropDownValues1(), caseClassificationModel2()))
                .add(new VerifyCPCaseClassificationFeature(caseModel, dropDownValues2(), caseClassificationModel3()))
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel2()))
                .triggerCP(userCP);
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for(File pdfFile: pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-129692", pdfFile.getName());
        }
    }
    private CaseClassificationModel caseClassificationModel1(){
        return CaseClassificationModel.builder()
                .isSelectAll(true)
                .isDeselectAll(false)
                .isSelectValues(false)
                .isVerifyValues(false)
                .build();
    }
    private CaseClassificationModel caseClassificationModel2(){
        return CaseClassificationModel.builder()
                .isSelectAll(false)
                .isDeselectAll(false)
                .isSelectValues(false)
                .isVerifyValues(true)
                .build();
    }
    private CaseClassificationModel caseClassificationModel3(){
        return CaseClassificationModel.builder()
                .isSelectAll(false)
                .isDeselectAll(true)
                .isSelectValues(true)
                .isVerifyValues(true)
                .build();
    }
    private List<CaseClassificationValues> dropDownValues1(){
        return Arrays.asList(CaseClassificationValues.values());
    }
    private List<CaseClassificationValues> dropDownValues2() {
        return List.of(CaseClassificationValues.CLINICAL_TRIAL, CaseClassificationValues.INDIVIDUAL_PATIENT_USE);
    }
    private List<PrintDto> getVerifyPrintModel1() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Case Overview", "Case Classification", "Clinical Trial, Individual Patient Use, Other Studies, CIRM Case, SAW not applicable to device,"));
        model.add(new PrintDto("Case Overview", "Case Classification", "SAE not applicable to drug, Drug, Cosmetic and Device, Cosmetic and Drug, Cosmetic, Device,"));
        model.add(new PrintDto("Case Overview", "Case Classification", "Drug and Device, Supplement, Supplement and Drug, Home and Hygiene, FSCA, FSN, Triage,"));
        model.add(new PrintDto("Case Overview", "Case Classification", "Hygiene Clinical, Evidence Gen. and Clincal Res., Market Research, Home Use Test, Central"));
        model.add(new PrintDto("Case Overview", "Case Classification", "Location Test, Other External Consumer, Sensory Test, Internal Consumer or Sensory T, IFCN,"));
        model.add(new PrintDto("Case Overview", "Case Classification", "Cross Border eCommerce, Supplement and Cosmetic"));
        return model;
    }
    private List<PrintDto> getVerifyPrintModel2() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Case Overview", "Case Classification", "Clinical Trial, Individual Patient Use"));
        return model;
    }
}
