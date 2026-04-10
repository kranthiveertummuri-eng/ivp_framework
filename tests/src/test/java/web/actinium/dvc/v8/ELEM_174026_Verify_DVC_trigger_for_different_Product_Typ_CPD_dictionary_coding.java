package web.actinium.dvc.v8;

import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EditProductFillFieldsAndSaveFeature;
import domain.web.featuresimpl.caseintake.product.EncodeProductAndSelectProductType_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnterAndVerifyEncoding_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDataEntryToReview;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromReviewToFinalization;
import domain.web.featuresimpl.chromium.ClickOnCreateCaseFromWithProceedAnywayForCIModeFeature;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithProceedAnywayFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM153933_Impl;
import domain.web.featuresimpl.whole_test.actinium.VerifyInvalidProductTypeDVCForProductType_Impl;
import domain.web.featuresimpl.whole_test.actinium.Verify_DVC_trigger_for_different_Product_Typ_CPD_dictionary_coding_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_174026_Verify_DVC_trigger_for_different_Product_Typ_CPD_dictionary_coding extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private ProductComponentModel productComponentModel;
    private String product_1 = ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH;
    private String product_2 = ProductEncodingTerms.COVISHIELD;
    private String product_3 = ProductEncodingTerms.ALCOHOL_PAD;
    private String product_4 = ProductEncodingTerms.CREAM;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_CP() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        productComponentModel = ProductComponentModel.builder()
                .productNameAsReported(product_1)
                .productType(ProductTypeSnowflake.NON_COMPANY_SUSPECT)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174026")})
    @Test(groups = {"Actinium", "Formal", "V8"},
            description = "CP | Verify DVCs trigger for different Product type and CPD dictionary coding")
    public void ELEM_174026_Verify_DVC_trigger_for_different_Product_Typ_CPD_dictionary_coding() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();

        add(new EncodeProductAndSelectProductType_Impl(ProductTypeSnowflake.CONCOMITANT, product_1)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_1, true, 1)).trigger();
        add(new EncodeProductAndSelectProductType_Impl(ProductTypeSnowflake.TREATMENT, product_2)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_2, true, 2)).trigger();
        add(new EncodeProductAndSelectProductType_Impl(ProductTypeSnowflake.COMPANY_SUSPECT, product_3)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_3, false, 2)).trigger();
        add(new EncodeProductAndSelectProductType_Impl(ProductTypeSnowflake.NON_COMPANY_SUSPECT, product_4)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_4, false, 2)).trigger();
        add(new CreateCaseFromIntakeWithProceedAnywayFeature()).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();

        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_1, true, 2)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_2, true, 2)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_3, false, 2)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_4, false, 2)).trigger();

        add(new RouteCaseFromDataEntryToReview()).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_1, true, 2)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_2, true, 2)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_3, false, 2)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_4, false, 2)).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();

        add(new RouteCaseFromReviewToFinalization()).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_1, true, 2)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_2, true, 2)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_3, false, 2)).trigger();
        add(new VerifyInvalidProductTypeDVCForProductType_Impl(product_4, false, 2)).trigger();


        add(new Verify_DVC_trigger_for_different_Product_Typ_CPD_dictionary_coding_Impl()).trigger();


    }
}
