package web.caseintake.intakeitems.ELEM_116180;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.models.caseintake.*;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

public class ELEM_116180_VerifySimpleSearchWithJPBUAsPerSelectedSearchCriteria extends CIBaseWebTest {

    private CaseComponentModel caseModel;
    private IntakeComponentModel intakeModel;
    private ReportersComponentModel reportersComponentModelSet;
    private PatientComponentModel patientComponentModelSet;
    private StudyComponentModel studyModelSet;
    private CaseComponentModel caseOverviewModel;

    public String initialReceiptDate = "2024-01-09";

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_116180() {
        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        caseModel = CaseComponentModel.builder()
                    .caseId(String.valueOf(TestData.csvMap.get("ELEM-116180-CASE01").getCSR_ID().get(0)))
                    .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-116180-CASE01").getCSR_NUMBER().get(0)))
                    .build();

        intakeModel = IntakeComponentModel.builder()
                    .intakeId(String.valueOf(TestData.csvMap.get("ELEM-116180-INTAKE01").getINTAKE_ID().get(0)))
                    .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-116180-INTAKE01").getINTAKE_NUMBER().get(0)))
                    .build();

        caseOverviewModel = CaseComponentModel.builder()
                .localReceiptDate(initialReceiptDate)
                .build();

        reportersComponentModelSet = ReportersComponentModel.builder()
                .firstName("James")
                .lastName("Smith")
                .build();

        studyModelSet = StudyComponentModel.builder()
                .protocolId("WNDG002")
                .build();

        patientComponentModelSet = PatientComponentModel.builder()
                .firstName("Joe")
                .lastName("Smith")
                .initials("Mr")
                .patientSubjectId("PAT123")
                .build();


    }


    @TmsLinks({@TmsLink("ELEM-116180")})
    @Description("CI Only| JAPAN |Duplicate search |Simple Search | Verify user perform simple search with (JP BU) should be able to displays all the records as per selected search criteria\n")
    @Test(groups = {"ELEM-116180", "Smoke", "V7", "Japan", "CI", "Formal"})
    public void ELEM_116180_VerifySimpleSearchWithJPBUAsPerSelectedSearchCriteria() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);

        add(new OpenIntakeByIdFeature(intakeModel.getIntakeId(), intakeModel)).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new LaunchDuplicateSearch()).triggerWithoutLogin();
        add(new ClickOnSimpleSearchCheckboxAndClearAllButton()).triggerWithoutLogin();
        add(new VerifyThatDuplicateSearchScreenAllFieldsAreBlank()).triggerWithoutLogin();
        add(new FillStudyInfoOnDuplicateSearchFeature(studyModelSet)).triggerWithoutLogin();
        add(new FillReporterInfoOnDuplicateSearchFeature(reportersComponentModelSet)).triggerWithoutLogin();
        add(new FillCaseOverviewInfoOnDuplicateSearchFeature(caseOverviewModel)).triggerWithoutLogin();
        add(new FillPatientInfoOnDuplicateSearchFeature(patientComponentModelSet)).triggerWithoutLogin();
        add(new PerformSearchOnDuplicateSearchPageFeature()).triggerWithoutLogin();
        add(new VerifyCaseDisplayedOnDuplicateSearchFeature(caseModel.getCaseNumber())).triggerWithoutLogin();

    }
}
