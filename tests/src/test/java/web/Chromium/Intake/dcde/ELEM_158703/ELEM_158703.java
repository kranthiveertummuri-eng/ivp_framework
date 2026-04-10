package web.Chromium.Intake.dcde.ELEM_158703;

import data.constans.UIStrings;
import data.dto.DuplicateSearchResultsDto;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.picklists.BusinessUnit;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifyAlertMessagePresence;
import domain.web.featuresimpl.caseintake.duplicatesearch.VerifySearchParameterPresence;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.ClickOnDCDEViewAllFeature;
import domain.web.featuresimpl.caseintake.intakeitems.SelectCaseAndClickOnCompareButtonFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyConfidenceScoresAreHigherThanOnDCDEScreenFeature;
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

public class ELEM_158703 extends NoLoginWebTest {

    private E2bDto intake1;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158703() {
        intake1 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_PM_ALGO_NCC_I_100_1")
                .build();

        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-158703-CASE01").getCSR_NUMBER().get(0))))
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("100")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158703")})
    @Test(groups = {"ELEM-158703", "English", "Formal", "Sanity", "V8"},
            description = "CI | FCCM | No Case Category - PM | Verify the duplicate cases displays in Duplicate Case Detection panel and in the Dup search screen.")
    public void ELEM_158703() {
        add(new LoginAndSendE2B_Impl(intake1, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake1.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyAlertMessagePresence(UIStrings.SYSTEM_FETCH_ALERT, true)).trigger();
        add(new VerifyAlertMessagePresence(UIStrings.EXTENSIVE_DUPLICATE_DETECTION_SEARCH_PARAMETER_DISABLED_ALERT, true)).trigger();
        add(new VerifySearchParameterPresence(false)).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto01)).trigger();
        add(new VerifyConfidenceScoresAreHigherThanOnDCDEScreenFeature(60)).trigger();
        add(new VerifySearchParameterPresence(false)).trigger();
        add(new VerifyAlertMessagePresence(UIStrings.SYSTEM_FETCH_ALERT, false)).trigger();
        add(new VerifyAlertMessagePresence(UIStrings.EXTENSIVE_DUPLICATE_DETECTION_SEARCH_PARAMETER_DISABLED_ALERT, true)).trigger();
        add(new SelectCaseAndClickOnCompareButtonFeature(duplicateSearchResultsDto01.getCaseNumber())).trigger();
    }
}