package web.beryllium.CI.whodd.v_8_1;

import data.dto.E2bDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.ProductEncoding;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.ProductComponentModel;
import data.picklists.ProductIdentifierSnowflake;
import data.picklists.ProductTypeSnowflake;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.parent.NavigateToParentDetailsAndVerifyProductHistoryEncodingFeature;
import domain.web.featuresimpl.caseintake.patient.NavigateToPatientDetailsAndVerifyProductHistoryEncodingFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductInProductsGrid_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnParentProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnPatientProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnProductDetailsPage_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

public class ELEM_167489_CI_E2B_R2_PatientParentProductHistoryProductProvidedInE2bFileProductNameCountryUnspecifiedMultipleMatch extends NoLoginWebTest {
    private final E2bDto e2bDto = E2bDto.builder()
            .e2bType(E2bType.R2)
            .xmlName("R2-ELEM-167489")
            .build();

     private VwRefWhodrugMpDetailsModel productSnowflake;
     private VwRefWhodrugMpDetailsModel parentAndPatientProductSnowflake;
    private ProductComponentModel productModel;
    private ProductComponentModel parentAndPatientProductModel;
    private ProductsGridDto productsGridDto;
    private String patientInitials = "AB";
    private String parentInitials = "DLM DLM DL";


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167489_CI_E2B_R3() {
        productSnowflake = WhoDrugSnowflake.CIPROBAY_3520149.getProduct();

        productModel = ProductComponentModel.builder()
                .productNameAsReported(productSnowflake.getProductName())
                .productName(productSnowflake.getProductName())
                .genericName(productSnowflake.getGenericName())
                .licenseCountry(productSnowflake.getCountyName())
                .mpid(productSnowflake.getMedicinalProdId())
                .build();

        parentAndPatientProductSnowflake = WhoDrugSnowflake.ASPIRIN_DIREKT_84860.getProduct();
        parentAndPatientProductModel = ProductComponentModel.builder()
                .productNameAsReported(parentAndPatientProductSnowflake.getProductName())
                .productName(parentAndPatientProductSnowflake.getProductName())
                .genericName(parentAndPatientProductSnowflake.getGenericName())
                .licenseCountry(parentAndPatientProductSnowflake.getCountyName())
                .mpid(parentAndPatientProductSnowflake.getMedicinalProdId())
                .build();

        productsGridDto = ProductsGridDto.builder()
                .productNameAsReported(productSnowflake.getProductName())
                .productEncoding(ProductEncoding.PRODUCT_PARTIALLY_ENCODED)
                .productIdentifier(ProductIdentifierSnowflake.NON_STUDY_PRODUCT.getLabelLocalized())
                .productType(ProductTypeSnowflake.CONCOMITANT.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167489")})
    @Test(groups = {"Beryllium", "ELEM-167489", "Formal",  "English", "V8.1"},
            description = "V8.1 | WHO Drug Encoding | E2B R2 | Step 10>Patient / Parent Product History Product provided in E2B file +Product Name + Country(Unspecified) -> Multiple Match -> Verify Product is encoded with WHODrug")
    public void ELEM_167489_CI_E2B_R2_PatientParentProductHistoryProductProvidedInE2bFileProductNameCountryUnspecifiedMultipleMatch() {
        add(new LoginAndSendE2B_Impl(e2bDto, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(e2bDto.getInboxId())).trigger();
        add(new VerifyProductInProductsGrid_Impl(productsGridDto)).trigger();
        add(new VerifyProductOnProductDetailsPage_Impl(productModel)).trigger();
        add(new NavigateToPatientDetailsAndVerifyProductHistoryEncodingFeature(patientInitials, parentAndPatientProductModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnPatientProductHistoryDetailsPageFeature(parentAndPatientProductModel)).trigger();
        add(new NavigateToParentDetailsAndVerifyProductHistoryEncodingFeature(parentInitials, parentAndPatientProductModel.getProductNameAsReported(), true)).trigger();
        add(new VerifyProductOnParentProductHistoryDetailsPageFeature(parentAndPatientProductModel)).trigger();

    }

}