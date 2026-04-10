package web.beryllium.CI.cpd.v_7_2;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.CaseCategorySnowflake;
import data.picklists.CaseTypeSnowflake;
import data.picklists.CountrySnowflake;
import data.picklists.PeriodicReportingCaseTypeSnowflake;
import data.sobjectfields.ProductFields;
import db.labels.UiSheetLabelsFromSnowflake_A_C;
import db.labels.UiSheetLabelsFromSnowflake_D_L;
import db.labels.UiSheetLabelsFromSnowflake_M_Z;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.whole_test.beryllium.cpd.ELEM143057_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.LocalizationUtils;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class ELEM_143057_CI_VerifyUserIsAbleToSeeAllTheFieldsColumnsInTheirCorrectOrderInSearchResultScreen extends NoLoginWebTest {

    private final boolean isWithdrawnLicenseToggleOnForElem143057 = true;
    private List<String> expectedColumnsHeadersForElem143057;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_143057_CI() {
        executeBeforeClass(this.getClass(),
                () -> {
                    CaseIntakePageFactory.getWrappedLoginPage()
                            .performLoginAndSwitchApp(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE);
                    add(new CreateIntakeFeature(AppUser.CASE_INTAKE_US_SUPERVISOR, IntakeComponentModel.builder()
                            .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                            .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL.getLabelLocalized())
                            .caseType(CaseTypeSnowflake.SOLICITED.getCode())
                            .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON.getCode())
                            .localReceiptDate(LocalDate.now().minusDays(2))
                            .manufacturerReceiptDate(LocalDate.now().minusDays(1))
                            .build())).trigger();
                });
        expectedColumnsHeadersForElem143057 = Arrays.asList(
                LocalizationUtils.translate(UIStrings.APPROVAL_NAME),
                LocalizationUtils.translate(UIStrings.INGREDIENTS),
                LocalizationUtils.translate(ProductFields.FORMULATION_ID.getLabel()),
                LocalizationUtils.translate(UIStrings.STRENGTH_AND_UNIT),
                LocalizationUtils.translate(UIStrings.WITHDRAWN_LICENSE),
                LocalizationUtils.translate(UIStrings.COUNTRY_REGION),
                LocalizationUtils.translate(UIStrings.LICENSE_TYPE),
                LocalizationUtils.translate(ProductFields.LICENSE_NUMBER.getLabel()),
                LocalizationUtils.translate(ProductFields.LICENSE_TYPE_ID.getLabel()),
                LocalizationUtils.translate(UIStrings.CLINICAL_NAME),
                LocalizationUtils.translate(ProductFields.PRODUCT_NAME_EN.getLabel()),
                LocalizationUtils.translate(ProductFields.GENERIC_NAME_EN.getLabel()),
                LocalizationUtils.translate(ProductFields.MANUFACTURER_ID.getLabel()),
                UiSheetLabelsFromSnowflake_M_Z.NON_COMPANY_PRODUCT__COMPANY_PRODUCT_DICTIONARY__RESULTS.getLocalizedLabel(),
                UiSheetLabelsFromSnowflake_A_C.COMPANY_PRODUCT_CODE__PRODUCT_CONFIG__PRODUCT_INFORMATION.getLocalizedLabel());

    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod_ELEM_143057_CI() {
        executeBeforeMethod(() -> {
            CaseIntakePageFactory.getWrappedGlobalHeader()
                    .closeAllTabs()
                    .navigateToIntakeById(TestContext.getIntakeId());
        });
    }

    @TmsLinks({@TmsLink("ELEM-143057")})
    @Test(groups = {"Beryllium", "ELEM-143057", "Formal", "Sanity", "English", "V7.2"},
            description = "CI/CP | CPD | Verify user is able to see all the fields columns in their correct order in search result screen")
    public void ELEM_143057_CI() {
        add(new ELEM143057_Impl(
                isWithdrawnLicenseToggleOnForElem143057,
                expectedColumnsHeadersForElem143057)).trigger();
    }

}

