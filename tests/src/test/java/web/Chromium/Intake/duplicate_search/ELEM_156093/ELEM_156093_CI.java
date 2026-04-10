package web.Chromium.Intake.duplicate_search.ELEM_156093;

import data.enums.AppUser;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import data.picklists.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_156093_CI extends NoLoginWebTest {

    private CaseComponentModel caseModel;
    private IntakeComponentModel intakeModel;
    private ProductComponentModel productComponentModel;
    private ReportersComponentModel reportersComponentModelSet;
    private PatientComponentModel patientComponentModelSet;
    private StudyComponentModel studyModelSet;
    private EventComponentModel eventComponentModel;
    private CaseComponentModel caseOverviewModel;
    public String localReceiptDate = "01-DEC-2022";
    public String protocolId = "WNDG002";
    public String productGenericName = "IVP Generic with % (percent)";
    public String patientSubjectId = "PAT123";
    public String patientAgeAtOnset = "18";


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_156093() {
        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-156093-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-156093-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-156093-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-156093-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        caseOverviewModel = CaseComponentModel.builder()
                .caseCategory(CaseCategorySnowflake.SPONSORED_TRIAL)
                .caseType(CaseTypeSnowflake.SOLICITED)
                .countryOfIncidence(CountrySnowflake.US)
                .localReceiptDate(localReceiptDate)
                .build();

        reportersComponentModelSet = ReportersComponentModel.builder()
                .country(CountrySnowflake.US)
                .organizationInstitution("")
                .institutionId("")
                .build();

        studyModelSet = StudyComponentModel.builder()
                .protocolId(protocolId)
                .build();

        patientComponentModelSet = PatientComponentModel.builder()
                .ageAtOnset(patientAgeAtOnset)
                .ageAtOnsetUnit(AgeUnit.YEARS.getText())
                .gender(Gender.FEMALE.getText())
                .patientSubjectId(patientSubjectId)
                .build();

        productComponentModel = ProductComponentModel.builder()
                .genericName(productGenericName)
                .build();

        eventComponentModel = EventComponentModel.builder()
                .medDraPT(EventEncodingTerms.RASH)
                .build();
    }


    @TmsLinks({@TmsLink("ELEM-156093")})
    @Description("[U] Dup search | Simple Search | Verify the user able to select/input value against the given fields, and initiate search.")
    @Test(groups = {"ELEM-156093", "Smoke", "V8", "English", "CI", "Duplicate Search"})
    public void ELEM_156093_CI() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeModel.getIntakeId())).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new ClickOnSimpleSearchCheckboxAndClearAllButton()).trigger();
        add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank()).trigger();
        add(new FillStudyInfoOnDuplicateSearchFeature(studyModelSet)).trigger();
        add(new FillReporterInfoOnDuplicateSearchFeature(reportersComponentModelSet)).trigger();
        add(new FillCaseOverviewInfoOnDuplicateSearchFeature(caseOverviewModel)).trigger();
        add(new FillPatientInfoOnDuplicateSearchFeature(patientComponentModelSet)).trigger();
        add(new FillProductInfoOnDuplicateSearchFeature(productComponentModel)).trigger();
        add(new FillEventInfoOnDuplicateSearchFeature(eventComponentModel)).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(caseModel.getCaseNumber())).trigger();

    }
}
