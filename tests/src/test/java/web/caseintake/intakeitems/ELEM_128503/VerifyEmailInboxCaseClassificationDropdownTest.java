package web.caseintake.intakeitems.ELEM_128503;

import com.codeborne.selenide.Selenide;
import data.dto.PrintDto;
import data.dto.SDDto;
import data.enums.AppUser;
import data.models.CaseClassificationModel;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.InboxComponentModel;
import data.models.salesforce.UserModel;
import data.picklists.CaseClassificationValues;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.inboxrecord.AcceptSourceGroupFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ChangeOwnerFromRecordFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ValidateDocumentInEphesoftFrameFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.WaitUntilInboxProcessedFeature;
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

import static data.enums.caseintake.SourceGroup.GROUP1;
import static data.enums.caseintake.StorageFileName.CIOMS;
import static data.picklists.CountrySnowflake.US;
import static utils.FileUtil.getSdModelByFileName;

public class VerifyEmailInboxCaseClassificationDropdownTest extends CIBaseWebTest {
    SDDto sdDto;

    @TmsLinks({@TmsLink("ELEM-129592")})
    @Description("US | CI&CP | Single Print | Case Classification field Validation")
    @Test(groups = {"ELEM-129592", "Formal", "SanityV7"})
    public void verifyEmailInboxCaseClassificationDropdownTest() {
        InboxComponentModel inbox = InboxItemsHelper.InboxItem.createRealGlobalEmailInboxItem();
        sdDto = getSdModelByFileName(CIOMS);
        add(new ChangeOwnerFromRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new ValidateDocumentInEphesoftFrameFeature(inbox, sdDto))
                .add(new WaitUntilInboxProcessedFeature(inbox, getExtractedCIOMSModel()))
                .add(new AcceptSourceGroupFeature(inbox, GROUP1))
                .add(new ChangeOwnerFromIntakeRecordFeature(inbox, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .add(new VerifyCICaseClassificationFeature(inbox, dropDownValues1(), caseClassificationModel1()))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        InboxComponentModel intake = SOQLHelpers.getIntakeFromInboxId(inbox);
        add(new GeneratePrintReportFeature(intake, true))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel1()))
                .add(new ClosePrintReportWindowFeature())
                .add(new FillCaseOverviewComponentFeature(inbox, getModel()))
                .add(new CreateNewCaseFromIntakeFeature(intake))
                .triggerWithoutLogin();
        Selenide.sleep(10000);
        InboxComponentModel caseModel = SOQLHelpers.getCaseModelByIntakeId(intake.getId());
        UserModel userCP = new ConsumerUserDataRepo().getCPSupervisorUser();
        add(new ChangeOwnerFromCaseRecordFeature(caseModel, userCP.getUserFullName()))
                .add(new VerifyCPCaseClassificationFeature(caseModel, dropDownValues1(), caseClassificationModel2()))
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel1()))
                .add(new ClosePrintReportWindowFeature())
                .triggerCP(userCP);
        add(new VerifyCPCaseClassificationFeature(caseModel, dropDownValues2(), caseClassificationModel3()))
                .add(new GenerateCasePrintFeature(caseModel, true, true))
                .add(new VerifyCasePrintReportNotificationFeature(caseModel))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel2()))
                .triggerWithoutLogin();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-129592", pdfFile.getName());
        }
    }

    private CaseComponentModel getModel() {
        return CaseComponentModel.builder()
                .countryOfIncidence(US)
                .build();
    }

    private SDDto getExtractedCIOMSModel() {
        return SDDto.builder()
                .documentStatus("Extracted")
                .storageFileType(sdDto.getStorageFileType())
                .build();
    }

    private CaseClassificationModel caseClassificationModel1() {
        return CaseClassificationModel.builder()
                .isSelectAll(true)
                .isDeselectAll(false)
                .isSelectValues(false)
                .isVerifyValues(false)
                .build();
    }

    private CaseClassificationModel caseClassificationModel2() {
        return CaseClassificationModel.builder()
                .isSelectAll(false)
                .isDeselectAll(false)
                .isSelectValues(false)
                .isVerifyValues(true)
                .build();
    }

    private CaseClassificationModel caseClassificationModel3() {
        return CaseClassificationModel.builder()
                .isSelectAll(false)
                .isDeselectAll(true)
                .isSelectValues(true)
                .isVerifyValues(true)
                .build();
    }

    private List<CaseClassificationValues> dropDownValues1() {
        return Arrays.asList(CaseClassificationValues.values());
    }

    private List<CaseClassificationValues> dropDownValues2() {
        return List.of(CaseClassificationValues.CLINICAL_TRIAL, CaseClassificationValues.INDIVIDUAL_PATIENT_USE);
    }

    private List<PrintDto> getVerifyPrintModel1() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Case Overview", "Case Classification", "Clinical Trial, Drug, Cosmetic and Device, Cosmetic and Drug, Cosmetic, Device, Drug and "));
        model.add(new PrintDto("Case Overview", "Case Classification", "Device, Supplement, Supplement and Drug, Triage, Hygiene Clinical, Evidence Gen. and Clincal "));
        model.add(new PrintDto("Case Overview", "Case Classification", "Res., Market Research, Home Use Test, Central Location Test, Other External Consumer, "));
        model.add(new PrintDto("Case Overview", "Case Classification", "Sensory Test, Internal Consumer or Sensory T, Home and Hygiene, FSCA, FSN, IFCN, Cross "));
        model.add(new PrintDto("Case Overview", "Case Classification", "Border eCommerce, Supplement and Cosmetic, Individual Patient Use, Other Studies, CIRM "));
        model.add(new PrintDto("Case Overview", "Case Classification", "Case, SAW not applicable to device, SAE not applicable to drug"));
        return model;
    }

    private List<PrintDto> getVerifyPrintModel2() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Case Overview", "Case Classification", "Clinical Trial, Individual Patient Use"));
        return model;
    }
}
