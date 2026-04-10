package web.promethium.PriorityAssignment.V8;

import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.*;
import domain.web.featuresimpl.api.CreateCaseFeature;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.RouteCaseFromDataEntryToReviewAndVerifyToast_Impl;
import domain.web.featuresimpl.caseprocessing.VerifyIfCaseIsPresentInAllCasesWorklistFeature;
import domain.web.featuresimpl.chromium.EditCaseFillFieldsAndSaveFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;


public class ELEM_138804_Verify_Auto_BU_Assignment_Toast extends NoLoginWebTest {
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_138804_CP() {
        caseModel = CaseComponentModel.builder()
                .caseOwner(AppUser.CI_CP_EU_GBL_USER)
                .countryOfIncidence(CountrySnowflake.DE)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .caseCategory(CaseCategorySnowflake.CLINICAL_TRIAL)
                .periodicReportingCaseType(PeriodicReportingCaseTypeSnowflake.CT_SPON)
                .businessUnit(BusinessUnit.BU_EU_GBL)
                .build();
    }

    private final IntakeComponentModel intakeModelWithCoiOnly() {
        return IntakeComponentModel.builder()
                .countryOfIncidence(CountrySnowflake.PK.getLabelLocalized())
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-138804")})
    @Test(groups = {"ELEM-138804", "SanityV8", "Sanity", "English", "V8", "Promethium"},
            description = "Security | CP | Auto BU Assignment | Verify 'Toast Message' after task completion & case is moving from Data entry to Medical review.")
    public void ELEM138804_CP() {

        add(new LoginAndSwitchApp_Impl(AppUser.CI_CP_EU_USER, SfAppName.CASE_PROCESSING)).trigger();
        add(new CreateCaseFeature(caseModel)).trigger();
        add(new NavigateToCase(caseModel.getCaseId())).trigger();
        add(new EditCaseFillFieldsAndSaveFeature(intakeModelWithCoiOnly())).trigger();
        add(new RouteCaseFromDataEntryToReviewAndVerifyToast_Impl(caseModel.getCaseNumber(), BusinessUnit.BU_US_GBL.getName())).trigger();
        add(new VerifyIfCaseIsPresentInAllCasesWorklistFeature(caseModel.getCaseNumber(), false)).trigger();
    }

}