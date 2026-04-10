package web.beryllium.CI.whodd.v_8_2;

import data.constans.UIStrings;
import data.dto.WHODDSearchFieldsDto;
import data.enums.AppUser;
import data.enums.caseintake.WhoBrowserResultColumns;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import db.models.VwRefWhodrugMpDetailsModel;
import db.objects.WhoDrugSnowflake;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_174220_CI_VerifyAddtionalFieldMarketingAuthorizedHolder extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private WHODDSearchFieldsDto whoddSearchFieldsDto;
    private List<String> filters;
    private List<String> columns;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_174220_CI() {
        VwRefWhodrugMpDetailsModel product = WhoDrugSnowflake.ABILIFY_4036736.getProduct();

        whoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
                .medicalProductId(product.getMedicinalProdId())
                .atcCodeDescription(product.getAtcDescription())
                .build();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.CA.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        filters = List.of(
                UiSheetLabelsFromSnowflake_M_Z.STRENGTH_UNIT__WHODRUG_BROWSER__RESULTS.getLocalizedLabel(),
                UIStrings.MARKETING_AUTHORIZATION_HOLDER
        );
        columns = List.of(
                WhoBrowserResultColumns.PRODUCT_NAME.getLabel(),
                WhoBrowserResultColumns.INGREDIENTS.getLabel(),
                WhoBrowserResultColumns.FORMULATION.getLabel(),
                WhoBrowserResultColumns.STRENGTH_UNIT.getLabel(),
                WhoBrowserResultColumns.PRODUCT_TYPE.getLabel(),
                WhoBrowserResultColumns.COUNTRY.getLabel(),
                WhoBrowserResultColumns.MAH.getLabel(),
                WhoBrowserResultColumns.ATC_DESCRIPTION.getLabel(),
                WhoBrowserResultColumns.MEDICINAL_PRODUCT_ID.getLabel()
        );
    }


    @TmsLinks({@TmsLink("ELEM-174220")})
    @Test(groups = {"ELEM-174220", "English", "V8.2", "Formal", "Regression"},
            description = "V8.2 | CI/CP | WHODD | Verify user is able to see additional field - 'Marketing Authorization Holder', next to 'Strength & Unit' field in WHODD browser screen")
    public void ELEM_174220_CI_VerifyAddtionalFieldMarketingAuthorizedHolder() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ClickNewProductAndOpenWHODDBrowser_Impl()).trigger();
        add(new VerifyAvailableFiltersInWHOBrowser_Impl(filters)).trigger();
        add(new FillWHOSearchFieldsAndClickSearch_Impl(whoddSearchFieldsDto)).trigger();
        add(new VerifyAvailableColumnsInWHOBrowser_Impl(columns)).trigger();
    }
}