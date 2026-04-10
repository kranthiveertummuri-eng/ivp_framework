package web.Chromium.Intake.dcde.ELEM_167782;

import data.dto.DuplicateSearchResultsDto;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.picklists.Status;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.ClickOnDCDEViewAllFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyResultsOnDuplicateSearchGridFeature;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelDisplayedWithAllColumnsFeature;
import domain.web.featuresimpl.chromium.VerifyIntakeStatus;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_167782_DeletedCasesShouldBeVisibleOnDCDEPanelAlongWithCasesFromDifferentCaseCategory extends NoLoginWebTest {

    private E2bDto intake;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;
    private DuplicateSearchResultsDto duplicateSearchResultsDto02;
    private DuplicateSearchResultsDto duplicateSearchResultsDto03;
    private DuplicateSearchResultsDto duplicateSearchResultsDto04;
    private DuplicateSearchResultsDto duplicateSearchResultsDto05;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_167782_DeletedCasesShouldBeVisibleOnDCDEPanelAlongWithCasesFromDifferentCaseCategory() {
        intake = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_PM_ALGO_TEST_CASE_2")
                .build();

        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-167782-CASE01").getCSR_NUMBER().get(0))))
                .caseStatus(Status.VALID_CASE.getName())
                .confidenceScore("100")
                .build();

        duplicateSearchResultsDto02 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-167782-CASE02").getCSR_NUMBER().get(0))))
                .caseStatus(Status.DELETED.getName())
                .confidenceScore("100")
                .build();

        duplicateSearchResultsDto03 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-167782-CASE03").getCSR_NUMBER().get(0))))
                .caseStatus(Status.DELETED.getName())
                .confidenceScore("100")
                .build();

        duplicateSearchResultsDto04 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-167782-CASE04").getCSR_NUMBER().get(0))))
                .caseStatus(Status.DELETED.getName())
                .confidenceScore("100")
                .build();

        duplicateSearchResultsDto05 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-167782-CASE05").getCSR_NUMBER().get(0))))
                .caseStatus(Status.VALID_CASE.getName())
                .confidenceScore("100")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-167782")})
    @Test(groups = {"ELEM-167782", "English", "Formal", "Regression", "V8.1"},
            description = "DCDE | Custom setting | 'Include Deleted cases' -> true | Include all mapped categories -> True | Deleted Cases should be visible on DCDE panel along with cases from different 'Case Category' | PM Algo")
    public void ELEM_167782_DeletedCasesShouldBeVisibleOnDCDEPanelAlongWithCasesFromDifferentCaseCategory() {
        add(new LoginAndSendE2B_Impl(intake, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new VerifyIntakeStatus(Status.IN_PROGRESS.getName())).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto01)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto02)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto03)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto04)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto05)).trigger();
    }
}