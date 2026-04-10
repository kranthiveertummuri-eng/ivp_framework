package web.beryllium.CI.study.v_8_3;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyArmGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.caseintake.StorageFileName;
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
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

@Log
public class ELEM_179840_CI_E2B_R2_StudyBrowserStudyMatchFoundOpenLabelStudyProductIsProvidedWithoutCaseSensitivityInXmlFile extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName(StorageFileName.R2_ELEM_179840.getName()).build();
    private ProductsGridDto studyProductDto;
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;
    private RefStudyHierarchyModel refStudyHierarchyModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_179840_CI_E2B_R2() {
        refStudyHierarchyModel = RefStudySnowflake.OPEN_LABEL_ARM_021_PV_015.getStudy();

        studyGridDto = StudyGridDto.builder()
                .protocolId(refStudyHierarchyModel.getProtocolNum())
                .coded(true).build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(refStudyHierarchyModel.getStudyArmNameLocalized())
                .coded(true)
                .build();

        studyProductDto = ProductsGridDto.builder()
                .productNameAsReported(ProductEncodingTerms.IVP_GEN_ERIC_2__MIXED_CASE)
                .genericName(RefStudySnowflake.OPEN_LABEL_ARM_021_PV_015.getStudy().getGenericNameLocalized())
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED).productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-179840")})
    @Test(groups = {"Beryllium", "ELEM-179840", "Formal", "English", "V8.3"}, alwaysRun = true,
            description = "CI | Study Browser | E2B R2 FDA | Study match found | Open Label Study product is provided without case sensitivity in XML file -> Verify encoding of the product")
    public void ELEM_179840_CI_E2B_R2_StudyBrowserStudyMatchFoundOpenLabelStudyProductIsProvidedWithoutCaseSensitivityInXmlFile() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(studyProductDto)).trigger();

    }
}

