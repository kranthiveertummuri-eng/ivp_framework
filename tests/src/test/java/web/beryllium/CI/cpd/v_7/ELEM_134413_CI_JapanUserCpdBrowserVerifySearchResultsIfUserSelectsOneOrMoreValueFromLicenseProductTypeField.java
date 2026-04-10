package web.beryllium.CI.cpd.v_7;

import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.SearchForCPDProduct_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyColumnsInCPDProductSearchResultsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

import static db.labels.UiSheetLabelsFromSnowflake_A_C.*;
import static db.labels.UiSheetLabelsFromSnowflake_D_L.*;
import static db.labels.UiSheetLabelsFromSnowflake_M_Z.*;

public class ELEM_134413_CI_JapanUserCpdBrowserVerifySearchResultsIfUserSelectsOneOrMoreValueFromLicenseProductTypeField extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;
    private List<String> expectedColumns;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_134413_CI() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        cpdSearchFieldsForDto = CPDSearchFieldsForDto.builder()
                .name("Wonder")
                .licenseProductTypes(List.of(LicenseProductTypeSnowflake.DEVICE.getLabelLocalized(), LicenseProductTypeSnowflake.COMBINATION.getLabelLocalized()))
                .country("")
                .build();

        intakeModel = IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.JP.getLabelLocalized())
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                .localReceiptDate(LocalDate.now().minusDays(2))
                .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                .build();

        expectedColumns = List.of(
                APPROVAL_NAME__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                COUNTRY_REGION__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                LICENSE_TYPE__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                LICENSE_NUMBER__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                LICENSE_PRODUCT_TYPE__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                CLINICAL_NAME__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                PRODUCT_NAME__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                GENERIC_NAME__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                MANUFACTURER__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                INGREDIENTS__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                FORMULATION__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                STRENGTH_UNIT__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel()
        );
    }

    @TmsLinks({@TmsLink("ELEM-134413")})
    @Test(groups = {"Beryllium", "ELEM-134413", "Japan", "Formal", "Regression", "V7"},
            description = "CI/CP | Japan User | CPD Browser -> Verify Search results should be displayed in following column based on the search criteria if user selects one or more value from \"License Product Type\" field")
    public void ELEM134413_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new SearchForCPDProduct_Impl(cpdSearchFieldsForDto)).trigger();
        add(new VerifyColumnsInCPDProductSearchResultsGrid_Impl(expectedColumns)).trigger() ;

    }

}
