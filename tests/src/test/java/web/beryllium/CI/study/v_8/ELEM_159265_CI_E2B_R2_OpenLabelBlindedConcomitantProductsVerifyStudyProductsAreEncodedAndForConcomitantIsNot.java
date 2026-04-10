package web.beryllium.CI.study.v_8;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.dto.StudyArmGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.DosageComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.caseintake.study_arm.VerifyStudyArmInStudyArmGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.xml.sax.SAXException;
import web.salesforce.NoLoginWebTest;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.util.List;

@Log
public class ELEM_159265_CI_E2B_R2_OpenLabelBlindedConcomitantProductsVerifyStudyProductsAreEncodedAndForConcomitantIsNot extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder().e2bType(E2bType.R2).xmlName("R2_ELEM-159265").build();
    private final String concomitantProductNameAsReported = "Marmite US";
    private final String productIndication = "Cutaneous small vessel vasculitis";
    private final String startDate = "20-MAR-2021";
    private final String endDate = "19-FEB-2022";

    private ProductComponentModel openLabelProductModel;
    private ProductComponentModel blindedProductModel;
    private ProductsGridDto openLabelStudyProductDto;
    private ProductsGridDto blindedStudyProductDto;
    private ProductsGridDto concomitantProductDto;
    private StudyGridDto studyGridDto;
    private StudyArmGridDto studyArmGridDto;
    private RefStudyHierarchyModel refStudyHierarchyModelBlindedProduct;
    private RefStudyHierarchyModel refStudyHierarchyModelOpenLabelProduct;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159265_CI_E2B_R2() throws ParserConfigurationException, IOException, SAXException {
        refStudyHierarchyModelBlindedProduct = RefStudySnowflake.STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_003_PV_009.getStudy();
        refStudyHierarchyModelOpenLabelProduct = RefStudySnowflake.ABC_001_ARM_003_PV_002.getStudy();
        studyGridDto = StudyGridDto.builder().protocolId(refStudyHierarchyModelBlindedProduct.getProtocolNum()).coded(true).build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(refStudyHierarchyModelBlindedProduct.getStudyArmNameLocalized())
                .coded(true)
                .build();

        blindedStudyProductDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModelBlindedProduct.getBlindedProductNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED).productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();
        openLabelStudyProductDto = ProductsGridDto.builder()
                .productNameAsReported(refStudyHierarchyModelOpenLabelProduct.getClinicalNameLocalized())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED).productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();
        concomitantProductDto = ProductsGridDto.builder()
                .productNameAsReported(concomitantProductNameAsReported)
                .productEncoding(ProductEncoding.PRODUCT_NOT_ENCODED).productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();


        blindedProductModel = ProductComponentModel.builder()
                .productNameAsReported(refStudyHierarchyModelBlindedProduct.getBlindedProductNameLocalized())
                .indications(List.of(productIndication))
                .dosageModel(DosageComponentModel.builder().startDate(startDate).endDate(endDate).build()).build();

        openLabelProductModel = ProductComponentModel.builder()
                .productNameAsReported(refStudyHierarchyModelOpenLabelProduct.getClinicalNameLocalized())
                .indications(List.of(productIndication))
                .dosageModel(DosageComponentModel.builder().startDate(startDate).endDate(endDate).build()).build();

    }

    @TmsLinks({@TmsLink("ELEM-159265")})
    @Test(groups = {"Beryllium", "ELEM-159265", "Sanity", "Formal", "English", "V8"}, alwaysRun = true, description = "V8 | CI | Study Browser | E2B R2 | Study + open label + blinded study product/s + concomitant product/s -> Verify both blinded study product and open label product are encoded and encoding is failed for concomitant product")
    public void ELEM_159265_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(e2bDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(openLabelStudyProductDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(blindedStudyProductDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(concomitantProductDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(openLabelProductModel)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(blindedProductModel)).trigger();
    }
}

