package web.promethium.BU_Change.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseAllFieldsFeature_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.chromium.EditCaseFillFieldsAndCancelFeature;
import domain.web.featuresimpl.chromium.EditCaseFillFieldsAndSaveFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;
public class ELEM_156235_VerifyBUNotChangedWhenCOIIsUpdated extends NoLoginWebTest {
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156235_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-156235")})
    @Test(groups = {"ELEM-156235", "English", "Formal", "Smoke", "V8"},
            alwaysRun = true, description = "Security | CP | Verify that system is not updating case BU when COI is updated")
    public void ELEM156235_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EditCaseFillFieldsAndCancelFeature(intakeModelWithCoiOnly())).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US).build())).trigger();
        add(new EditCaseFillFieldsAndSaveFeature(intakeModelWithCoiOnly(), true)).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.FR).build())).trigger();
    }

    private final IntakeComponentModel intakeModelWithCoiOnly() {
        return IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.FR.getLabelLocalized())
                .build();
    }
}
