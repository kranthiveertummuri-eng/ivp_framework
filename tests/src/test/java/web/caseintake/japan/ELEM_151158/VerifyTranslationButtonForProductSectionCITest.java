package web.caseintake.japan.ELEM_151158;

import data.dto.JDrugSearchFieldsDto;
import data.dto.ProductsGridDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import db.objects.JDrugSnowflake;
import data.picklists.ActionTakenSnowflake;
import db.models.RefIdfDrugDictModel;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyProductSectionTranslationButtonFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.ProductComponentModel;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;
import utils.TestContext;
import web.caseintake.CIBaseWebTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class VerifyTranslationButtonForProductSectionCITest extends CIBaseWebTest {

    private RefIdfDrugDictModel refIdfDrugDictModel;
    private JDrugSearchFieldsDto jDrugSearchFieldsDto;
    private ProductsGridDto productsGridDto;
    private String productNameAsReported;

    @TmsLinks({@TmsLink("ELEM-140571")})
    @Test(description = "[U] |Full IVP-True | Case intake-Japan | Drug | Verify translation button ON\\OFF func and CRU operation on multilanguage fields",
            groups = {"ELEM-140571", "Smoke", "Japan"})
    public void verifyTranslationButtonCaseNarrativeCI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        refIdfDrugDictModel = JDrugSnowflake.idf_1124007.getProduct();
        productNameAsReported = refIdfDrugDictModel.getDrugNameBasic();

        IntakeComponentModel intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
        LocalDateTime now = LocalDate.now().atStartOfDay();
        ProductComponentModel productModel = ProductComponentModel.builder().productNameAsReported(productNameAsReported)
                .productNameAsReported(productNameAsReported)
                .firstDoseDateTime(now.minusDays(5))
                .lastDoseDateTime(now)
                .drugAuthorizationCountry(CountrySnowflake.JP.getLabelLocalized())
                .countryWhereDrugWasObtained(CountrySnowflake.JP.getLabelLocalized())
                .actionTaken(ActionTakenSnowflake.NOT_CHANGED.getLabelLocalized())
                .ndcOrUniqueID(RandomStringUtils.randomNumeric(6))
                .build();

        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).triggerWithoutLogin();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId()))
                .add(new VerifyProductSectionTranslationButtonFeature(productModel))
                .trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
    }
}
