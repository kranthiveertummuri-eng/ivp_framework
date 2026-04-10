package web.beryllium.CI.dcb;

import data.dto.ProductDeviceCodeDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.dcb.ClickNewProductDeviceCodesAndOpenDcbBrowserFeature;
import domain.web.featuresimpl.caseintake.product.dcb.VerifyDcbOverlayHeaderFeature;
import domain.web.featuresimpl.caseintake.product.dcb.VerifyInputFieldLabelsOnDcbOverlayFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_149456_CI_VerifyTranslations extends NoLoginWebTest {
    private final String dcbHeader = "医療機器コーディングブラウザ";
    private final String verbatimTerm = "報告者が使用した用語";
    private IntakeComponentModel intakeModel;
    private ProductsGridDto productsGridDto;
    private ProductDeviceCodeDto productDeviceCodeDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_149456_CI_VerifyTranslations() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(ProductEncodingTerms.WONDER_DEVICE_WORLDWIDE)
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .build();

        productDeviceCodeDto = ProductDeviceCodeDto.builder()
                .deviceCodingField(DeviceCodingFieldSnowflake.DEVICE_INVESTIGATOR_DEVICE_COMPONENT)
                .investigatorType(InvestigatorTypeSnowflake.DEVICE_MANUFACTURER)
                .build();

    }


    @TmsLinks({@TmsLink("ELEM-149456")})
    @Test(groups = {"Beryllium", "ELEM-149456", "Japan", "Formal", "V9"},
            alwaysRun = true, description = "CI/CP | Japan | Device Coding Browser | Verify user should be able see the correct translations")
    public void ELEM_149456_CI_VerifyTranslations() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeProductViaEnter_Impl(productsGridDto.getProductNameAsReported())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productsGridDto.getProductNameAsReported())).trigger();
        add(new ClickNewProductDeviceCodesAndOpenDcbBrowserFeature(productDeviceCodeDto)).trigger();
        add(new VerifyInputFieldLabelsOnDcbOverlayFeature(List.of(verbatimTerm))).trigger();
        add(new VerifyDcbOverlayHeaderFeature(dcbHeader)).trigger();


    }
}
