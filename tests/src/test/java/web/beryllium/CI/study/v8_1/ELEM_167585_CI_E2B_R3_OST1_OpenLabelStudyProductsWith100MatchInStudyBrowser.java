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
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.caseintake.study_arm.VerifyStudyArmInStudyArmGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_167585_CI_E2B_R3_OST1_OpenLabelStudyProductsWith100MatchInStudyBrowser extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3_ELEM-167585")
            .build();
    private RefStudyHierarchyModel refStudyHierarchyModel;
    private ProductsGridDto productsGridDto;
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167585_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.OPEN_LABEL_ARM_021_PV_015.getStudy();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModel.getProductNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        studyGridDto = StudyGridDto.builder()
                .protocolId(refStudyHierarchyModel.getProtocolNum())
                .coded(true)
                .build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(refStudyHierarchyModel.getStudyArmNameLocalized())
                .coded(true)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167585")})
    @Test(groups = {"Beryllium", "ELEM-167585", "Formal", "English", "V8.1"},
            alwaysRun = true, description = "V8.1 | CI | Study Browser | E2B R3 |OST 1 | Study match found | Open label study products with 100% match in Study browser -> Verify encoding of the products")
    public void ELEM_167585_CI_E2B_R3_OST1_OpenLabelStudyProductsWith100MatchInStudyBrowser() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();

    }
}

