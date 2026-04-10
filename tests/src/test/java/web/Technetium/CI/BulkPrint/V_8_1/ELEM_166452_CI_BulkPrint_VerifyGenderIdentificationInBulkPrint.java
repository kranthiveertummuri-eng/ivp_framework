package web.Technetium.CI.BulkPrint.V_8_1;

import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBulkPrintBellNotificationTime;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPrintReportNotificationFeature;
import domain.web.featuresimpl.caseintake.intakeitems.verifyGenerateIntakeBulkPrintFeature;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ELEM_166452_CI_BulkPrint_VerifyGenderIdentificationInBulkPrint extends NoLoginWebTest {
    @TmsLinks({@TmsLink("ELEM-166452")})
    @Description("Bulk Intake Print | Gender Identification | PII_ON")
    @Test(groups = {"ELEM-166452", "Formal", "V8", "Regression"})
    public void ELEM_166452_CI_BulkPrint_VerifyGenderIdentificationInBulkPrint() {
        InboxComponentModel intakeItemOne = IntakeItemsHelper.IntakeItem.createIntakeItem();
        InboxComponentModel intakeItemTwo = IntakeItemsHelper.IntakeItem.createIntakeItem();
        String intakesItems = intakeItemOne.getIntakeItem() + "," + intakeItemTwo.getIntakeItem();
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new FillPatientComponentFeature(intakeItemOne, getPatientModel())).trigger();
        add(new verifyGenerateIntakeBulkPrintFeature(Arrays.asList(intakeItemOne, intakeItemTwo), true)).trigger();
        add(new VerifyBulkPrintBellNotificationTime(intakesItems, true, AppUser.US_GLOBAL_INTAKE_USER_1)).trigger();
        add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel())).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-166452", pdfFile.getName());
        }

    }

    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName("Test")
                .lastName("Automation")
                .genderIdentification("Cisgender woman/girl (gender corresponds with birth sex)")
                .build();
    }
    private List<PrintDto> getVerifyPrintModel() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Patient > Patient Details", "First Name", "PROTECTED"));
        model.add(new PrintDto("Patient > Patient Details", "Last Name", "PROTECTED"));
        model.add(new PrintDto("Patient > Patient Details", "Gender Identification", "PROTECTED"));
        return model;
    }
}
