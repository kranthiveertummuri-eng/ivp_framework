package web.caseprocessing.print.ELEM_155862;

import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.*;
import domain.web.FeatureContext;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.event.EncodeEventAndSaveFeature;
import domain.web.featuresimpl.caseintake.intakeitems.EditEventsComponentFeature;
import domain.web.featuresimpl.caseintake.intakeitems.FillPatientComponentFeature;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.dosageinformation.CreateDosageInformationFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.ManualEncodeAndSaveFirstProductFromSearchResultsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ELEM_158735_VerifyCasePrintForNewPatientEventProductCheckedFields extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private ProductComponentModel productModelDrug;
    private DosageComponentModel dosageModel;
    private PatientComponentModel patientModel;
    private EventComponentModel eventModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158735_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        productModelDrug = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .infusionDrug(true)
                .build();

        dosageModel = DosageComponentModel.builder()
                .doseSequence(DoseSequenceSnowflake.PRIMARY.getLabelLocalized())
                .cycleSeries("Cycle")
                .homeInfusion(YesNoUnknownNotApplicable.YES.getText())
                .build();
        patientModel = PatientComponentModel.builder()
                .firstName("Marry")
                .dropoutReason(PatientDropOutReasonSnowflake.ADVERSE_EVENT.getLabelLocalized())
                .build();

        eventModel = EventComponentModel.builder()
                .eventAsReported(EventEncodingTerms.HEPATIC_NECROSIS)
                .aesiEvent(false)
                .dme(false)
                .iarAndIrr(true)
                .aesiEventOverrideJustification(RandomStringUtils.randomAlphabetic(10))
                .dmeOverrideJustification(RandomStringUtils.randomAlphabetic(10))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158735")})
    @Test(groups = {"ELEM-158735", "SanityV8", "CasePrint", "English", "V8"},
            description = "CP | Print Feature | Validation of Patient, Event and Product new fields in the Print | Product = Drug and Protect Confidentiality checked")
    public void ELEM_158735_VerifyCasePrintForNewPatientEventProductCheckedFields() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new FillPatientComponentFeature(patientModel)).trigger();
        add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(productModelDrug)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productModelDrug.getProductNameAsReported())).trigger();
        add(new CreateDosageInformationFeature(dosageModel)).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new EncodeEventAndSaveFeature(eventModel.getEventAsReported())).trigger();
        add(new EditEventsComponentFeature(eventModel)).trigger();
        add(new GenerateCasePrintFeature(caseModel.getCaseNumber(), true, true)).trigger();
        add(new VerifyCasePrintReportNotificationFeature()).trigger();
        add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel())).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-158735", pdfFile.getName());
        }
    }

    private List<PrintDto> getVerifyPrintModel() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Patient > Patient Details", "Dropout Reason", patientModel.getDropoutReason()));
        model.add(new PrintDto("Event > Event Information - 1", "AESI Event Override \nJustification", eventModel.getAesiEventOverrideJustification()));
        model.add(new PrintDto("Event > Event Information - 1", "DME Override Justification", eventModel.getDmeOverrideJustification()));
        model.add(new PrintDto("Event > Event Information - 1", "AESI Event", eventModel.getAesiEvent().toString().toLowerCase()));
        model.add(new PrintDto("Event > Event Information - 1", "DME", eventModel.getDme().toString().toLowerCase()));
        model.add(new PrintDto("Event > Event Information - 1", "IAR/IRR", eventModel.getIarAndIrr().toString().toLowerCase()));
        model.add(new PrintDto("Vaccine > Dosage Information - 1", "Dose Sequence", dosageModel.getDoseSequence()));
        model.add(new PrintDto("Vaccine > Dosage Information - 1", "Cycle/Series", dosageModel.getCycleSeries()));
        model.add(new PrintDto("Vaccine > Dosage Information - 1", "Home Infusion", dosageModel.getHomeInfusion()));
        model.add(new PrintDto("Drug+Vaccine > Product Information - 1", "Infusion Drug", productModelDrug.getInfusionDrug().toString().toLowerCase()));
        return model;
    }
}
