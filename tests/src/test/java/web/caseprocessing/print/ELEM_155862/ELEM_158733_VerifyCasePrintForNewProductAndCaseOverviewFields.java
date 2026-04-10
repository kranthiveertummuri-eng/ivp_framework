package web.caseprocessing.print.ELEM_155862;

import data.dto.PrintDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.InitialFollowUpComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import domain.web.FeatureContext;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.dosageinformation.CreateDosageInformationFeature;
import domain.web.featuresimpl.caseprocessing.GenerateCasePrintFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.VerifyCasePrintReportNotificationFeature;
import domain.web.featuresimpl.caseprocessing.VerifyDataOnPrintReportFeature;
import domain.web.featuresimpl.chromium.ChangeCaseOwnerFeature;
import domain.web.featuresimpl.chromium.ManualEncodeAndSaveFirstProductFromSearchResultsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import synapsert.models.TestArtifactsCollection;
import utils.DateUtil;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ELEM_158733_VerifyCasePrintForNewProductAndCaseOverviewFields extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private InitialFollowUpComponentModel initialFollowUpModel;
    private ProductComponentModel productModelDrug;
    private ProductComponentModel productModelDevice;
    private DosageComponentModel dosageModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158733_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
        initialFollowUpModel = InitialFollowUpComponentModel.builder()
                .localReceiptDateDate(LocalDate.now().minusDays(2))
                .centralReceiptDateDate(LocalDate.now().minusDays(1))
                .manufacturerReceiptDateDate(LocalDate.now().minusDays(1))
                .initialPartnerReceiptDateDate(LocalDate.now().minusDays(2))
                .latestPartnerReceiptDateDate(LocalDate.now().minusDays(2))
                .initialFollowUp(InitialFollowUp.INITIAL)
                .changeSummaryEn("Case information was updated")
                .versionNumber(0).build();
        productModelDrug = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .formulationEDQM("PDF-10219000")
                .build();
        productModelDevice = ProductComponentModel.builder()
                .productNameAsReported(ProductEncodingTerms.ALCOHOL_PAD)
                .contactName("George Daws")
                .build();

        dosageModel = DosageComponentModel.builder()
                .routeOfAdministration("Auricular")
                .routeOfAdministrationEDQM("20001000")
                .parentRouteOfAdministration("Buccal")
                .parentRouteOfAdministrationEDQM("20002500")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158733")})
    @Test(groups = {"ELEM-158733", "SanityV8", "CasePrint", "English", "V8"},
            description = "CP | Print Feature | Print Preview Page Layout -> Some new fields in Product and Case Overview Section")
    public void ELEM_158733_VerifyCasePrintForNewProductAndCaseOverviewFields() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new ChangeCaseOwnerFeature(caseModel.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        APIPageFactory.getAPIInsert()
                .createInitialFollowUpObjectForCase(TestContext.getCaseId(), initialFollowUpModel);
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(productModelDrug)).trigger();
        add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(productModelDevice)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productModelDrug.getProductNameAsReported())).trigger();
        add(new CreateDosageInformationFeature(dosageModel)).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new GenerateCasePrintFeature(caseModel.getCaseNumber(), true, true)).trigger();
        add(new VerifyCasePrintReportNotificationFeature()).trigger();
        add(new VerifyDataOnPrintReportFeature(getVerifyPrintModel())).trigger();
        List<File> pdfFiles = FeatureContext.getObjectFromContext(FeatureContext.Entity.PDF_FILES);
        for (File pdfFile : pdfFiles) {
            DataInsert_ExtentReport.dataInsertion("Downloaded PDF File Name - ", pdfFile.getName());
            TestArtifactsCollection.addingArtifact("ELEM-158733", pdfFile.getName());
        }
    }

    private List<PrintDto> getVerifyPrintModel() {
        List<PrintDto> model = new ArrayList<>();
        model.add(new PrintDto("Case Overview > Initial / Follow Up - 1", "Initial Partner Receipt Date", DateUtil.convertLocalDateTimeToStringFullDateTime(initialFollowUpModel.getInitialPartnerReceiptDateDate().atStartOfDay(), false)));
        model.add(new PrintDto("Case Overview > Initial / Follow Up - 1", "Latest Partner Receipt Date", DateUtil.convertLocalDateTimeToStringFullDateTime(initialFollowUpModel.getLatestPartnerReceiptDateDate().atStartOfDay(), false)));
        model.add(new PrintDto("Device > Manufacturer Details - 2", "Contact Name", productModelDevice.getContactName()));
        model.add(new PrintDto("Drug+Vaccine+Cosmetic > Product Information - 1", "Formulation (EDQM)", productModelDrug.getFormulationEDQM()));
        model.add(new PrintDto("Vaccine > Dosage Information - 1", "Route Of Administration \n(EDQM)", dosageModel.getRouteOfAdministrationEDQM()));
        model.add(new PrintDto("Vaccine > Dosage Information - 1", "Parent Route Of \nAdministration (EDQM)", dosageModel.getParentRouteOfAdministrationEDQM()));
        return model;
    }
}
