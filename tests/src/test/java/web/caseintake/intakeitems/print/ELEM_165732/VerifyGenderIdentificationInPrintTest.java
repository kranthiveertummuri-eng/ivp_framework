package web.caseintake.intakeitems.print.ELEM_165732;

import data.dto.PrintDto;
import data.models.caseintake.InboxComponentModel;
import data.models.caseintake.PatientComponentModel;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.caseintake.CIBaseWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class VerifyGenderIdentificationInPrintTest extends CIBaseWebTest {

    private InboxComponentModel intakeItemModel;

    @TmsLinks({@TmsLink("ELEM-166450")})
    @Description("Intake Print | Gender Identification | PII_ON")
    @Test(groups = {"ELEM-166450", "Formal", "SanityV8"})
    public void verifyGenderIdentificationInPrintTest() {
        intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new FillPatientComponentFeature(intakeItemModel, getPatientModel()))
                .add(new GeneratePrintReportFeature(intakeItemModel, true))
                .add(new VerifyPrintReportNotificationFeature(intakeItemModel))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel()))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-166450", pdfFile.getName());
        }
    }
    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName("Test")
                .lastName("Automation")
                .genderIdentification("Cisgender man/boy (gender corresponds with birth sex)")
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
