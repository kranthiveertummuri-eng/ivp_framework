package web.beryllium.CI.study.v8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.StudyEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.picklists.ProductIdentifierSnowflake;
import data.picklists.ProductTypeSnowflake;
import db.models.RefProductHierarchyModel;
import db.objects.RefProductSnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_168391_CI_E2B_R2_OST2_StudyMatchNotFoundNontudyCpdProduct extends NoLoginWebTest {

    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2_ELEM__168391-1")
            .build();
    private StudyGridDto studyGridDto;

    private ProductsGridDto product1GridDto;
    private ProductsGridDto product2GridDto;

    private RefProductHierarchyModel refProductHierarchyModel1;
    private RefProductHierarchyModel refProductHierarchyModel2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_168391_CI_E2B_R2_OST2_StudyMatchNotFoundNontudyCpdProduct() {
        studyGridDto = StudyGridDto.builder()
                .protocolId(StudyEncodingTerms.WNDG0044)
                .coded(false).build();

        refProductHierarchyModel1 = RefProductSnowflake.MARVELLOUS_MARMITE_PV_008LIC_0325.getProduct();
        refProductHierarchyModel2 = RefProductSnowflake.getProductByProductCodeWithLowestLicenseSeqId(List.of(
                RefProductSnowflake.A_DIPINE_WHO_PP_4033720LIC_002D1,
                RefProductSnowflake.A_DIPINE_WHO_PP_4033720LIC_002D6));

        product1GridDto = ProductsGridDto.builder()
                .productNameAsReported(refProductHierarchyModel1.getApprovalName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .productType(ProductTypeSnowflake.COMPANY_SUSPECT.getLabelLocalized())
                .build();
        product2GridDto = ProductsGridDto.builder()
                .productNameAsReported(refProductHierarchyModel2.getApprovalName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .productType(ProductTypeSnowflake.COMPANY_SUSPECT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-168391")})
    @Test(groups = {"Beryllium", "ELEM-168391", "Formal", "English", "V8.1"},
            alwaysRun = true, description = "V8.1 | CI | Study Browser | E2B R2 |OST - 2|Study match not found | Non-study product/s from CPD browser-> Verify encoding of the products")
    public void ELEM_168391_CI_E2B_R2_OST2_StudyMatchNotFoundNontudyCpdProduct() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(product1GridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(product2GridDto)).trigger();
    }
}

