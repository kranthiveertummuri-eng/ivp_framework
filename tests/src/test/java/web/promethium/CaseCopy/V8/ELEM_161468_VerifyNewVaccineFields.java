package web.promethium.CaseCopy.V8;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.BatchInformationComponentModel;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenDosageInformationSectionFeature;
import domain.web.featuresimpl.caseintake.intakeitems.OpenProductSectionFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.CreateDosageInformationFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.VerifyDosageInformationOnDosageInformationDetailsPageFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation.CreateBatchInformationFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.batchinformation.VerifyBatchInformationOnBatchInformationDetailsPageFeature;
import domain.web.featuresimpl.caseprocessing.CreateCaseCopyImpl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.ManualEncodeAndSaveFirstProductFromSearchResultsFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_161468_VerifyNewVaccineFields extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private ProductComponentModel productModel;
    private DosageComponentModel dosageModel;
    private BatchInformationComponentModel batchInformationModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_161468_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();

        productModel = ProductComponentModel.builder()
                .drugIndicator(ProductIndicatorSnowflake.VACCINE.getLabelLocalized())
                .productNameAsReported(ProductEncodingTerms.WONDER_VACCINE_WORLDWIDE)
                .build();

        dosageModel = DosageComponentModel.builder()
                .startDate("31-MAY-2023")
                .durationOfAdministration("10.000")
                .durationOfAdministrationUnit("Day")
                .dosageText("Dosage")
                .dose("10.000")
                .doseUnit("mg")
                .frequency("BID")
                .routeOfAdministration("Auricular")
                .parentRouteOfAdministration("Auricular")
                .doseSequence("Primary")
                .homeInfusion("Yes")
                .doseNumber("2")
                .vaccinationSite("Left Arm")
                .cycleSeries("Series 1")
                .build();

        batchInformationModel = BatchInformationComponentModel.builder()
                .expirationDate("31-DEC-2025")
                .batchLotNumber("ABC001")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-161468")})
    @Description("V8 Case Copy | CP | Verify new sub-sections on Vaccine CSR form- Dosage Information and Batch Information for case copy.")
    @Test(groups = {"ELEM-161468", "SanityV8", "V8", "Promethium"})
    public void VerifyNewVaccineFieldsWithCaseCopyTest_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new ManualEncodeAndSaveFirstProductFromSearchResultsFeature(productModel)).trigger();
        add(new OpenProductSectionFeature(productModel)).trigger();
        add(new CreateDosageInformationFeature(dosageModel)).trigger();

        //Verify Dosage Information
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(dosageModel)).trigger();
        add(new OpenDosageInformationSectionFeature(dosageModel)).trigger();
        add(new CreateBatchInformationFeature(batchInformationModel)).trigger();

        //Verify Batch Information
        add(new VerifyBatchInformationOnBatchInformationDetailsPageFeature(batchInformationModel)).trigger();

        //Create copy of the case
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new CreateCaseCopyImpl(caseModel.getCaseNumber())).trigger();

        //Navigate to copied case
        add(new NavigateToCase(TestContext.getCaseId())).trigger();

        //Verify Dosage Information
        add(new OpenProductSectionFeature(productModel)).trigger();
        add(new VerifyDosageInformationOnDosageInformationDetailsPageFeature(dosageModel)).trigger();

        //Verify Batch Information
        add(new OpenDosageInformationSectionFeature(dosageModel)).trigger();
        add(new VerifyBatchInformationOnBatchInformationDetailsPageFeature(batchInformationModel)).trigger();
    }
}
