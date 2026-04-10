package web.beryllium.CI.study.v8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.StudyEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.picklists.ProductIdentifierSnowflake;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_168393_CI_E2B_R2_OST2_StudyMatchNotFoundProductNotFound extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM__168393")
            .build();
    private StudyGridDto studyGridDto;

    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_168393_CI_E2B_R2_OST2_StudyMatchNotFoundProductNotFound() {
        studyGridDto = StudyGridDto.builder()
                .protocolId(StudyEncodingTerms.WNDG0044)
                .coded(false).build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(ProductEncodingTerms.ABC_123)
                .productEncoding(ProductEncoding.PRODUCT_NOT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-168393")})
    @Test(groups = {"Beryllium", "ELEM-168393", "Formal", "English", "V8.1"},
            alwaysRun = true, description = "V8.1 | CI | Study Browser | E2B R2 |OST - 2|Study match not found |product not found in any browser -> Verify encoding of the products")
    public void ELEM_168393_CI_E2B_R2_OST2_StudyMatchNotFoundProductNotFound() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_EU_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
    }
}

