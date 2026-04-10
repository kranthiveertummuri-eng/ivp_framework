package web.beryllium.CI.study.v_7;

import data.dto.ProductsGridDto;
import data.dto.StudyArmGridDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.picklists.*;
import db.objects.RefStudySnowflake;
import db.models.RefStudyHierarchyModel;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.study.EncodeStudyManual_Impl;
import domain.web.featuresimpl.caseintake.study_arm.VerifyStudyArmInStudyArmGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class V7_Japan_ELEM113371_CI_StudyBrowser_SaveStudyAfterManualEncoding extends NoLoginWebTest {

    private RefStudyHierarchyModel studyHierarchyModel;
    private String studyProtocolId;
    private String blindedProductName;
    private String studyArmName;

    private IntakeComponentModel intakeModel;
    private ProductsGridDto productsGridDto;

    private StudyArmGridDto studyArmGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_V7_Japan_ELEM113371_CI_StudyBrowser_SaveStudyAfterManualEncoding() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        studyHierarchyModel = RefStudySnowflake.STUDY_DRUG_VS_PLACEBO_VS_COMPARATOR_ARM_002_PV_002.getStudy();
        studyProtocolId = studyHierarchyModel.getProtocolNum();
        blindedProductName = studyHierarchyModel.getBlindedProductNameLocalized();
        studyArmName = studyHierarchyModel.getStudyArmNameLocalized();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(blindedProductName)
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        studyArmGridDto = StudyArmGridDto.builder()
                .studyArmName(studyHierarchyModel.getStudyArmNameLocalized())
                .coded(true)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-113771")})
    @Test(groups = {"Beryllium", "ELEM-113771", "Japan", "Regression", "Sanity", "Smoke", "V7"},
            alwaysRun = true, description = "V7 | CI/CP | Japan User | Study Browser -> User is able to save a Study after manual encoding")
    public void ELEM113771_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeStudyManual_Impl(studyProtocolId, studyArmName, blindedProductName)).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyStudyArmInStudyArmGrid_Impl(studyArmGridDto)).trigger();
    }

}
