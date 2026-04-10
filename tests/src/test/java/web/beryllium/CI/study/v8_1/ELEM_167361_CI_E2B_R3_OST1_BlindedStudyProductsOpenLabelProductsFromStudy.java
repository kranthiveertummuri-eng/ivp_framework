package web.beryllium.CI.study.v8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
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
public class ELEM_167361_CI_E2B_R3_OST1_BlindedStudyProductsOpenLabelProductsFromStudy extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3_ELEM-167361")
            .build();
    private RefStudyHierarchyModel refStudyHierarchyModel;
    private ProductsGridDto product1GridDto;
    private ProductsGridDto product2GridDto;
    private StudyGridDto studyGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167361_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_003_PV_009.getStudy();

        product1GridDto = ProductsGridDto.builder()
                .productNameAsReported(ProductEncodingTerms.FRESH_AND_MINTY_TOOTHPASTE)
                .productEncoding(ProductEncoding.PRODUCT_NOT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();

        product2GridDto = ProductsGridDto.builder()
                .productNameAsReported(ProductEncodingTerms.PD_M_UAT_INV_DRUG_1)
                .productEncoding(ProductEncoding.PRODUCT_PARTIALLY_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();

        studyGridDto = StudyGridDto.builder()
                .protocolId(refStudyHierarchyModel.getProtocolNum())
                .coded(false)
                .build();


    }

    @TmsLinks({@TmsLink("ELEM-167361")})
    @Test(groups = {"Beryllium", "ELEM-167361", "Formal", "English", "V8.1"},
            alwaysRun = true, description = "V8.1 | CI | Study Browser | E2B R3 |OST - 1| Study match not found |blinded study product/s + Open label product/s from study-> Verify encoding of the products")
    public void ELEM_167361_CI_E2B_R3_OST1_BlindedStudyProductsOpenLabelProductsFromStudy() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmsCountInStudyArmGrid_Impl(0)).trigger();
        add(new VerifyProductInProductsGrid_Impl(product1GridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(product2GridDto)).trigger();

    }
}

