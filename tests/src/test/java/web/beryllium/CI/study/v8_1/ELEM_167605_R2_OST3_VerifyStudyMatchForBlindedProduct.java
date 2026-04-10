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
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.caseintake.study_arm.VerifyStudyArmInStudyArmGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_167605_R2_OST3_VerifyStudyMatchForBlindedProduct extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM--167605")
            .build();
    private ProductsGridDto studyProductDto;
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;
    private RefStudyHierarchyModel refStudyHierarchyModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167605_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.MMR_VACCINE_ARM_0008_PV_010.getStudy();
        studyGridDto = StudyGridDto.builder().protocolId(refStudyHierarchyModel.getProtocolNum()).coded(true).build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(refStudyHierarchyModel.getStudyArmNameLocalized())
                .coded(true)
                .build();

        studyProductDto = ProductsGridDto.builder()
                .productNameAsReported("BLINDED " + refStudyHierarchyModel.getProductNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_NOT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167605")})
    @Test(groups = {"Beryllium", "ELEM-167605", "Formal", "English", "V8"},
            alwaysRun = true, description = "V8.1 | CI | Study Browser | E2B R2 |OST - 3|Study match found |Blinded study " +
            "product/s from study -> Verify that only study and undefined study arm gets encoded & study product encoding fails.")
    public void ELEM_167605_R2_OST3_VerifyStudyMatchForBlindedProduct() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(studyProductDto)).trigger();
    }
}
