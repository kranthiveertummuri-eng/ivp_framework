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
import domain.web.featuresimpl.caseintake.e2b.ProcessE2bInboxFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntakeAndAssignToSelfItemFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductEncodedWithDuplicateNameInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductEncoding_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.caseintake.study_arm.EncodeStudyArmManual_Impl;
import domain.web.featuresimpl.caseintake.study_arm.VerifyStudyArmInStudyArmGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_167606_R3_OST3_VerifyStudyMatchForOpenLabelProductEmptyFormulation extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R3)
            .xmlName("R3_ELEM-167606")
            .build();
    private ProductsGridDto studyProductDtoNotEncoded;
    private ProductsGridDto studyProductDtoEncoded;
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;
    private RefStudyHierarchyModel refStudyHierarchyModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167606_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.ABC_001_ARM_003_PV_002.getStudy();
        studyGridDto = StudyGridDto.builder().protocolId(refStudyHierarchyModel.getProtocolNum()).coded(true).build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(refStudyHierarchyModel.getStudyArmNameLocalized())
                .coded(true)
                .build();

        studyProductDtoNotEncoded = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModel.getClinicalNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_NOT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();

        studyProductDtoEncoded = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModel.getClinicalNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167606")})
    @Test(groups = {"Beryllium", "ELEM-167606", "Formal", "English", "V8"},
            alwaysRun = true, description = "V8.1 | CI | Study Browser | E2B R3 |OST - 3|Study match found |" +
            " Encoding Open label study product/s with matched clinical name & empty formulation from study browser " +
            "-> Verify that study product encoding is failed and only study with arm is encoded.")
    public void ELEM_167606_R3_OST3_VerifyStudyMatchForOpenLabelProductEmptyFormulation() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_EU_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxFeature(e2bDto.getInboxId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntakeAndAssignToSelfItemFeature(TestContext.getIntakeId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(studyProductDtoNotEncoded)).trigger();
        add(new EncodeStudyArmManual_Impl(studyGridDto.getProtocolId(), refStudyHierarchyModel.getStudyProductNameLocalized())).trigger();
        add(new VerifyProductEncodedWithDuplicateNameInProductsGrid_Impl(studyProductDtoEncoded.getProductNameAsReported())).trigger();
    }
}
