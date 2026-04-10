package web.beryllium.CI.whodd.v_8;

import data.constans.UIStrings;
import data.dto.WHODDSearchFieldsDto;
import data.enums.AppUser;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.VerifyNoticeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.ClickNewProductAndOpenWHODDBrowser_Impl;
import domain.web.featuresimpl.caseintake.product.FillWHOSearchFieldsAndClickSearch_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;

public class ELEM_156069_CI_WhoddBrowserAfterClickingOnWhoddIconVerifyANotificationThatNoResultsWereFoundIsDisplayedIfNoMatchesAreFound extends NoLoginWebTest {
    private IntakeComponentModel intakeModel;
    private final WHODDSearchFieldsDto whoddSearchFieldsDto = WHODDSearchFieldsDto.builder()
            .productName("Non-existent Product")
            .build();


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156069_CI() {
        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-156069")})
    @Test(groups = {"Beryllium", "ELEM-156069", "English", "V8", "Formal"},
            description = "V8 | CI | WHODD Browser after clicking on WHODD icon | Verify a notification that no results were found is displayed if no matches are found")
    public void ELEM156069_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ClickNewProductAndOpenWHODDBrowser_Impl()).trigger();
        add(new FillWHOSearchFieldsAndClickSearch_Impl(whoddSearchFieldsDto)).trigger();
        add(new VerifyNoticeFeature(UIStrings.NO_RESULTS_FOUND)).trigger();

    }

}