package web.caseintake.intakeitems.print.ELEM_152936;

import data.constans.UIStrings;
import data.dto.PrintDto;
import data.models.caseintake.*;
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

import static data.enums.caseintake.ProductEncodingTerms.TEST;
public class VerifySubstanceInfoInPrintReportTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-160405")})
    @Description("CI | Verify newly added fields related to \"Patient , Parent Product History\" Substance should be populated in generated Intake Print report")
    @Test(groups = {"ELEM-160405", "SanityV8", "Formal"})
    public void verifySubstanceInfoInPrintReportTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillParentComponentFeature(intake, getParentModel()))
                .add(new OpenParentRelatedListFeature(intake))
                .add(new FillParentProductHistoryFeature(intake, getProductHistoryModel()))
                .add(new OpenParentProductHistoryRelatedListFeature(getProductHistoryModel()))
                .add(new FillSubstanceInfoFeature(getParentSubstanceModel()))
                .add(new CloseSection(intake))
                .add(new CloseSection(intake))
                .add(new FillPatientComponentFeature(intake,getPatientModel()))
                .add(new OpenPatientRelatedListFeature(intake))
                .add(new FillPatientProductHistoryFeature(intake, getProductHistoryModel()))
                .add(new OpenPatientProductHistoryRelatedListFeature(getProductHistoryModel()))
                .add(new FillSubstanceInfoFeature(getParentSubstanceModel()))
                .add(new CloseSection(intake))
                .add(new CloseSection(intake))
                .add(new GeneratePrintReportFeature(intake, false))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel()))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-160405", pdfFile.getName());
        }
    }
    private ParentComponentModel getParentModel() {
        return ParentComponentModel.builder()
                .dateOfBirth("01Jan1980")
                .build();
    }
    private PatientComponentModel getPatientModel() {
        return PatientComponentModel.builder()
                .firstName("DATE")
                .lastName("FORMAT")
                .dateOfBirth("01Jan2000")
                .build();
    }
    private ProductComponentModel getProductHistoryModel() {
        return ProductComponentModel.builder()
                .productNameAsReported(TEST)
                .indicationAsReported(TEST)
                .startDate("01Jan2020")
                .endDate("01Feb2020")
                .build();
    }

    private ParentComponentModel getParentSubstanceModel() {
        return ParentComponentModel.builder()
                .substanceName("substanceName Value")
                .strength("123")
                .strengthUnit(UIStrings.PERCENTAGE)
                .substanceTermID("substanceTermID Values")
                .substanceTermIDVersion("substanceT")
                .build();
    }

    private List<PrintDto> getVerifyPrintModel(){
        List<PrintDto> model=new ArrayList<>();
        model.add(new PrintDto("Patient > Substance Information - 1", "Substance Name", "substanceName Value"));
        model.add(new PrintDto("Patient > Substance Information - 1", "Strength", "123"));
        model.add(new PrintDto("Patient > Substance Information - 1", "Strength [Unit]", "%"));
        model.add(new PrintDto("Patient > Substance Information - 1", "Substance TermID Version", "substanceT"));
        model.add(new PrintDto("Patient > Substance Information - 1", "Substance TermID", "substanceTermID Values"));
        model.add(new PrintDto("Parent > Substance Information - 1", "Substance Name", "substanceName Value"));
        model.add(new PrintDto("Parent > Substance Information - 1", "Strength", "123"));
        model.add(new PrintDto("Parent > Substance Information - 1", "Strength [Unit]", "%"));
        model.add(new PrintDto("Parent > Substance Information - 1", "Substance TermID Version", "substanceT"));
        model.add(new PrintDto("Parent > Substance Information - 1", "Substance TermID", "substanceTermID Values"));
        return model;
    }
}