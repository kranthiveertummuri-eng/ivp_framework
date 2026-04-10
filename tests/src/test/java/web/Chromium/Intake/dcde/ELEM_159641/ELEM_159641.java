package web.Chromium.Intake.dcde.ELEM_159641;

import data.dto.DuplicateSearchResultsDto;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.ClickOnDCDEViewAllFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyResultsOnDuplicateSearchGridFeature;
import domain.web.featuresimpl.chromium.VerifyDCDEPanelDisplayedWithAllColumnsFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_159641 extends NoLoginWebTest {

    private E2bDto intake1;
    private E2bDto intake2;
    private E2bDto intake3;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;
    private DuplicateSearchResultsDto duplicateSearchResultsDto02;
    private DuplicateSearchResultsDto duplicateSearchResultsDto03;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159641() {
        intake1 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_PM_ALGO_NCC_I_100_1")
                .build();

        intake2 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_PM_ALGO_NCC_I_80_1")
                .build();

        intake3 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_PM_ALGO_NCC_I_70_1")
                .build();

        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-159641-CASE01").getCSR_NUMBER().get(0))))
                .caseId((String.valueOf(TestData.csvMap.get("ELEM-159641-CASE01").getCSR_ID().get(0))))
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("100")
                .build();

        duplicateSearchResultsDto02 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-159641-CASE02").getCSR_NUMBER().get(0))))
                .caseId((String.valueOf(TestData.csvMap.get("ELEM-159641-CASE02").getCSR_ID().get(0))))
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("80")
                .build();

        duplicateSearchResultsDto03 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-159641-CASE03").getCSR_NUMBER().get(0))))
                .caseId((String.valueOf(TestData.csvMap.get("ELEM-159641-CASE03").getCSR_ID().get(0))))
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("70")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159641")})
    @Test(groups = {"ELEM-159641", "English", "Regression", "Formal", "Sanity", "V8"},
            description = "CI | DCDE | No Case Category - PM-1 | Verify the duplicate cases that are equal and above 60% of confidence score displays in Duplicate Case Detection panel.")
    public void ELEM_159641() {
        add(new LoginAndSendE2B_Impl(intake1, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake1.getInboxId())).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto01)).trigger();

        add(new LoginAndSendE2B_Impl(intake2, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake2.getInboxId())).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto02)).trigger();

        add(new LoginAndSendE2B_Impl(intake3, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake3.getInboxId())).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto03)).trigger();
    }
}