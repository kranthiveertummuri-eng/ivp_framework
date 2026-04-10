package web.Chromium.Intake.dcde.ELEM_159640;

import com.codeborne.selenide.Selenide;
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
import domain.web.featuresimpl.chromium.VerifyDCDEPanelNotDisplayedFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_159640_CI extends NoLoginWebTest {

    private E2bDto intake1;
    private E2bDto intake2;
    private E2bDto intake3;
    private E2bDto intake4;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;
    private DuplicateSearchResultsDto duplicateSearchResultsDto02;
    private DuplicateSearchResultsDto duplicateSearchResultsDto03;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159640_CI() {
        intake1 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_CT_ELEM-159640_INTAKE_1")
                .build();

        intake2 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_CT_ELEM-159640_INTAKE_2")
                .build();

        intake3 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_CT_ELEM-159640_INTAKE_3")
                .build();

        intake4 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_CT_ELEM-159640_INTAKE_4")
                .build();

        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-159640-CASE01").getCSR_NUMBER().get(0))))
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("100")
                .build();

        duplicateSearchResultsDto02 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-159640-CASE02").getCSR_NUMBER().get(0))))
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("80")
                .build();

        duplicateSearchResultsDto03 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-159640-CASE03").getCSR_NUMBER().get(0))))
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("60")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159640")})
    @Test(groups = {"ELEM-159640", "English", "Regression", "Formal", "Smoke", "V8"},
            description = "CI | DCDE | CT | Verify the duplicate cases that are equal and above 60% of confidence score displays in Duplicate Case Detection panel.")
    public void ELEM_159640_CI() {
        add(new LoginAndSendE2B_Impl(intake1, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake1.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto01)).trigger();

        add(new LoginAndSendE2B_Impl(intake2, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake2.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto02)).trigger();

        add(new LoginAndSendE2B_Impl(intake3, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake3.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto03)).trigger();

        add(new LoginAndSendE2B_Impl(intake4, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake4.getInboxId())).trigger();
        Selenide.refresh();
        add(new VerifyDCDEPanelNotDisplayedFeature()).trigger();
    }
}
