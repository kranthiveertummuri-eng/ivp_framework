package web.beryllium.CP.study.v_8_4;

import data.dto.ProductsGridDto;
import data.dto.StudyArmGridDto;
import data.dto.StudyGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import db.models.RefStudyHierarchyModel;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.study.EditStudySelectProductsAndSaveFeature;
import domain.web.featuresimpl.caseintake.study.EncodeStudyManual_Impl;
import domain.web.featuresimpl.caseintake.study.VerifyStudyInStudyGridFeature;
import domain.web.featuresimpl.caseintake.study_arm.VerifyStudyArmInStudyArmGrid_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_181759_181761_CP_VerifyUserShouldBeAbleToSeeStudyProductSAreEncodedAfterSavingAndEditingFromStudyProductGridViaStudyBrowser extends NoLoginWebTest {

    private RefStudyHierarchyModel studyHierarchyModel;
    private String studyProtocolId;
    private String originalStudyProductName;
    private String studyArmName;

    private ProductsGridDto originalProductGridDto;

    private StudyArmGridDto studyArmGridDto;
    private StudyGridDto studyGridDto;
    private final List<String> productsToAdd = List.of(
            ProductEncodingTerms.IVP_001,
            ProductEncodingTerms.IVP_002);
    private ProductsGridDto addedProductGridDto1;
    private ProductsGridDto addedProductGridDto2;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_181759_181761() {
        studyHierarchyModel = RefStudySnowflake.ABC_001_ARM_001_PV_002.getStudy();
        studyProtocolId = studyHierarchyModel.getProtocolNum();
        originalStudyProductName = studyHierarchyModel.getClinicalNameLocalized();
        studyArmName = studyHierarchyModel.getStudyArmNameLocalized();

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

        originalProductGridDto = ProductsGridDto.builder()
                .productNameAsReported(originalStudyProductName)
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();
        addedProductGridDto1 = ProductsGridDto.builder()
                .productNameAsReported(productsToAdd.get(0))
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        addedProductGridDto2 = ProductsGridDto.builder()
                .productNameAsReported(productsToAdd.get(0))
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(studyHierarchyModel.getStudyArmNameLocalized())
                .coded(true)
                .build();

        studyGridDto = StudyGridDto.builder()
                .protocolId(studyHierarchyModel.getProtocolNum())
                .coded(true)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-181759")})
    @Test(groups = {"Beryllium", "ELEM-181759", "English", "Formal", "V8.4"},
            alwaysRun = true, description = "V8.4 | CI/CP | Study | Verify user should be able to see study product(s) are encoded after saving from study product grid via study browser")
    public void ELEM_181759_CP_VerifyUserShouldBeAbleToSeeStudyProductSAreEncodedAfterSavingFromStudyProductGridViaStudyBrowser() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EncodeStudyManual_Impl(studyProtocolId, studyArmName, originalStudyProductName)).trigger();
        add(new VerifyStudyInStudyGridFeature(studyGridDto)).trigger();
        add(new VerifyProductInProductsGrid_Impl(originalProductGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
    }

    @TmsLinks({@TmsLink("ELEM-181761")})
    @Test(dependsOnMethods = {"ELEM_181759_CP_VerifyUserShouldBeAbleToSeeStudyProductSAreEncodedAfterSavingFromStudyProductGridViaStudyBrowser"},
            groups = {"Beryllium", "ELEM-181761", "English", "Formal", "V8.4"},
            alwaysRun = true, description = "V8.4 | CI/CP | Study | Verify user should be able to see correct study product(s) are encoded after deselecting the previous saved study product and selecting new study product from study product grid")
    public void ELEM_181761_CP_VerifyUserShouldBeAbleToSeeStudyProductSAreEncodedAfterEditingFromStudyProductGridViaStudyBrowser() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new EditStudySelectProductsAndSaveFeature(studyProtocolId, productsToAdd, List.of(originalStudyProductName))).trigger();
        add(new VerifyProductInProductsGrid_Impl(addedProductGridDto1)).trigger();
        add(new VerifyProductInProductsGrid_Impl(addedProductGridDto2)).trigger();
    }

}
