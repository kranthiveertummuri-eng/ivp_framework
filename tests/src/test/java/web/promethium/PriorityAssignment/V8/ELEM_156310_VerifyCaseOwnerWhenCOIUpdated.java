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
import domain.web.featuresimpl.chromium.EditCaseFillFieldsAndCancelFeature;
import domain.web.featuresimpl.chromium.EditCaseFillFieldsAndSaveFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import web.salesforce.NoLoginWebTest;

public class ELEM_156310_VerifyCaseOwnerWhenCOIUpdated extends NoLoginWebTest {
    private CaseComponentModel caseModel, caseModel2, caseModel3;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156310_CP() {

        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.US)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

        caseModel2 = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.IN)
                .caseCategory(CaseCategorySnowflake.SPONTANEOUS)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();

        caseModel3 = CaseComponentModel.builder()
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .countryOfIncidence(CountrySnowflake.DE)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .caseType(CaseTypeSnowflake.UNSOLICITED)
                .businessUnit(BusinessUnit.BU_US_GBL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .build();
    }

    private final IntakeComponentModel intakeModelWithCoiOnly() {
        return IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.FR.getLabelLocalized())
                .build();
    }

    private final IntakeComponentModel intakeModelWithCoiOnly2() {
        return IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.DE.getLabelLocalized())
                .build();
    }

    private final IntakeComponentModel intakeModelWithCoiOnly3() {
        return IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US.getLabelLocalized())
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-156310")})
    @Test(groups = {"ELEM-156310", "SanityV8","Sanity", "English", "V8", "Promethium"},
            alwaysRun = true, description = "Security | CP | Verify case owner remain same when COI of a case is updated.")
    public void ELEM156310_CP() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_PROCESSING_SUPERVISOR, SfAppName.CASE_PROCESSING)).trigger();
        //DE Stage
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EditCaseFillFieldsAndSaveFeature(intakeModelWithCoiOnly())).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.FR)
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .businessUnit(BusinessUnit.BU_US_GBL).build())).trigger();

        //MR Stage
        add(new CreateCaseFeature(caseModel2)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new RouteCaseFromDataEntryToReview()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EditCaseFillFieldsAndSaveFeature(intakeModelWithCoiOnly2())).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.DE)
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .businessUnit(BusinessUnit.BU_US_GBL).build())).trigger();

        //FNL Stage
        add(new CreateCaseFeature(caseModel3)).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new RouteCaseFromDataEntryToFinal()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new NavigateToCase(TestContext.getCaseId())).trigger();
        add(new EditCaseFillFieldsAndSaveFeature(intakeModelWithCoiOnly3())).trigger();
        add(new VerifyCaseAllFieldsFeature_Impl(CaseComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.US)
                .caseOwner(AppUser.CASE_PROCESSING_SUPERVISOR)
                .businessUnit(BusinessUnit.BU_US_GBL).build())).trigger();
    }
}
