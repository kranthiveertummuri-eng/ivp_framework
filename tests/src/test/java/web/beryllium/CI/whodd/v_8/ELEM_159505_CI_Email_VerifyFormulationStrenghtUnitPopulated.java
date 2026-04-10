package web.beryllium.CI.whodd.v_8;

import data.dto.EmailDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.ProductEncoding;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.FormulationSnowflake;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessEmailInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.StringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.caseintake.helpers.CreateEmailInboxThroughAPI;
import web.salesforce.NoLoginWebTest;

public class ELEM_159505_CI_Email_VerifyFormulationStrenghtUnitPopulated extends NoLoginWebTest {
    private EmailDto emailDto;
    private VwRefWhodrugMpDetailsModel vwRefWhodrugMpDetailsModel;
    private ProductComponentModel productModel;
    private ProductsGridDto productsGridDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159505_CI() {
        emailDto = EmailDto.builder().attachmentFileName(StorageFileName.CIOMS_ELEM_159505.getName()).build();

        vwRefWhodrugMpDetailsModel = WhoDrugSnowflake.KWIT_19398.getProduct();
        productModel = ProductComponentModel.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productName(vwRefWhodrugMpDetailsModel.getProductName())
                .formulation(FormulationSnowflake.UNKNOWN_NOS.getLabelLocalized())
                .concentration(StringUtils.EMPTY)
                .concentrationUnit(StringUtils.EMPTY)
                .build();
        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(vwRefWhodrugMpDetailsModel.getProductName())
                .productEncoding(ProductEncoding.PRODUCT_ENCODED)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159505")})
    @Test(groups = {"Beryllium", "ELEM-159505", "Formal", "English", "V8"},
            description = "V8 | WHODD | CIOMS | Auto encoding is successful -> Verify Formulation & Strength / Strength " +
                    "Unit from WHO drug dictionary is populated on CSR Form based on the mapping between WHODD/IVP values")
    public void ELEM_159505_CI_Email_VerifyFormulationStrenghtUnitPopulated() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateEmailInboxThroughAPI(emailDto)).trigger();
        add(new ProcessEmailInboxCreateAndOpenIntake_Impl(emailDto.getInboxId(), emailDto.getAttachmentFileName())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
    }
}