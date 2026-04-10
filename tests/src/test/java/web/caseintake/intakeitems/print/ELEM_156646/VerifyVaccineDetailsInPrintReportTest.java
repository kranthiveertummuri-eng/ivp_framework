package web.caseintake.intakeitems.print.ELEM_156646;

import data.constans.UIStrings;
import data.dto.PrintDto;
import data.models.caseintake.*;
import data.picklists.MilitaryFlag;
import data.picklists.VaccineFacilityTypeSnowflake;
import data.picklists.YesNoUnknownNotApplicable;
import domain.web.FeatureContext;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseintake.product.EditProductFillFieldsAndSaveFeature;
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

import static data.enums.caseintake.EventEncodingTerms.FEVER;
import static data.enums.caseintake.ProductEncodingTerms.*;
import static data.picklists.ProductIndicatorSnowflake.VACCINE;

public class VerifyVaccineDetailsInPrintReportTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-159025")})
    @Description("CI | Verify Vaccine details related to Vaccination Details, Physician Details, Additional Product Categories, Vaccine Event Information should be populated in generated Intake Print report")
    @Test(groups = {"ELEM-159025", "SanityV8", "Formal"})
    public void verifyVaccineDetailsInPrintReportTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();

        add(new FillEventsComponentFeature(intake, getInitialEventModel()))
                .add(new FillReportersFeature(intake, getReporterModel()))
                .add(new FillProductUsingManualBrowserFeature(intake, getProductModel1(), true))
                .add(new FillProductUsingManualBrowserFeature(intake, getProductModel2(), true))
                .add(new OpenProductSectionFeature(intake, getProductModel1()))
                .add(new FillVaccineEventInfoFeature(getVaccineModel()))
                .add(new CloseSection(intake))
                .add(new EditProductFillFieldsAndSaveFeature(getPhysicianModel()))
                .add(new GeneratePrintReportFeature(intake, false))
                .add(new VerifyPrintReportNotificationFeature(intake))
                .add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel()))
                .trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-159025", pdfFile.getName());
        }
    }
    private EventComponentModel getInitialEventModel() {
        return EventComponentModel.builder()
                .eventAsReported(FEVER)
                .build();
    }
    private ProductComponentModel getProductModel1() {
        return ProductComponentModel.builder()
                .productIndicator(VACCINE)
                .productNameAsReported(VAXZEVRIA)
                .build();
    }
    private ProductComponentModel getProductModel2() {
        return ProductComponentModel.builder()
                .productNameAsReported(ASTHMA_INHALER)
                .build();
    }
    private ProductComponentModel getPhysicianModel() {
        return ProductComponentModel.builder()
                .productNameAsReported(VAXZEVRIA)
                .bestDoctor("Mr Test Case Validation")
                .vaccinationFacility("Mr Test Case Validation")
                .vaccinationFacilityType(VaccineFacilityTypeSnowflake.PHARMACY.getValue())
                .militaryFlag(MilitaryFlag.YES.getValue())
                .build();
    }
    private ProductComponentModel getVaccineModel() {
        return ProductComponentModel.builder()
                .eventMedraPT(UIStrings.PYREXIA)
                .recovered(YesNoUnknownNotApplicable.YES.getText())
                .visitToDoctorOffice(true)
                .visitToEmergencyRoom(true)
                .hospitalizationDuration("0 days")
                .build();
    }
    private ReportersComponentModel getReporterModel() {
        return ReportersComponentModel.builder()
                .primaryReporter(true)
                .contactCorrespondence("Yes")
                .firstName("Test")
                .lastName("Validation")
                .middleName("Case")
                .title("Mr")
                .qualification("Consumer")
                .qualificationDetail("Biomedical Engineer")
                .build();
    }
    private List<PrintDto> getVerifyPrintModel(){
        List<PrintDto> model=new ArrayList<>();
        model.add(new PrintDto("Vaccine > Vaccination Details - 1", "Vaccine Type", "Viral vector Vaccine"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Product Categories - 1", "Product Name", "Asthma Inhaler"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Product Categories - 2", "Product Name", "Asthma Inhaler"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Product Categories - 3", "Product Name", "Asthma Inhaler"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Product Categories - 1", "License Product Type", "Drug"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Product Categories - 2", "License Product Type", "Vaccine"));
        model.add(new PrintDto("Drug+Device+Vaccine+Cosmetic > Additional Product Categories - 3", "License Product Type", "Cosmetic"));
        model.add(new PrintDto("Vaccine > Vaccine Event Information - 1", "Event - MedDRA PT", "Pyrexia"));
        model.add(new PrintDto("Vaccine > Vaccine Event Information - 1", "Visit to Doctor's Office", "true"));
        model.add(new PrintDto("Vaccine > Vaccine Event Information - 1", "Visit to Emergency Room", "true"));
        model.add(new PrintDto("Vaccine > Vaccine Event Information - 1", "Recovered", "Yes"));
        model.add(new PrintDto("Vaccine > Vaccine Event Information - 1", "Hospitalization Days", "0 days"));
        model.add(new PrintDto("Vaccine > Physician Details - 1", "Best Doctor", "Mr Test Case Validation"));
        model.add(new PrintDto("Vaccine > Physician Details - 1", "Vaccination Facility", "Mr Test Case Validation"));
        model.add(new PrintDto("Vaccine > Physician Details - 1", "Vaccination Facility Type", "Pharmacy or drug store"));
        model.add(new PrintDto("Vaccine > Physician Details - 1", "Military Flag", "Yes"));
        return model;
    }
}