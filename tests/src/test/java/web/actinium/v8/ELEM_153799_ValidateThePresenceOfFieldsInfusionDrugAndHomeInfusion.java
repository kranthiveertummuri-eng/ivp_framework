package web.actinium.v8;

import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductAllFieldsFeature;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.dosageinformation.VerifyHomeInfusionOnDosageInformationFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.Collections;

@Listeners(utils.TestListener.class)
public class ELEM_153799_ValidateThePresenceOfFieldsInfusionDrugAndHomeInfusion extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private ProductComponentModel productModelDrug;
    private ProductComponentModel productModelCosmetic;
    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153799_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        productModelDrug = ProductComponentModel.builder()
                .infusionDrug(false)
                .productNameAsReported(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)
                .build();
        productModelCosmetic = ProductComponentModel.builder()
                .infusionDrug(false)
                .productNameAsReported(ProductEncodingTerms.WONDER_MASCARA)
                .build();
    }
    @TmsLinks({@TmsLink("ELEM-153799")})
    @Test(description = "V8 | CI | Validate the presence of new custom fields Infusion Drug and Home Infusion",
            groups = {"ELEM-153799", "Actinium_Sanity", "Actinium_Formal", "Actinium_v8"})
    public void ELEM_153799_ValidateThePresenceOfFieldsInfusionDrugAndHomeInfusion() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)).trigger();
        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.WONDER_MASCARA)).trigger();
        add(new VerifyProductAllFieldsFeature(Collections.singletonList(productModelDrug))).trigger();
        add(new VerifyProductAllFieldsFeature(Collections.singletonList(productModelCosmetic))).trigger();
        add(new VerifyHomeInfusionOnDosageInformationFeature(ProductEncodingTerms.WONDER_DRUG_US_WITH_DASH)).trigger();
        add(new VerifyHomeInfusionOnDosageInformationFeature(ProductEncodingTerms.WONDER_MASCARA)).trigger();
    }
}
