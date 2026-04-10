package web.actinium.v8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ParentComponentModel;
import data.models.caseintake.ProductComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseintake.product.VerifyProductOnParentProductHistoryDetailsPageFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.whole_test.actinium.FillAndVerifyNamePartFieldsOnParentProductHistoryFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

@Listeners(utils.TestListener.class)
public class ELEM_153705_ValidateThePresenceOfFieldsIForParentProductHistory extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private ProductComponentModel productModelDrug;
    private ProductComponentModel productModelDrugEdit;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_153705_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        VwRefWhodrugMpDetailsModel product = WhoDrugSnowflake.ONE_DAY_2868578.getProduct();

        productModelDrug = ProductComponentModel.builder()
                .mpid(product.getMedicinalProdId())
                .productNameAsReported(product.getProductName())
                .productNameAsReported(product.getProductName())
                .namePartInventedName(RandomStringUtils.randomAlphabetic(10))
                .namePartScientificName(RandomStringUtils.randomAlphabetic(10))
                .namePartTrademarkName(RandomStringUtils.randomAlphabetic(10))
                .namePartStrengthName(RandomStringUtils.randomAlphabetic(10))
                .namePartFormName(RandomStringUtils.randomAlphabetic(10))
                .namePartContainerName(RandomStringUtils.randomAlphabetic(10))
                .namePartDeviceName(RandomStringUtils.randomAlphabetic(10))
                .namePartIntendedUseName(RandomStringUtils.randomAlphabetic(10))
                .mpidVersionDateNumber(RandomStringUtils.randomAlphabetic(10))
                .build();
        String thousandCharactersValue = RandomStringUtils.randomAlphabetic(10);
        productModelDrugEdit = ProductComponentModel.builder()
                .productNameAsReported(productModelDrug.getProductNameAsReported())
                .namePartInventedName(thousandCharactersValue)
                .namePartScientificName(thousandCharactersValue)
                .namePartTrademarkName(thousandCharactersValue)
                .namePartStrengthName(thousandCharactersValue)
                .namePartFormName(thousandCharactersValue)
                .namePartContainerName(thousandCharactersValue)
                .namePartDeviceName(thousandCharactersValue)
                .namePartIntendedUseName(thousandCharactersValue)
                .productNameAsReported(product.getProductName())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-153705")})
    @Test(description = "V8 | CI |Verify new fields available in Parent Product History",
            groups = {"ELEM-153705", "Actinium_Sanity", "Actinium_Formal", "Actinium_v8"})
    public void ELEM_153705_ValidateThePresenceOfFieldsIForParentProductHistory() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new FillParentComponentFeature(ParentComponentModel.builder().build())).trigger();
        add(new OpenParentRelatedListFeature()).trigger();
        add(new FillAndVerifyNamePartFieldsOnParentProductHistoryFeature(productModelDrug)).trigger();
        add(new VerifyProductOnParentProductHistoryDetailsPageFeature(productModelDrug)).trigger();
        add(new VerifyParentProductHistoryPageTooltipsFeature(productModelDrug.getProductNameAsReported())).trigger();
        add(new EditParentProductHistoryFeature(productModelDrugEdit)).trigger();
    }
}
