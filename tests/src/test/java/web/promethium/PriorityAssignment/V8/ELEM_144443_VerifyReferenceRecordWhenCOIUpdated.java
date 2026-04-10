package web.promethium.PriorityAssignment.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCaseAllFieldsFeature_Impl;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDataEntryToFinal;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDataEntryToReview;
import domain.web.featuresimpl.caseprocessing.verifyReferencesCount_Impl;
import domain.web.featuresimpl.chromium.EditCaseFillFieldsAndSaveFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_144443_VerifyReferenceRecordWhenCOIUpdated extends NoLoginWebTest {
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_144443_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.IE)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .caseType(CaseTypeSnowflake.UNSOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
    }

    private final IntakeComponentModel intakeModelWithCoiOnly() {
        return IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.DE.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-144443")})
    @Test(groups = {"ELEM-144443", "SanityV8","Sanity", "English", "V8", "Promethium"},
            alwaysRun = true, description = "Security | CP | Verify system is not creating reference record when user changes COI.")
    public void ELEM144443_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.IE).build())).trigger();
        add(new verifyReferencesCount_Impl(0)).trigger();

        add(new EditCaseFillFieldsAndSaveFeature(intakeModelWithCoiOnly())).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.DE).build())).trigger();
        add(new verifyReferencesCount_Impl(0)).trigger();
    }
}
