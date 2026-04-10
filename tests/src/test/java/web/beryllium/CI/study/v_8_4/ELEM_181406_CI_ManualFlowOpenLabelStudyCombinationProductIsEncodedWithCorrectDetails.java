package web.beryllium.CI.study.v_8_4;

import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import db.models.RefProductHierarchyModel;
import db.models.RefStudyHierarchyModel;
import db.objects.RefProductSnowflake;
import db.objects.RefStudySnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.*;
import domain.web.featuresimpl.caseintake.study.EncodeInactiveStudyManualFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

@Log
public class ELEM_181406_CI_ManualFlowOpenLabelStudyCombinationProductIsEncodedWithCorrectDetails extends NoLoginWebTest {
    private RefStudyHierarchyModel refStudyHierarchyModel;
    private RefProductHierarchyModel constituent1;
    private ProductComponentModel productModel;
    private ProductComponentModel constituentPart1;
    private ProductsGridDto productsGridDto;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_181406_CI_E2B_R2() {

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        refStudyHierarchyModel = RefStudySnowflake.OXYGEN_MASK_ARM_WHO_PRO_002_PV_018_TEST.getStudy();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(refStudyHierarchyModel.getClinicalNameLocalized())
                .formulation(refStudyHierarchyModel.getFormulationLocalized())
                .clinicalName(refStudyHierarchyModel.getClinicalNameLocalized())
                .genericName(refStudyHierarchyModel.getGenericNameLocalized())
                .productName(refStudyHierarchyModel.getProductNameLocalized())
                .approvalName(refStudyHierarchyModel.getApprovalNameLocalized())
                .licenseProductType(refStudyHierarchyModel.getLicenseProductType())
                .licenseName(refStudyHierarchyModel.getLicenseName())
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productModel.getProductNameAsReported())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.STUDY_PRODUCT.getLabelLocalized())
                .build();

        constituent1 = RefProductSnowflake.WONDER_DRUG_PV_018_MASKLIC_0681_EU_DS6.getProduct();
        constituentPart1 = ProductComponentModel.builder()
                .productName(constituent1.getProductNameLocalized())
                .licenseCountryRegion(constituent1.getCountryRegionResultsLocalized())
                .approvalName(constituent1.getApprovalName())
                .licenseNumber(constituent1.getLicenseNumber())
                .licenseName(constituent1.getLicenseName())
                .build();

    }

    @TmsLinks({@TmsLink("ELEM-181406")})
    @Test(groups = {"Beryllium", "ELEM-181406", "Formal", "English", "V8.4"}, alwaysRun = true,
            description = "v8.4 | CI | Study Combination Product | Manual Flow | Open Label | Study combination product is encoded with correct details")
    public void ELEM_181406_CI_ManualFlowOpenLabelStudyCombinationProductIsEncodedWithCorrectDetails() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new EncodeInactiveStudyManualFeature(refStudyHierarchyModel.getProtocolNum(), refStudyHierarchyModel.getStudyArmNameLocalized(), refStudyHierarchyModel.getProductNameLocalized())).trigger();

        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
        add(new VerifyLinkedConstituents_Impl(productsGridDto, List.of(constituentPart1.getProductName()))).trigger();

    }
}

