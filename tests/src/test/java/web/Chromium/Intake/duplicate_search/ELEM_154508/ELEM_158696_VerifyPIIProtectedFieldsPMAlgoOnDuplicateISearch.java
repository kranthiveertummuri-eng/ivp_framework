package web.Chromium.Intake.duplicate_search.ELEM_154508;

import data.constans.UIStrings;
import data.dto.DuplicateSearchResultsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ReportersComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.Logout_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_158696_VerifyPIIProtectedFieldsPMAlgoOnDuplicateISearch extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private DuplicateSearchResultsDto piiRestrictedResult;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158696() {
        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-158696-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-158696-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158696-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158696-CASE01").getCSR_NUMBER().get(0)))
                .build();

        piiRestrictedResult = DuplicateSearchResultsDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .primaryReporter(UIStrings.PROTECTED)
                .organizationInstitution(UIStrings.PROTECTED)
                .patientInitials(UIStrings.PROTECTED)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158696")})
    @Description("ISearch | PM Algo | Non-PII | Verify PII fields values on Duplicate Search screen and Duplicate Search Results Grid")
    @Test(groups = {"ELEM-158696", "Sanity", "V8", "Chromium"})
    public void ELEM_158696_VerifyPIIProtectedFieldsOnDuplicateISearch() {
        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank()).trigger();
        add(new VerifyPatientInfoProtectedOnDuplicateSearchFeature()).trigger();
        add(new VerifyReporterInfoProtectedOnDuplicateSearchFeature()).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature(UIStrings.PII_DUPLICATE_SEARCH_WARNING)).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(piiRestrictedResult)).trigger();
    }
}