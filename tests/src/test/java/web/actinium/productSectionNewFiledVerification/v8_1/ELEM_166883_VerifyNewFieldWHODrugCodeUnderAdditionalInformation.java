package web.actinium.productSectionNewFiledVerification.v8_1;

import data.dto.WHODDSearchFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.*;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeWHODDProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyWHODrugCodeOnProductDetailsPage_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;


public class ELEM_166883_VerifyNewFieldWHODrugCodeUnderAdditionalInformation
        extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private WHODDSearchFieldsDto whoddSearchFieldsDto;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_166883_CP() {

        VwRefWhodrugMpDetailsModel product = WhoDrugSnowflake.ONE_DAY_2868576.getProduct();

        whoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
                .productName(product.getProductName())
                .country(CountrySnowflake.US.getLabelLocalized())
                .build();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-166883")})
    @Test(groups = {"ELEM-166883", "English", "V8.1", "Formal"},
            description = "V8.1 | CP | Verify new field - WHO Drug code under Additional Information")
    public void ELEM_166883_VerifyNewFieldWHODrugCodeUnderAdditionalInformation() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();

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
