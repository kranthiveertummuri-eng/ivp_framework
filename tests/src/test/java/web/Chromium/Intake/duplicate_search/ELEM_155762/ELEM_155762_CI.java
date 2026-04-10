package web.Chromium.Intake.duplicate_search.ELEM_155762;

import com.github.javafaker.Faker;
import data.dto.DuplicateSearchReferencesDto;
import data.dto.DuplicateSearchResultsDto;
import data.enums.AppUser;
import data.enums.salesforce.SfAppName;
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

public class ELEM_155762_CI extends NoLoginWebTest {

    private String intakeId;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;
    private DuplicateSearchResultsDto duplicateSearchResultsDto02;
    private final String organizationInstitution = "ORG155762";
    private final String reporterFirstName = Faker.instance().name().firstName();
    private final String reporterLastName = Faker.instance().name().lastName();
    private ReportersComponentModel intakeReportersComponentModel;
    private ReportersComponentModel case01ReportersComponentModel;
    private ReportersComponentModel case02ReportersComponentModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_155762() {
        intakeId = String.valueOf(TestData.csvMap.get("ELEM-155762-INTAKE01").getINTAKE_ID().get(0));

        String caseNumber01 = String.valueOf(TestData.csvMap.get("ELEM-155762-CASE01").getCSR_NUMBER().get(0));
        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber(caseNumber01)
                .organizationInstitution("")
                .build();

        String caseNumber02 = String.valueOf(TestData.csvMap.get("ELEM-155762-CASE02").getCSR_NUMBER().get(0));
        duplicateSearchResultsDto02 = DuplicateSearchResultsDto.builder()
                .caseNumber(caseNumber02)
                .organizationInstitution(organizationInstitution)
                .build();

    }


    @TmsLinks({@TmsLink("ELEM-155762")})
    @Description("Dup Search Result Grid | Full IVP | iSearch | Verify Organization / Institution under Results column header")
    @Test(groups = {"ELEM-155762", "Smoke", "V8", "English", "CI", "Duplicate Search"})
    public void ELEM_155762_CI() {
        intakeReportersComponentModel = ReportersComponentModel.builder()
                .id(APIPageFactory.getCSRReporterQuery().getPrimaryReporterIdByCaseNumber(String.valueOf(TestData.csvMap.get("ELEM-155762-INTAKE01").getCASE_NUMBER().get(0))))
                .firstName(reporterFirstName)
                .lastName(reporterLastName)
                .build();
        case01ReportersComponentModel = ReportersComponentModel.builder()
                .id(APIPageFactory.getCSRReporterQuery().getPrimaryReporterIdByCaseNumber(String.valueOf(TestData.csvMap.get("ELEM-155762-CASE01").getCASE_NUMBER().get(0))))
                .firstName(reporterFirstName)
                .lastName(reporterLastName)
                .build();
        case02ReportersComponentModel = ReportersComponentModel.builder()
                .id(APIPageFactory.getCSRReporterQuery().getPrimaryReporterIdByCaseNumber(String.valueOf(TestData.csvMap.get("ELEM-155762-CASE02").getCASE_NUMBER().get(0))))
                .firstName(reporterFirstName)
                .lastName(reporterLastName)
                .build();

        add(new UpdateReporter(intakeReportersComponentModel)).trigger();
        add(new UpdateReporter(case01ReportersComponentModel)).trigger();
        add(new UpdateReporter(case02ReportersComponentModel)).trigger();
        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new PerformSearchOnDuplicateSearchPageUntilRecordIsPresentFeature(duplicateSearchResultsDto01.getCaseNumber())).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto01)).trigger();
        add(new PerformSearchOnDuplicateSearchPageUntilRecordIsPresentFeature(duplicateSearchResultsDto02.getCaseNumber())).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto02)).trigger();


    }
}
