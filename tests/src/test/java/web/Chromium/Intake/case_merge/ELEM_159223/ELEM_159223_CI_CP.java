package web.Chromium.Intake.case_merge.ELEM_159223;

import data.dto.DuplicateSearchResultsDto;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.salesforce.SfAppName;
import data.picklists.*;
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
import utils.TestData;
import utils.wsc.api_query.CaseQuery;
import web.salesforce.NoLoginWebTest;

import java.util.List;

import static data.constans.UIStrings.PRODUCT_NAME_AS_REPORTED;
import static data.enums.caseintake.ProductEncodingTerms.CREAM;
import static data.enums.caseintake.ProductEncodingTerms.WONDER_FLOSSER_CA;

public class ELEM_159223_CI_CP extends NoLoginWebTest {

    List<String> sectionsToScroll = List.of(Section.STUDY.getValue(),
            Section.LITERATURE.getValue(),
            Section.REPORTER.getValue(),
            Section.PATIENT.getValue(),
            Section.PARENT.getValue(),
            Section.EVENTS.getValue(),
            Section.PRODUCT.getValue());
    private E2bDto intake1;
    private DuplicateSearchResultsDto duplicateSearchResultsDto01;
    private final String productSubsectionName = "Product Information #1";
    private final String productSubsectionName2 = "Product Information #2";
    private final int columIndex1 = 1;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159223() {
        intake1 = E2bDto.builder()
                .e2bType(E2bType.R2_PVI)
                .xmlName("PVI_CT_ELEM-159223_INTAKE_1")
                .build();

        duplicateSearchResultsDto01 = DuplicateSearchResultsDto.builder()
                .caseNumber((String.valueOf(TestData.csvMap.get("ELEM-159223-CASE01").getCSR_NUMBER().get(0))))
                .businessUnit(BusinessUnit.BU_US_GBL.getName())
                .confidenceScore("80")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159223")})
    @Test(groups = {"ELEM-159223", "English", "Regression", "Formal", "Smoke", "V8"},
            description = "Full IVP | FCCM | CT | iSearch | Verify user is able to continue with Normal Duplicate Search even after the DCDE panel has provided the search results.")
    public void ELEM_159223() {
        add(new LoginAndSendE2B_Impl(intake1, AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intake1.getInboxId())).trigger();
        add(new VerifyDCDEPanelDisplayedWithAllColumnsFeature()).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new LaunchDuplicateSearch()).trigger();
        add(new PerformSearchOnDuplicateSearchPageFeature()).trigger();
        add(new VerifyResultsOnDuplicateSearchGridFeature(duplicateSearchResultsDto01)).trigger();
        add(new VerifyConfidenceScoresAreHigherThanOnDCDEScreenFeature(60)).trigger();
        add(new SelectCaseAndClickOnCompareButtonFeature(duplicateSearchResultsDto01.getCaseNumber())).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new VerifyCaseMergeScreenDisplayedFeature()).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();

        String intakeId = APIPageFactory.getIntakeQuery().getIntakeIdByInboxId(intake1.getInboxId());

        add(new NavigateToIntake_Impl(intakeId)).trigger();
        add(new VerifyIntakeStatus(Status.FOLLOW_UP_CREATED.getName())).trigger();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(duplicateSearchResultsDto01.getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).trigger();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).trigger();
        add(new VerifyFollowUpCreatedNotificationFeature()).trigger();
        add(new VerifyCountForItemsForSection(Section.PRODUCTS.getValue(), 2)).trigger();
        add(new VerifyCountForItemsForSection(Section.ATTACHMENTS.getValue(), 8)).trigger();
        add(new ClickOnDocumentNameAndSwitchToSecondTabFeature()).trigger();
        add(new ScrollToSectionOfReportFeature(sectionsToScroll)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName, PRODUCT_NAME_AS_REPORTED, WONDER_FLOSSER_CA, columIndex1)).trigger();
        add(new VerifyFieldValuesForCaseOrIntakeOnDifferenceOrSummaryReportFeature(Section.PRODUCT.getValue(), productSubsectionName2, PRODUCT_NAME_AS_REPORTED, CREAM, columIndex1)).trigger();
        add(new DownloadSummaryReportAndUploadToJiraFeature("ELEM-159223")).trigger();
    }
}