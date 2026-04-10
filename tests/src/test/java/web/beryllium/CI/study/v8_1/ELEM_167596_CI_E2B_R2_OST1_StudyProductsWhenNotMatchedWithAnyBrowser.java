package web.beryllium.CI.study.v8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.StudyEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.picklists.ProductIdentifierSnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.caseintake.study_arm.VerifyStudyArmsCountInStudyArmGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_167596_CI_E2B_R2_OST1_StudyProductsWhenNotMatchedWithAnyBrowser extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM-167596")
            .build();
    private ProductsGridDto productsGridDto;
    private StudyGridDto studyGridDto;
    private final String productName = "Covshield";

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167596_CI_E2B_R2() {

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productName)
                .productEncoding(ProductEncoding.PRODUCT_NOT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();

        studyGridDto = StudyGridDto.builder()
                .protocolId(StudyEncodingTerms.WHO_ACI_555)
                .coded(false)
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-167596")})
    @Test(groups = {"Beryllium", "ELEM-167596", "Formal", "English", "V8.1"},
            alwaysRun = true, description = "V8.1 | CI | Study Browser | E2B R2 |OST 1 | Study match not found |Study product/s when not matched with any browser-> Verify encoding of the products")
    public void ELEM_167596_CI_E2B_R2_OST1_StudyProductsWhenNotMatchedWithAnyBrowser() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmsCountInStudyArmGrid_Impl(0)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();

    }
}

