package web.beryllium.CP.dcb;

import data.dto.ProductDeviceCodeDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.product.ClickOnProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.dcb.ClickNewProductDeviceCodesAndOpenDcbBrowserFeature;
import domain.web.featuresimpl.caseintake.product.dcb.VerifyDcbOverlayHeaderFeature;
import domain.web.featuresimpl.caseintake.product.dcb.VerifyInputFieldLabelsOnDcbOverlayFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_149456_CP_VerifyTranslations extends NoLoginWebTest {
    private final String dcbHeader = "医療機器コーディングブラウザ";
    private final String verbatimTerm = "報告者が使用した用語";
    private CaseComponentModel caseModel;
    private ProductsGridDto productsGridDto;
    private ProductDeviceCodeDto productDeviceCodeDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_149456_CP_VerifyTranslations() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.JP)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.UNSOLICITED)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.JP_GBL_BU)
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
    public void ELEM_149456_CP_VerifyTranslations() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeProductViaEnter_Impl(productsGridDto.getProductNameAsReported())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new ClickOnProductInProductsGrid_Impl(productsGridDto.getProductNameAsReported())).trigger();
        add(new ClickNewProductDeviceCodesAndOpenDcbBrowserFeature(productDeviceCodeDto)).trigger();
        add(new VerifyInputFieldLabelsOnDcbOverlayFeature(List.of(verbatimTerm))).trigger();
        add(new VerifyDcbOverlayHeaderFeature(dcbHeader)).trigger();
    }
}
