package web.beryllium.CI.whodd.v_6;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductComponentFieldsFeature;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnterAndVerifyEncoding_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

import static data.enums.caseintake.ProductEncodingTerms.ACALOR;
import static data.picklists.CodingStatus.CODED;
import static data.picklists.Encoding.ENCODED;
import static data.picklists.ProductIndicatorSnowflake.DRUG;
import static data.picklists.ProductTypeSnowflake.CONCOMITANT;

public class ELEM_19362_WhoDrugSystemCodingOneResultTest extends NoLoginWebTest {


    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156069_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-19362"), @TmsLink("ELEM-19347")})
    @Description("SF receive WhoDRUG auto-coding results if only 1 auto-coding result was found")
    @Test(groups = {"Beryllium", "ELEM-19362", "ELEM-19347", "SanityV7", "Sanity", "WhoDRUG"})
    public void whoDrugSystemCodingOneResultTest() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnterAndVerifyEncoding_Impl(ProductTypeSnowflake.CONCOMITANT, ACALOR)).trigger();
        add(new VerifyProductComponentFieldsFeature(InboxComponentModel.builder().id(TestContext.getIntakeId()).intakeItem(TestContext.getIntakeNumber()).build(), getExpectedProductModel())).trigger();

    }

    private ProductComponentModel getInitialProductModel() {
        return ProductComponentModel.builder()
                .productType(CONCOMITANT)
                .productNameAsReported(ACALOR)
                .build();
    }

    private ProductComponentModel getExpectedProductModel() {
        return ProductComponentModel.builder()
                .codingStatus(CODED)
                .encoding(ENCODED)
                .productIndicator(DRUG)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT)
                .productType(getInitialProductModel().getProductType())
                .productNameAsReported(getInitialProductModel().getProductNameAsReported())
                .productName(getInitialProductModel().getProductNameAsReported())
                .genericName("Aminophenazone oxicholinsulfonate")
                .build();
    }
}
