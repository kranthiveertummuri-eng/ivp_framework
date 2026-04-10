package web.beryllium.CI.study.v8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyArmGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.picklists.ProductIdentifierSnowflake;
import data.picklists.ProductTypeSnowflake;
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.caseintake.study_arm.VerifyStudyArmInStudyArmGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_167603_CI_E2B_R3_OST2_StudyMatchFoundOpenLabelProductWithMatchedGenericNameAndMissMatchedFormulation extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3_ELEM-167603_latest")
            .build();
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;

    private ProductsGridDto productsGridDto;
    private RefStudyHierarchyModel refStudyHierarchyModelOpenLabelProduct;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167603_CI_E2B_R3_OST2_StudyMatchFoundOpenLabelProductWithMatchedGenericNameAndMissMatchedFormulation() {
        refStudyHierarchyModelOpenLabelProduct = RefStudySnowflake.IVP_001_ARM_018_PV_014.getStudy();
        studyGridDto = StudyGridDto.builder()
                .protocolId(refStudyHierarchyModelOpenLabelProduct.getProtocolNum())
                .coded(true).build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(refStudyHierarchyModelOpenLabelProduct.getStudyArmNameLocalized())
                .coded(true)
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModelOpenLabelProduct.getGenericNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .productType(ProductTypeSnowflake.COMPANY_SUSPECT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167603")})
    @Test(groups = {"Beryllium", "ELEM-167603", "Formal", "English", "V8.1"},
            alwaysRun = true, description = "V8.1 | CI | Study Browser | E2B R3 |OST - 2|Study match found |Open label study product/s with matched Generic name & miss-matched formulation from study browser -> Verify encoding of the products with first formulation of the matched study Drug")
    public void ELEM_167603_CI_E2B_R3_OST2_StudyMatchFoundOpenLabelProductWithMatchedGenericNameAndMissMatchedFormulation() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
    }
}

