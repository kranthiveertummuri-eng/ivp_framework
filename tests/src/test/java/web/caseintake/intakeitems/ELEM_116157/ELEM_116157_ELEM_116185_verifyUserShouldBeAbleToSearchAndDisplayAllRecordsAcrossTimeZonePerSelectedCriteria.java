package web.caseintake.intakeitems.ELEM_116157;

import data.dto.IntakeSearchResultsDto;
import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseintake.ProductEncodingTerms;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class ELEM_116157_ELEM_116185_verifyUserShouldBeAbleToSearchAndDisplayAllRecordsAcrossTimeZonePerSelectedCriteria extends NoLoginWebTest {

    private IntakeComponentModel intakeModel;
    private IntakeComponentModel intakeModel2;
    private IntakeSearchResultsDto intakeSearchResultsDto1;
    private IntakeSearchResultsDto intakeSearchResultsDto2;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_116157_ELEM_116185() {
        intakeModel = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-116157-ELEM-116185-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-116157-ELEM-116185-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();

        intakeModel2 = IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-116157-ELEM-116185-INTAKE02").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-116157-ELEM-116185-INTAKE02").getINTAKE_NUMBER().get(0)))
                .build();

        intakeSearchResultsDto2 = IntakeSearchResultsDto.builder()
                .intakeNumber(intakeModel2.getIntakeNumber())
                .manufacturerReceiptDate(manufacturerReceiptDate1)
                .build();

        intakeSearchResultsDto1 = IntakeSearchResultsDto.builder()
                .intakeNumber(intakeModel.getIntakeNumber())
                .manufacturerReceiptDate(manufacturerReceiptDate2)
                .build();
    }

    private String patientDateOfBirth1 = "10-MAR-1990";
    private String patientDateOfBirth2 = "1990-08-19";
    private String eventStartDate1 = "02-OCT-2022";
    private String eventStartDate2 = "2022-09-02";
    private String manufacturerReceiptDate1 = "09-JAN-2024";
    private String manufacturerReceiptDate2 = "2024-01-09";

    private final PatientComponentModel patientComponentModelSet1 = PatientComponentModel.builder()
            .firstName("Alex")
            .lastName("Smith")
            .dateOfBirth(patientDateOfBirth1)
            .build();

    private final PatientComponentModel patientComponentModelSet2 = PatientComponentModel.builder()
            .firstName("Alen")
            .lastName("Bruce")
            .dateOfBirth(patientDateOfBirth2)
            .build();

    private final ReportersComponentModel reportersComponentModelSet = ReportersComponentModel.builder()
            .firstName("James")
            .lastName("Smith")
            .build();

    private final StudyComponentModel studyModelSet = StudyComponentModel.builder()
            .protocolId("WNDG002")
            .build();

    private final EventComponentModel eventComponentModelSet1 = EventComponentModel.builder()
            .eventAsReported(EventEncodingTerms.FEVER)
            .startDate(eventStartDate1)
            .build();

    private final EventComponentModel eventComponentModelSet2 = EventComponentModel.builder()
            .eventAsReported(EventEncodingTerms.RASH)
            .startDate(eventStartDate2)
            .build();

    private final PatientComponentModel patientComponentModelVerify1 = PatientComponentModel.builder()
            .dateOfBirth(patientDateOfBirth1)
            .build();

    private final EventComponentModel eventComponentModelVerify1 = EventComponentModel.builder()
            .startDate(eventStartDate1)
            .build();

    private final PatientComponentModel patientComponentModelVerify2 = PatientComponentModel.builder()
            .dateOfBirth(patientDateOfBirth2)
            .build();

    private final EventComponentModel eventComponentModelVerify2 = EventComponentModel.builder()
            .startDate(eventStartDate2)
            .build();

    @TmsLinks({@TmsLink("ELEM-116157"), @TmsLink("ELEM-116185")})
    @Description("Full IVP | Intake Search | Verify logged in user (JP User & US user) should be able to Search and displays all the records across the time zone as per selected criteria" +
            "CI Only | Intake Search | Verify logged in user (JP User & US user) should be able to Search and displays all the records across the time zone as per selected criteria")
    @Test(groups = {"ELEM-116157", "ELEM-116185", "Smoke", "Sanity", "V7", "IVP", "CI", "Japan"})
    public void ELEM_116157_ELEM_116185_verifyUserShouldBeAbleToSearchAndDisplayAllRecordsAcrossTimeZonePerSelectedCriteria() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new OpenIntakeSearchPageFeature()).trigger();
//        add(new WaitUntilIntakesAppearInSnowflakeFeature(List.of(intakeModel2.getIntakeNumber()))).trigger();
        add(new FillPatientInfoOnIntakeSearchFeature(patientComponentModelSet1)).trigger();
        add(new FillReporterInfoOnIntakeSearchFeature(reportersComponentModelSet)).trigger();
        add(new FillStudyInfoOnIntakeSearchFeature(studyModelSet)).trigger();
        add(new FillEventInfoOnIntakeSearchFeature(eventComponentModelSet1)).trigger();
        add(new PerformSearchOnIntakeSearchPageFeature()).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeModel2.getIntakeNumber())).trigger();
        add(new VerifyPatientFieldsValuesOnIntakeSearchFeature(patientComponentModelVerify1)).trigger();
        add(new VerifyEventFieldsValuesOnIntakeSearchFeature(eventComponentModelVerify1)).trigger();
        add(new VerifyResultsOnIntakeSearchGridFeature(intakeSearchResultsDto2)).trigger();

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new OpenIntakeSearchPageFeature()).trigger();
//        add(new WaitUntilIntakesAppearInSnowflakeFeature(List.of(intakeModel.getIntakeNumber()))).trigger();
        add(new FillPatientInfoOnIntakeSearchFeature(patientComponentModelSet2)).trigger();
        add(new FillReporterInfoOnIntakeSearchFeature(reportersComponentModelSet)).trigger();
        add(new FillStudyInfoOnIntakeSearchFeature(studyModelSet)).trigger();
        add(new FillEventInfoOnIntakeSearchFeature(eventComponentModelSet2)).trigger();
        add(new PerformSearchOnIntakeSearchPageFeature()).trigger();
        add(new VerifyIntakeDisplayedOnIntakeSearchFeature(intakeModel.getIntakeNumber())).trigger();
        add(new VerifyPatientFieldsValuesOnIntakeSearchFeature(patientComponentModelVerify2)).trigger();
        add(new VerifyEventFieldsValuesOnIntakeSearchFeature(eventComponentModelVerify2)).trigger();
        add(new VerifyResultsOnIntakeSearchGridFeature(intakeSearchResultsDto1)).trigger();
    }
}