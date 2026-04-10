package web.actinium.v8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.dosageinformation.ClickOnDosageInformationInDosageInformationGridFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.CreateDosageInformationFeature;
import domain.web.featuresimpl.caseprocessing.EncodeStudyProductFeature_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.NavigateToCaseFeature;
import domain.web.featuresimpl.caseprocessing.VerifyBlindedTextForBatchInformationFields;
import domain.web.featuresimpl.chromium.EncodeStudyAndSaveFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.*;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

@Listeners(utils.TestListener.class)
public class ELEM_158416_Verify_new_subSection_Batch_Information_For_Vaccine_Product extends NoLoginWebTest {
    private CaseComponentModel caseModel;
    private String studyProtocolId = "WNDG002V";
    private String studyArmName = "Wonder Vaccine Vs Placebo";
    private DosageComponentModel dosageModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158416_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
        dosageModel = DosageComponentModel.builder()
                .startDate("")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158416")})
    @Test(groups = {"Actinium_Sanity", "Actinium_Formal", "Actinium_v8"},
            alwaysRun = true, description = "CP | Verify new sub-sections Batch information added on Vaccine CSR form")
    public void ELEM_158416_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeStudyProductFeature_Impl(studyProtocolId, studyArmName)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(studyArmName)).trigger();
        add(new CreateDosageInformationFeature(dosageModel)).trigger();
        add(new ClickOnDosageInformationInDosageInformationGridFeature(dosageModel.getStartDate())).trigger();
        add(new ELEM158416_Impl()).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.US_SPONSOR_OVERSIGHT, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCaseFeature(TestContext.getCaseId())).trigger();
        add(new ClickOnProductInProductsGrid_Impl(studyArmName)).trigger();
        add(new ClickOnDosageInformationInDosageInformationGridFeature(dosageModel.getStartDate())).trigger();
        add(new VerifyBlindedTextForBatchInformationFields()).trigger();
    }
}
