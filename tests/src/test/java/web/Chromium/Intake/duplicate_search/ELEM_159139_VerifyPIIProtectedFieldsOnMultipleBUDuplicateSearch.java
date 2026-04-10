package web.Chromium.Intake.duplicate_search;

import data.constans.UIStrings;
import data.dto.DuplicateSearchReferencesDto;
import data.dto.DuplicateSearchResultsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ReportersComponentModel;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.utilitybar.SwitchBusinessUnitFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_159139_VerifyPIIProtectedFieldsOnMultipleBUDuplicateSearch extends NoLoginWebTest {

    private final String patientDateOfBirth = "15-Jan-2024";
    private final String organisationValue = "Customertimes";
    private final PatientComponentModel patientComponentModelSet = PatientComponentModel.builder()
            .firstName("Alek")
            .lastName("Sna")
            .dateOfBirth(patientDateOfBirth)
            .initials("Mr")
            .build();
    private final ReportersComponentModel reportersComponentModelSet = ReportersComponentModel.builder()
            .firstName("Jason")
            .lastName("Manny")
            .organizationInstitution(organisationValue)
            .build();
    private IntakeComponentModel intakeModel;
    private CaseComponentModel caseModel;
    private DuplicateSearchResultsDto piiNotRestrictedResult;
    private DuplicateSearchResultsDto piiRestrictedResult;
    private DuplicateSearchReferencesDto referencesCase01;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159139() {
        //Owned by US Supervisor
        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-159139-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-159139-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-159139-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-159139-CASE01").getCSR_NUMBER().get(0)))
                .build();

        referencesCase01 = DuplicateSearchReferencesDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .build();

        piiNotRestrictedResult = DuplicateSearchResultsDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .primaryReporter("Jason Manny")
                .organizationInstitution(organisationValue)
                .patientInitials("Mr")
                .build();

        piiRestrictedResult = DuplicateSearchResultsDto.builder()
                .caseNumber(caseModel.getCaseNumber())
                .primaryReporter(UIStrings.PROTECTED)
                .organizationInstitution(UIStrings.PROTECTED)
                .patientInitials(UIStrings.PROTECTED)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159139")})
    @Description("CI | Simple Search | PII & Non-PII | Verify PII fields values on Duplicate Search screen and Duplicate Search Results Grid for Multiple BUs, different PII Access.")
    @Test(groups = {"ELEM-159139", "Smoke", "V8", "Chromium"})
    public void ELEM_159139_VerifyPIIProtectedFieldsOnDuplicateSearch() {
        add(new LoginAndSwitchApp_Impl(AppUser.MULTI_BU_GEN_EU_GBL_USER, SfAppName.CASE_INTAKE)).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_ONCOLOGY)).trigger();
        add(new ChangeIntakeOwnerFeature(intakeModel.getIntakeId(), AppUser.MULTI_BU_GEN_EU_GBL_USER)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new ClickOnSimpleSearchCheckboxAndClearAllButton()).trigger();
        add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank()).trigger();
        add(new FillReporterInfoOnDuplicateSearchFeature(reportersComponentModelSet)).trigger();
        add(new FillPatientInfoOnDuplicateSearchFeature(patientComponentModelSet)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(piiNotRestrictedResult)).trigger();

        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new ChangeBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW.getName())).trigger();
        add(new SwitchBusinessUnitFeature(BusinessUnit.BU_SAFETY_REVIEW)).trigger();
        add(new ChangeIntakeOwnerFeature(intakeModel.getIntakeId(), AppUser.MULTI_BU_GEN_EU_GBL_USER)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new ClickOnSimpleSearchCheckboxAndClearAllButton()).trigger();
        add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank()).trigger();
        add(new VerifyPatientInfoProtectedOnDuplicateSearchFeature()).trigger();
        add(new VerifyReporterInfoProtectedOnDuplicateSearchFeature()).trigger();
        add(new FillReferencesInfoOnDuplicateSearchFeature(referencesCase01)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature(UIStrings.PII_DUPLICATE_SEARCH_WARNING)).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(piiRestrictedResult)).trigger();
    }
}