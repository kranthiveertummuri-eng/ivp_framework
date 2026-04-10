package web.beryllium.CI.study.v8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.picklists.ProductIdentifierSnowflake;
import data.picklists.ProductTypeSnowflake;
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_168395_R2_OST3_VerifyStudyMatchForWHOOProduct extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM__168395_latest")
            .build();
    private ProductsGridDto studyProductDto;
    private StudyGridDto studyGridDto;
    private RefStudyHierarchyModel refStudyHierarchyModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_168395_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.AMOX_ARM_WH0_ANT_015_WHO_PP_3733123.getStudy();
        studyGridDto = StudyGridDto.builder().protocolId(refStudyHierarchyModel.getProtocolNum()).coded(true).build();

        studyProductDto = ProductsGridDto.builder()
                .productNameAsReported(WhoDrugSnowflake.AMOX_712955.getProduct().getProductName())
                .productType(ProductTypeSnowflake.NON_COMPANY_SUSPECT.getLabelLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-168395")})
    @Test(groups = {"Beryllium", "ELEM-168395", "Formal", "English", "V8"},
            alwaysRun = true, description = "V8.1 | CI | Study Browser | E2B R2 |OST - 3|Study match found |" +
            "Non-Study product/s from WHO browser-> Verify encoding of the products")
    public void ELEM_168395_R2_OST3_VerifyStudyMatchForWHOOProduct() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_EU_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_EU_SUPERVISOR)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(studyProductDto)).trigger();
    }
}
