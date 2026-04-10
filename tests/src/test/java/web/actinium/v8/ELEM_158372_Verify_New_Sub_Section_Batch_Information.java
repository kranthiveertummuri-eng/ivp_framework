package web.actinium.v8;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnterAndVerifyEncoding_Impl;
import domain.web.featuresimpl.caseintake.product.dosageinformation.ClickOnDosageInformationInDosageInformationGridFeature;
import domain.web.featuresimpl.caseintake.product.dosageinformation.CreateDosageInformationFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.ELEM158372_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_158372_Verify_New_Sub_Section_Batch_Information extends NoLoginWebTest {
    private final String productNameAsReported = ProductEncodingTerms.COVISHIELD;
    private IntakeComponentModel intakeModel;
    private DosageComponentModel dosageModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158372_CI() {
        dosageModel = DosageComponentModel.builder()
                .startDate("")
                .build();
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158372")})
    @Test(description = "CI | Vaccine | Verify new sub section Batch Information",
            groups = {"ELEM-158372", "Actinium_Smoke", "Actinium_Formal", "Actinium_v8"})
    public void ELEM_158372_Verify_New_Sub_Section_Batch_Information() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnterAndVerifyEncoding_Impl(ProductTypeSnowflake.COMPANY_SUSPECT, productNameAsReported)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productNameAsReported)).trigger();
        add(new CreateDosageInformationFeature(dosageModel)).trigger();
        add(new ClickOnDosageInformationInDosageInformationGridFeature(dosageModel.getStartDate())).trigger();
        add(new ELEM158372_Impl()).trigger();
    }
}
