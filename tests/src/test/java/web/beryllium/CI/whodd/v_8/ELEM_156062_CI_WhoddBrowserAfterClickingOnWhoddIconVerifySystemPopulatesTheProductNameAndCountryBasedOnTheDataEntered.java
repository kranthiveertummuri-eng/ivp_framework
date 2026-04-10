package web.beryllium.CI.whodd.v_8;

import data.dto.WHODDSearchFieldsDto;
import data.enums.AppUser;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import db.objects.WhoDrugSnowflake;
import db.models.VwRefWhodrugMpDetailsModel;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.ClickNewProductAndOpenWHODDBrowser_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyWhoddSearchFields_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_156062_CI_WhoddBrowserAfterClickingOnWhoddIconVerifySystemPopulatesTheProductNameAndCountryBasedOnTheDataEntered extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private WHODDSearchFieldsDto whoddSearchFieldsDto;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156062_CI() {
        VwRefWhodrugMpDetailsModel product = WhoDrugSnowflake.ZUPLENZ.getProduct();

        whoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
                .productName(product.getProductName())
                .country(CountrySnowflake.US.getLabelLocalized())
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


    @TmsLinks({@TmsLink("ELEM-156062")})
    @Test(groups = {"Beryllium", "ELEM-156062", "English", "V8", "Formal"},
            description = "V8 | CI | WHODD Browser after clicking on WHODD icon | Verify system populates the Product Name and Country based on the data entered")
    public void ELEM156062_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ClickNewProductAndOpenWHODDBrowser_Impl(whoddSearchFieldsDto.getProductName())).trigger();
        add(new VerifyWhoddSearchFields_Impl(whoddSearchFieldsDto)).trigger();

    }

}