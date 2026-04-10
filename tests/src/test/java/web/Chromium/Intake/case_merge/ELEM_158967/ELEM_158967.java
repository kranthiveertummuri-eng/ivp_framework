package web.Chromium.Intake.case_merge.ELEM_158967;

import data.dto.DuplicateSearchResultsDto;
import data.dto.E2bDto;
import data.dto.ReportFieldsDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.picklists.*;
import data.sobjectfields.CaseFields;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSendE2B_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import domain.web.pageobjects.pages.APIPageFactory;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.SeleniumUtils;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

import static data.constans.UIStrings.NOT_AVAILABLE_TO_SENDER;

public class ELEM_158967 extends NoLoginWebTest {

    private E2bDto intake1;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;
    private ReportFieldsDto reportFieldsDto;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_158967() {
        intake1 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_PM_NoCaseCategory_ALGO")
                .build();

        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-158967-CASE01").getCSR_NUMBER().get(0))))
                .caseId((String.valueOf(TestData.csvMap.get("ELEM-158967-CASE01").getCSR_ID().get(0))))
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("90")
                .build();

        reportFieldsDto = ReportFieldsDto.builder()
                .section(Section.CASE_OVERVIEW.getValue())
                .subsection(Section.CASE_OVERVIEW.getValue())
                .fieldLabel(CaseFields.CASE_CATEGORY.getLabel())
                .caseValue(NOT_AVAILABLE_TO_SENDER)
                .intakeValue(NOT_AVAILABLE_TO_SENDER)
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-158967")})
    @Test(groups = {"ELEM-158967", "English", "Regression", "Formal", "Smoke", "V8"},
            description = "Full IVP | FCCM | No Case Category | Active | Verify the FCCM flow is successful when compared from 'Extensive Duplicate Case Detection' UI.")
    public void ELEM_158967() {
        add(new LoginAndSendE2B_Impl(intake1, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake1.getInboxId())).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ClickOnDCDEViewAllFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto01)).trigger();
        add(new VerifyConfidenceScoresAreHigherThanOnDCDEScreenFeature(60)).trigger();
        add(new SelectCaseAndClickOnCompareButtonFeature(duplicateSearchResultsDto01.getCaseNumber())).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();

        String intakeId = APIPageFactory.getIntakeQuery().getIntakeIdByInboxId(intake1.getInboxId());

        add(new WaitUntilFollowUpCreatedFeature(intakeId, AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new ChangeCaseOwnerFeature(duplicateSearchResultsDto01.getCaseId(), AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(duplicateSearchResultsDto01.getCaseId())).trigger();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).trigger();
        add(new ClickOnFollowUpReceivedNotificationFeature()).trigger();
        add(new OpenCaseComparisonFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();
        add(new VerifyCountForItemsForSection(Section.PRODUCTS.getValue(), 2)).trigger();
        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();
        add(new VerifyFieldValuesForCaseAndIntakeOnDifferenceOrSummaryReportFeature(reportFieldsDto)).trigger();
        add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-158967")).trigger();

        SeleniumUtils.switchToFirstBrowserTab();
        add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new VerifyIntakeStatus(Status.FOLLOW_UP_CREATED.getName())).trigger();
    }
}