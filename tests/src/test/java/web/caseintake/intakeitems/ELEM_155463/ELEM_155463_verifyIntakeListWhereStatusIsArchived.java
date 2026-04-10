package web.caseintake.intakeitems.ELEM_155463;

import data.constans.UIStrings;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.PatientComponentModel;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import data.sobjectfields.IntakeFields;
import utils.TestContext;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_155463_verifyIntakeListWhereStatusIsArchived extends NoLoginWebTest {

    private IntakeComponentModel intakeModelNewCaseCreated;
    private IntakeComponentModel intakeModelInProgress;
    private IntakeComponentModel intakeModelArchived;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_155463() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        intakeModelNewCaseCreated = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-155463-CASE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-155463-CASE01").getINTAKE_NUMBER().get(0)))
                .build();

        intakeModelInProgress = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-155463-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-155463-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        intakeModelArchived = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-155463-INTAKE02").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-155463-INTAKE02").getINTAKE_NUMBER().get(0)))
                .build();
    }

    private final PatientComponentModel patientComponentModel = PatientComponentModel.builder()
            .firstName("Jack")
            .lastName("SM")
            .patientSubjectId("PAT92")
            .build();

    @TmsLinks({@TmsLink("ELEM-155463")})
    @Description("Japan | Intake search | Full IVP / CI Only | Intake list where status is 'Archived'")
    @Test(groups = {"ELEM-155463", "Smoke", "Regression", "Formal", "V7.2", "IVP", "CI", "Japan"})
    public void ELEM_155463_verifyIntakeListWhereStatusIsArchived() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new OpenIntakeSearchPageFeature()).trigger();
        add(new WaitUntilIntakesAppearInSnowflakeFeature(List.of(intakeModelNewCaseCreated.getIntakeNumber(), intakeModelInProgress.getIntakeNumber(), intakeModelArchived.getIntakeNumber()))).trigger();
        add(new SelectIntakeStatusOnIntakeSearchFeature(IntakeFields.ARCHIVED.getLabel())).trigger();
        add(new PerformSearchOnIntakeSearchPageFeature()).trigger();
        add(new VerifyIntakesIncludedInSearchResultsIgnoringOrderFeature(List.of(intakeModelArchived.getIntakeNumber()))).trigger();
        add(new SelectIntakeStatusOnIntakeSearchFeature(UIStrings.NONE)).trigger();
        add(new FillPatientInfoOnIntakeSearchFeature(patientComponentModel)).trigger();
        add(new PerformSearchOnIntakeSearchPageFeature()).trigger();
        add(new VerifyIntakesIncludedInSearchResultsIgnoringOrderFeature(List.of(intakeModelNewCaseCreated.getIntakeNumber(), intakeModelInProgress.getIntakeNumber()))).trigger();
        add(new CheckIncludeArchiveRecordsOnIntakeSearchFeature()).trigger();
        add(new PerformSearchOnIntakeSearchPageFeature()).trigger();
        add(new VerifyIntakesIncludedInSearchResultsIgnoringOrderFeature(List.of(intakeModelNewCaseCreated.getIntakeNumber(), intakeModelInProgress.getIntakeNumber(), intakeModelArchived.getIntakeNumber()))).trigger();
    }
}