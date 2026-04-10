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

public class ELEM_158695_VerifyPIIProtectedFieldsOnDuplicateISearch extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private IntakeComponentModel intakeModel2;
    private CaseComponentModel caseModel;
    private CaseComponentModel caseModel2;
    private DuplicateSearchResultsDto piiNotRestrictedResult;
    private DuplicateSearchResultsDto piiRestrictedResult;

    private final String patientDateOfBirth = "15-Jan-2023";
    private final String organisationValue = "Customertimes";

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158695() {
        //Owned by US Supervisor
        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-158695-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-158695-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158695-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158695-CASE01").getCSR_NUMBER().get(0)))
                .build();

        //Owned by US User 2
        intakeModel2 = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-158695-INTAKE02").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-158695-INTAKE02").getINTAKE_NUMBER().get(0)))
                .build();
        caseModel2 = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-158695-CASE02").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-158695-CASE02").getCSR_NUMBER().get(0)))
                .build();

        piiNotRestrictedResult = DuplicateSearchResultsDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .primaryReporter("Marry Blake")
                .organizationInstitution(organisationValue)
                .patientInitials("Ms")
                .build();

        piiRestrictedResult = DuplicateSearchResultsDto.builder()
                .caseNumber(caseModel2.getCaseNumber())
                .primaryReporter(UIStrings.PROTECTED)
                .organizationInstitution(UIStrings.PROTECTED)
                .patientInitials(UIStrings.PROTECTED)
                .build();
    }

    private final PatientComponentModel patientComponentModelSet = PatientComponentModel.builder()
            .firstName("Alexandra")
            .lastName("Smithh")
            .dateOfBirth(patientDateOfBirth)
            .initials("Ms")
            .build();

    private final ReportersComponentModel reportersComponentModelSet = ReportersComponentModel.builder()
            .firstName("Marry")
            .lastName("Blake")
            .build();

    @TmsLinks({@TmsLink("ELEM-158695")})
    @Description("CI | Simple Search | PII & Non-PII | Verify PII fields values on Duplicate Search screen and Duplicate Search Results Grid")
    @Test(groups = {"ELEM-158695", "Smoke", "V8", "Chromium"})
    public void ELEM_158695_VerifyPIIProtectedFieldsOnDuplicateISearch() {
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank()).trigger();
        add(new VerifyReporterInfoFiledsOnDuplicateSearchFeature(reportersComponentModelSet)).trigger();
        add(new VerifyPatientInfoFiledsOnDuplicateSearchFeature(patientComponentModelSet)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(piiNotRestrictedResult)).trigger();
        add(new Logout_Impl()).trigger();

        add(new LoginAndSwitchApp_Impl(AppUser.US_GLOBAL_INTAKE_USER_2, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel2.getIntakeId())).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank()).trigger();
        add(new VerifyPatientInfoProtectedOnDuplicateSearchFeature()).trigger();
        add(new VerifyReporterInfoProtectedOnDuplicateSearchFeature()).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature(UIStrings.PII_DUPLICATE_SEARCH_WARNING)).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(caseModel2.getCaseNumber())).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(piiRestrictedResult)).trigger();
    }
}
