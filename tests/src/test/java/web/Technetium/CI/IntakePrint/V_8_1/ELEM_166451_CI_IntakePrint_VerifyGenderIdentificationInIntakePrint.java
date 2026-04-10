package web.Technetium.CI.IntakePrint.V_8_1;

import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.GeneratePrintReportFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyPrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.CIBaseWebTest;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ELEM_166451_CI_IntakePrint_VerifyGenderIdentificationInIntakePrint extends NoLoginWebTest {

    private InboxComponentModel intakeItemModel;

    @TmsLinks({@TmsLink("ELEM-166451")})
    @Description("Intake Print | Gender Identification | PII_OFF")
    @Test(groups = {"ELEM-166451", "Formal", "V8", "Regression"})
    public void ELEM_166451_CI_IntakePrint_VerifyGenderIdentificationInIntakePrint() {
        intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_1, SfAppName.CASE_INTAKE)).trigger();
        add(new FillPatientComponentFeature(intakeItemModel, getPatientModel())).trigger();
        add(new GeneratePrintReportFeature(intakeItemModel, false)).trigger();
        add(new VerifyPrintReportNotificationFeature(intakeItemModel)).trigger();
        add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel())).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-166451", pdfFile.getName());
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
        model.add(new PrintDto("Patient > Patient Details", "First Name", "Test"));
        model.add(new PrintDto("Patient > Patient Details", "Last Name", "Automation"));
        model.add(new PrintDto("Patient > Patient Details", "Gender Identification", "Cisgender woman/girl (gender "));
        model.add(new PrintDto("Patient > Patient Details", "Gender Identification", "corresponds with birth sex)"));
        return model;
    }
}
