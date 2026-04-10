package domain.web.featuresimpl.whole_test.promethium_sm;

import data.constans.UIStrings;
import data.dto.RouteCaseBackwardsDto;
import data.dto.SubmissionsSearchParametersDto;
import data.enums.caseintake.EventEncodingTerms;
import data.enums.caseprocessing.CaseStage;
import data.models.caseSubmission.ReportModel;
import data.models.caseSubmission.builders.ReportModelBuilder;
import data.models.caseintake.CaseComponentModel;
import data.picklists.CountrySnowflake;
import domain.web.featuresimpl.Feature;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeRecordBaseFeature;
import domain.web.helpers.caseSubmission.CaseHelper;
import domain.web.page_objects_unified.pages.UnifiedPageFactory;
import domain.web.pageobjects.pages.APIPageFactory;
import domain.web.pageobjects.pages.SubmissionsPageFactory;
import utils.DateUtil;
import utils.RandomUtil;
import utils.TestContext;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import static data.enums.AppUserGroup.QU_US_FINALIZATION;
import static data.enums.caseprocessing.CaseStage.*;
import static data.enums.caseprocessing.TaskEnum.*;
import static data.enums.casesubmission.SignificantForIcsrReporting.NON_SIGNIFICANT;
import static data.enums.casesubmission.SignificantForIcsrReporting.SIGNIFICANT;
import static data.enums.casesubmission.reportscheduler.Destination.CLIENT_REVIEW;
import static data.enums.casesubmission.reportscheduler.Destination.SM_TEST_4;
import static data.enums.casesubmission.reportscheduler.ReportForm.CIOMS_I;

public class ELEM_163970_VerifyBackwardCaseRouting implements Feature {
    CaseComponentModel caseModel;

    public ELEM_163970_VerifyBackwardCaseRouting(CaseComponentModel caseModel) {
        this.caseModel = caseModel;
    }

    @Override
    public void init() {
    }

    @Override
    public void execute() {
        //Step-3
//        Back-route the case from SM to FE
//        Click on multi-functional button
//        Click on back-route option
//        Add task and comments
        UnifiedPageFactory.getWrappedGlobalHeader()
                .openMultifunctionalMenuAndClickRouteCaseBackwards()
                .fillAllFields(RouteCaseBackwardsDto.builder()
                        .selectAPreviousStage(FINALIZATION.getName())
                        .enterRoutingComment(RandomUtil.getRandomString())
                        .taskSubject(RandomUtil.getRandomString())
                        .taskDescription(RandomUtil.getRandomString())
                        .taskAssignee(QU_US_FINALIZATION.getName())
                        .build())
                .clickTaskAdd()
                .clickOK();

        UnifiedPageFactory.getWrappedGlobalHeader()
                .verifyIfToastPopupIsPresent("Case " + caseModel.getCaseNumber() + " has been routed backward", true);

        //Step-5
//        Verify impact on FR packet due to case correction
//        As status of FR packet associated report is READY_FOR_REVIEW
//        It should be update Local packet status to Local Data entry as Local packet is re-opened
//        It should update owner to related local BU user group
//        It should recreate workflow milestone which should be Local Data Entry 2
//        It should not be in editable state when central case in FE stage
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnLocalManagementUnderCsrNavigationWidget()
                .clickLocalPackageInGrid(UIStrings.REST_OF_WORLD, CountrySnowflake.FR.getLabelLocalized())
                .verifyCurrentCaseStage(LOCAL_DATA_ENTRY.getName())
                .verifyUpcomingTaskName(ENTER_LOCAL_DATA_2.getName())
                .verifyUpcomingTaskNameIsNonEditable(ENTER_LOCAL_DATA_2.getName());

        //Step-6
//        Verify impact on US packet due to case correction
//        As status of US packet associated report is GENERATION_ERROR
//        US packet owner should receive a bell notification stating
//        Case routed backwards {csr_local.csr.csr_number}
//        was routed back from submission to finalization
//
//        When user clicks on notification should open local packet in new lightning console tab
//        The Local package should be open for editing
//        It should not be in editable state when central case in FE stage
        new IntakeRecordBaseFeature()
                .openCaseProcessingAppAndOpenCaseById(caseModel.getCaseId());

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnLocalManagementUnderCsrNavigationWidget()
                .clickLocalPackageInGrid(UIStrings.REST_OF_WORLD, CountrySnowflake.US.getLabelLocalized())
                .verifyCurrentCaseStage(LOCAL_DATA_ENTRY.getName())
                .verifyUpcomingTaskNameIsNonEditable(ENTER_LOCAL_DATA.getName());

        //Step-7
//        Verify impact on CA packet due to case correction
//        As status of CA packet associated report is READY_FOR_SUBMISSION
//        It should be update Local packet status to Local Data entry as Local packet is re-opened
//        It should update owner to related local BU user group
//        It should recreate workflow milestone which should be Local Data Entry 2
//        It should not be in editable state when central case in FE stage
        new IntakeRecordBaseFeature()
                .openCaseProcessingAppAndOpenCaseById(caseModel.getCaseId());

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnLocalManagementUnderCsrNavigationWidget()
                .clickLocalPackageInGrid(UIStrings.REST_OF_WORLD, CountrySnowflake.CA.getLabelLocalized())
                .verifyCurrentCaseStage(LOCAL_DATA_ENTRY.getName())
                .verifyUpcomingTaskName(ENTER_LOCAL_DATA_2.getName())
                .verifyUpcomingTaskNameIsNonEditable(ENTER_LOCAL_DATA_2.getName());

        //Move to Case and assign to current user
        new IntakeRecordBaseFeature()
                .openCaseProcessingAppAndOpenCaseById(caseModel.getCaseId());
        APIPageFactory.getAPIUpdate()
                .changeCaseOwner(caseModel.getCaseId(), TestContext.getAppUser());
        UnifiedPageFactory.getWrappedGlobalHeader()
                .refreshActiveTab();

        //Step-8
//        Edit Central case
//                Update EPA against any 1 datasheet as UNLISTED | OTHERS | TEST7
        APIPageFactory
                .getAPIUpdate()
                .updateListedness(TestContext.getCaseNumber(),"2","5","TEST7", TestContext.getAppUser());

        //Step-9
//        Move case back to Submission stage via clearing milestones
        UnifiedPageFactory.getWrappedIntakeItemRecord()
                .getActivityPublisherComponent()
                .selectLastStepStageCheckbox(FINALIZATION_COMPLETE_2)
                .typeComment(RandomUtil.getRandomString())
                .save();

        //Step-10
//        Verify impact on FR packet after central case again move to Submission stage
//        It should be in editable state when central case in SM stage
//        User should edit sections successfully
//        FR packet should have EPA against any 1 datasheet as UNLISTED | OTHERS | TEST7 which recently updated in central by user
        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnLocalManagementUnderCsrNavigationWidget()
                .clickLocalPackageInGrid(UIStrings.REST_OF_WORLD, CountrySnowflake.FR.getLabelLocalized())
                .clickEventProductAssessmentsGridLink("Anal abscess")
                .verifyListedness("Unlisted")
                .verifyJustification("Other")
                .verifyJustificationText("TEST7");

        //Step-11
//        Verify impact on US packet after central case again move to Submission stage
//        It should be in editable state when central case in SM stage
//        User should edit sections successfully
//        US packet should have EPA against any 1 datasheet as UNLISTED | OTHERS | TEST7 which recently updated in central by user
        new IntakeRecordBaseFeature()
                .openCaseProcessingAppAndOpenCaseById(caseModel.getCaseId());

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnLocalManagementUnderCsrNavigationWidget()
                .clickLocalPackageInGrid(UIStrings.REST_OF_WORLD, CountrySnowflake.US.getLabelLocalized())
                .clickEventProductAssessmentsGridLink("Anal abscess")
                .verifyListedness("Unlisted")
                .verifyJustification("Other")
                .verifyJustificationText("TEST7");

        //Step-12
//        Verify impact on CA packet after central case again move to Submission stage
//        It should be in editable state when central case in SM stage
//        User should edit sections successfully
//        US packet should have EPA against any 1 datasheet as UNLISTED | OTHERS | TEST7 which recently updated in central by user
        new IntakeRecordBaseFeature()
                .openCaseProcessingAppAndOpenCaseById(caseModel.getCaseId());

        UnifiedPageFactory.getCaseDetailsPage()
                .clickOnLocalManagementUnderCsrNavigationWidget()
                .clickLocalPackageInGrid(UIStrings.REST_OF_WORLD, CountrySnowflake.CA.getLabelLocalized())
                .clickEventProductAssessmentsGridLink("Anal abscess")
                .verifyListedness("Unlisted")
                .verifyJustification("Other")
                .verifyJustificationText("TEST7");

    }
}
