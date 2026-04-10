package web.Chromium.Intake.dcde.ELEM_160088;

import data.dto.DuplicateSearchResultsDto;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.ClickOnDCDEViewAllFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyCasesSortedInDescendingOrderFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyResultsOnDuplicateSearchGridFeature;
import domain.web.featuresimpl.chromium.CreateCaseFromIntakeWithoutProceedAnywayFeature;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelDisplayedWithAllColumnsFeature;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelHasFiveCasesWithPercentageInDescendingOrderFeature;
import domain.web.featuresimpl.chromium.WaitUntilCaseAddedToSnowflakeDBFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import static data.enums.caseintake.StorageFileName.PVI_CT_ELEM_160088;

public class ELEM_160088_VerifyOnlyFiveRecordsDisplayOnDCDEPanelAndLatestDuplicateDisplayesOnPanelAsPerConfidenceScore extends NoLoginWebTest {

    private E2bDto intake1;
    private E2bDto intake2;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;
    private DuplicateSearchResultsDto duplicateSearchResultsDto02;
    private DuplicateSearchResultsDto duplicateSearchResultsDto03;
    private DuplicateSearchResultsDto duplicateSearchResultsDto04;
    private DuplicateSearchResultsDto duplicateSearchResultsDto05;
    private DuplicateSearchResultsDto duplicateSearchResultsDto06;
    private DuplicateSearchResultsDto duplicateSearchResultsDto07;


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_160088_VerifyOnlyFiveRecordsDisplayOnDCDEPanelAndLatestDuplicateDisplayesOnPanelAsPerConfidenceScore() {
        intake1 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName(PVI_CT_ELEM_160088.getName())
                .build();

        intake2 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName(PVI_CT_ELEM_160088.getName())
                .build();

        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-160088-CASE01").getCSR_NUMBER().get(0))))
                .confidenceScore("100")
                .build();

        duplicateSearchResultsDto02 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-160088-CASE02").getCSR_NUMBER().get(0))))
                .confidenceScore("80")
                .build();

        duplicateSearchResultsDto03 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-160088-CASE03").getCSR_NUMBER().get(0))))
                .confidenceScore("100")
                .build();

        duplicateSearchResultsDto04 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-160088-CASE04").getCSR_NUMBER().get(0))))
                .confidenceScore("100")
                .build();

        duplicateSearchResultsDto05 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-160088-CASE05").getCSR_NUMBER().get(0))))
                .confidenceScore("80")
                .build();

        duplicateSearchResultsDto06 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-160088-CASE06").getCSR_NUMBER().get(0))))
                .confidenceScore("100")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-160088")})
    @Description("CI | DCDE | Verify only 5 records display at DCDE Panel and the Latest Duplicate displays at the on the panel as per the confidence score.")
    @Test(groups = {"ELEM-160088", "Formal", "Regression", "V8", "Chromium", "English"})
    public void ELEM_160088_VerifyOnlyFiveRecordsDisplayOnDCDEPanelAndLatestDuplicateDisplayesOnPanelAsPerConfidenceScore() {

        add(new LoginAndSendE2B_Impl(intake1, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake1.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        String intakeId = TestContext.getIntakeId();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new VerifyDCDEPanelHasFiveCasesWithPercentageInDescendingOrderFeature()).trigger();

        add(new LoginAndSendE2B_Impl(intake2, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake2.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new CreateCaseFromIntakeWithoutProceedAnywayFeature()).trigger();

        String caseNumber = TestContext.getCaseNumber();
        duplicateSearchResultsDto07 = DuplicateSearchResultsDto.builder()
                .caseNumber(caseNumber)
                .confidenceScore("100")
                .build();

        add(new WaitUntilCaseAddedToSnowflakeDBFeature(caseNumber));

        add(new NavigateToIntake_Impl(intakeId));
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new VerifyDCDEPanelHasFiveCasesWithPercentageInDescendingOrderFeature()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyCasesSortedInDescendingOrderFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto01)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto02)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto03)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto04)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto05)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto06)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto07)).trigger();
    }
}