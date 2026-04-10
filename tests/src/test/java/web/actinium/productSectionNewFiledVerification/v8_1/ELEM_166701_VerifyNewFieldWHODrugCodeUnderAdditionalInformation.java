package web.actinium.productSectionNewFiledVerification.v8_1;

import data.dto.WHODDSearchFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeWHODDProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyWHODrugCodeOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;


public class ELEM_166701_VerifyNewFieldWHODrugCodeUnderAdditionalInformation
        extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private WHODDSearchFieldsDto whoddSearchFieldsDto;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166701_CI() {
        VwRefWhodrugMpDetailsModel product = WhoDrugSnowflake.ONE_DAY_2868576.getProduct();

        whoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
                .productName(product.getProductName())
                .country(CountrySnowflake.US.getLabelLocalized())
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


    @TmsLinks({@TmsLink("ELEM-166701")})
    @Test(groups = {"ELEM-166701", "English", "V8.1", "Sanity", "Formal"},
            description = "V8.1 | CI | Verify new field - WHO Drug code under Additional Information")
    public void ELEM_166701_VerifyNewFieldWHODrugCodeUnderAdditionalInformation() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();

        add(new EncodeWHODDProductViaEnter_Impl(whoddSearchFieldsDto.getProductName())).trigger();
        add(new VerifyWHODrugCodeOnProductDetailsPage_Impl(whoddSearchFieldsDto.getProductName(), "007136.01.066")).trigger();

        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.WONDER_VACCINE_WORLDWIDE)).trigger();
        add(new VerifyWHODrugCodeOnProductDetailsPage_Impl(ProductEncodingTerms.WONDER_VACCINE_WORLDWIDE, "139502.07.008")).trigger();

        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.PLACEBO_DOMINGO_BE)).trigger();
        add(new VerifyWHODrugCodeOnProductDetailsPage_Impl(ProductEncodingTerms.PLACEBO_DOMINGO_BE, "900468.01.001")).trigger();

        add(new EncodeProductViaEnter_Impl(ProductEncodingTerms.WONDER_MASCARA)).trigger();
        add(new VerifyWHODrugCodeOnProductDetailsPage_Impl(ProductEncodingTerms.WONDER_MASCARA, "139502.07.008")).trigger();
    }
}
