package web.Chromium.Intake.intake_search.ELEM_158604;

import com.github.javafaker.Faker;
import data.dto.IntakeSearchResultsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.IntakeComponentModel;
import data.models.caseintake.PatientComponentModel;
import data.models.caseintake.ReportersComponentModel;
import domain.web.featuresimpl.api.UpdateReporter;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_158604_VerifyPIIUserHasAccesToProtectedFieldsOnIntakeSearch extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private IntakeSearchResultsDto intakeSearchResultsDto;
    private ReportersComponentModel intakeReportersComponentModel;
    private final String patientDateOfBirth = "15-Jan-2014";
    private final String organisationValue = "Customertimes";
    private final String reporterFirstName = Faker.instance().name().firstName();
    private final String reporterLastName = Faker.instance().name().lastName();

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158604() {
        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-158604-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-158604-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        intakeSearchResultsDto = IntakeSearchResultsDto.builder()
                .intakeNumber(intakeModel.getIntakeNumber())
                .organizationInstitution(organisationValue)
                .build();
    }

    private final PatientComponentModel patientComponentModelSet = PatientComponentModel.builder()
            .firstName("Alexandr")
            .lastName("Smith")
            .dateOfBirth(patientDateOfBirth)
            .initials("Mr")
            .build();

    private final ReportersComponentModel reportersComponentModelSet = ReportersComponentModel.builder()
            .firstName(reporterFirstName)
            .lastName(reporterLastName)
            .organizationInstitution(organisationValue)
            .build();


    @TmsLinks({@TmsLink("ELEM-158604")})
    @Description("CI | Intake Search | PII | Verify PII fields values on Intake Search screen and Intake Search Results Grid")
    @Test(groups = {"ELEM-158604", "Smoke", "V8", "Chromium"})
    public void ELEM_158604_VerifyPIIUserHasAccesToProtectedFieldsOnIntakeSearch() {
        intakeReportersComponentModel = ReportersComponentModel.builder()
                .id(APIPageFactory.getCSRReporterQuery().getReporterIdByCaseNumber(String.valueOf(TestData.csvMap.get("ELEM-158604-INTAKE01").getCASE_NUMBER().get(0))))
                .firstName(reporterFirstName)
                .lastName(reporterLastName)
                .build();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new UpdateReporter(intakeReportersComponentModel)).trigger();
        add(new OpenIntakeSearchPageFeature()).trigger();
        add(new FillPatientInfoOnIntakeSearchFeature(patientComponentModelSet)).trigger();
        add(new FillReporterInfoOnIntakeSearchFeature(reportersComponentModelSet)).trigger();
        add(new PerformSearchOnIntakeSearchPageUntillRecordIsShownFeature(intakeModel.getIntakeNumber())).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeModel.getIntakeNumber())).trigger();
        add(new VerifyPatientFieldsValuesOnIntakeSearchFeature(patientComponentModelSet)).trigger();
        add(new VerifyReporterFieldsValuesOnIntakeSearchFeature(reportersComponentModelSet)).trigger();
        add(new VerifyResultsOnIntakeSearchGridFeature(intakeSearchResultsDto)).trigger();
    }
}