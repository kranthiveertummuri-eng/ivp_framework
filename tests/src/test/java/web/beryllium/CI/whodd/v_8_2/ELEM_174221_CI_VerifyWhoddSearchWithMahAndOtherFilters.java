package web.beryllium.CI.whodd.v_8_2;

import data.dto.WHODDSearchFieldsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.ClickNewProductAndOpenWHODDBrowser_Impl;
import domain.web.featuresimpl.caseintake.product.FillWHOSearchFieldsAndClickSearch_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyAllCellsInWHOSearchResults_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_174221_CI_VerifyWhoddSearchWithMahAndOtherFilters extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private WHODDSearchFieldsDto whoddSearchFieldsDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174221_CI() {
        VwRefWhodrugMpDetailsModel product = WhoDrugSnowflake.ABILIFY_4036736.getProduct();

        whoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
                .productName(product.getProductName())
                .country(CountrySnowflake.DE.getLabelLocalized())
                .mah(product.getMah())
                .build();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.CA.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-174221")})
    @Test(groups = {"ELEM-174221", "English", "V8.2", "Formal", "Regression"},
            description = "V8.2 | CI/CP | WHODD | Verify search result will provide exact match for the selected MAH value")
    public void ELEM_174221_CI_VerifyWhoddSearchWithMahAndOtherFilters() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ClickNewProductAndOpenWHODDBrowser_Impl()).trigger();
        add(new FillWHOSearchFieldsAndClickSearch_Impl(whoddSearchFieldsDto)).trigger();
        add(new VerifyAllCellsInWHOSearchResults_Impl(whoddSearchFieldsDto)).trigger();
    }
}