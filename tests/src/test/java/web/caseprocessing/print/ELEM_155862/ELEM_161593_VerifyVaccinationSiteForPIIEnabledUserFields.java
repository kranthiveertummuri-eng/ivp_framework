package web.caseprocessing.print.ELEM_155862;

import data.constans.UIStrings;
import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import domain.web.FeatureContext;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.dosageinformation.CreateDosageInformationFeature;
import domain.web.featuresimpl.caseprocessing.*;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.ManualEncodeAndSaveFirstProductFromSearchResultsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ELEM_161593_VerifyVaccinationSiteForPIIEnabledUserFields extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private ProductComponentModel productModelDrug;
    private DosageComponentModel dosageModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_161593_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        productModelDrug = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_VACCINE_WORLDWIDE)
                .build();

        dosageModel = DosageComponentModel.builder()
                .vaccinationSite(VaccinationSitePicklist.LEFT_ARM.getValue())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-161593")})
    @Test(groups = {"ELEM-161593", "SanityV8", "CasePrint", "English", "V8"},
            description = "CP | Case Print | PII Enabled User | Verify ACTUAL/PROTECTED value should appear for Vaccine field \"Vaccination Site\" based on \"Protect Confidentiality\" selection")
    public void ELEM_161593_VerifyVaccinationSiteForPIIEnabledUserFields() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(productModelDrug)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productModelDrug.getProductNameAsReported())).trigger();
        add(new CreateDosageInformationFeature(dosageModel)).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new GenerateCasePrintFeature(caseModel.getCaseNumber(), false, true)).trigger();
        add(new VerifyCasePrintReportNotificationFeature()).trigger();
        add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel())).trigger();
        add(new ClosePrintReportWindowFeature()).trigger();
        add(new GenerateCasePrintFeature(caseModel.getCaseNumber(), true, true)).trigger();
        add(new VerifyCasePrintReportNotificationFeature()).trigger();
        add(new VerifyDataOnPrintReportFeature(getVerifyPrintModelProtected())).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-161593", pdfFile.getName());
        }
    }

    private List<PrintDto> getVerifyPrintModel() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Vaccine > Dosage Information - 1", "Vaccination Site", dosageModel.getVaccinationSite()));
        return model;
    }

    private List<PrintDto> getVerifyPrintModelProtected() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Vaccine > Dosage Information - 1", "Vaccination Site", UIStrings.PROTECTED));
        return model;
    }
}
