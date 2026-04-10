package web.beryllium.CI.cpd.v_7;

import data.dto.CPDSearchFieldsForDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.product.SearchForCPDProduct_Impl;
import domain.web.featuresimpl.caseintake.product.VerifyCPDProductSearchResultsGrid_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

import java.time.LocalDate;
import java.util.List;

public class ELEM_134414_CI_JapanUserCpdBrowserVerifySearchResultsAreAppearingIfUserSelectsMoreThanOneValueFromLicenseProductTypeField extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private CPDSearchFieldsForDto cpdSearchFieldsForDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_134414_CI() {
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
    }

    @TmsLinks({@TmsLink("ELEM-134414")})
    @Test(groups = {"Beryllium", "ELEM-134414", "Japan", "Formal", "V7"},
            description = "CI/CP | Japan User | CPD Browser -> Verify search results are appearing if user selects more than one value from \"License Product Type\" field")
    public void ELEM134414_CI() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new CreateIntakeFeature(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, intakeModel)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new SearchForCPDProduct_Impl(cpdSearchFieldsForDto)).trigger();
        add(new VerifyCPDProductSearchResultsGrid_Impl(cpdSearchFieldsForDto)).trigger();
    }

}
