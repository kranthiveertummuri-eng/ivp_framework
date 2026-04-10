package web.beryllium.CI.whodd.v_8;

import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.*;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.OpenParentRelatedListFeature;
import domain.web.featuresimpl.api.CreateParentRecordWithEmptyDetailsToIntakeWithAPI_Impl;
import domain.web.featuresimpl.caseintake.product.SelectAndEncodeProductByMpIdOnWhoOverlay_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnParentProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.caseintake.parent.ClickNewParentProductHistoryAndOpenWHODDBrowser_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import lombok.extern.java.Log;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Log
public class ELEM_160486_CI_VerifyMpidUnderParentProductHistory extends NoLoginWebTest {
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;
    private IntakeComponentModel intakeModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_160486_CI() {
        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.ONE_DAY_2868578.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .mpid(vwRefWhodrugMpDetailsModel.getMedicinalProdId()).build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .build();
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-160486")})
    @Test(groups = {"Beryllium", "ELEM-160486", "Formal", "English", "V8"},
            alwaysRun = true, description = "V8 | CI/CP | Product(s) | Manual Encoding | Verify user is able to see field " +
            "labeled 'MPID' under Parent Product History sections with value populated against it")
    public void ELEM_160486_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new CreateParentRecordWithEmptyDetailsToIntakeWithAPI_Impl()).trigger();
        add(new OpenParentRelatedListFeature()).trigger();
        add(new ClickNewParentProductHistoryAndOpenWHODDBrowser_Impl(productModel.getProductNameAsReported())).trigger();
        add(new SelectAndEncodeProductByMpIdOnWhoOverlay_Impl(vwRefWhodrugMpDetailsModel.getMedicinalProdId())).trigger();
        add(new VerifyProductOnParentProductHistoryDetailsPageFeature(productModel)).trigger();
    }
}

