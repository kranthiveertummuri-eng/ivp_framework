package web.promethium.Security.V8;

import data.constans.UIMessages;
import data.dto.RecordPageHeaderDto;
import data.dto.ToasterPopupDto;
import data.enums.AppUser;
import data.enums.AppUserGroup;
import data.enums.caseprocessing.TaskEnum;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyRecordPageHeaderFields;
import domain.web.featuresimpl.caseprocessing.NavigateToCase;
import domain.web.featuresimpl.caseprocessing.PassDataEntryStageFeature;
import domain.web.featuresimpl.caseprocessing.PassFinalizationStageFeature;
import domain.web.featuresimpl.caseprocessing.PassReviewStageFeature;
import domain.web.featuresimpl.caseprocessing.task.VerifyTaskOwnerFeature;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.globalheader.VerifyToasterPopupDisplayedFeature;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.RandomUtil;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_122826_SecurityCPVerifyThatCaseOwnerIsAbleToAssignBackToQueueInAllTheWorkflowStage extends NoLoginWebTest {


    @TmsLinks({@TmsLink("ELEM-122826")})
    @Test(description = "Security | CP | Verify that Case Owner is able to assign back to Queue in all the workflow stage.",
            groups = {"ELEM-122826", "Sanity", "English"})
    public void ELEM_122826_SecurityCPVerifyThatCaseOwnerIsAbleToAssignBackToQueueInAllTheWorkflowStage() {

        InboxComponentModel caseModel = InboxComponentModel.builder()
                .id(TestData.csvMap.get("ELEM-122826").getCSR_ID().get(0))
                .caseItem(TestData.csvMap.get("ELEM-122826").getCASE_NUMBER().get(0))
                .caseNumber(TestData.csvMap.get("ELEM-122826").getCSR_NUMBER().get(0))
                .build();

        add(new LoginAndSwitchApp_Impl(AppUser.DATA_ENTRY_USER_1, SfAppName.CASE_PROCESSING)).trigger();
        add(new NavigateToCase(caseModel.getId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature()).trigger();
        add(new VerifyToasterPopupDisplayedFeature(ToasterPopupDto.builder().message(
                UIMessages.nameOwnsTheRecordNoDot(AppUserGroup.QU_US_DATA_ENTRY.getName(),
                        caseModel.getCaseItem())).build())).trigger();
        add(new VerifyRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .owner(AppUserGroup.QU_US_DATA_ENTRY.getName()).build())).trigger();
        add(new VerifyTaskOwnerFeature(TaskEnum.ENTER_NULL_FLAVORS.getName(), AppUserGroup.QU_US_DATA_ENTRY.getName())).trigger();
        add(new VerifyTaskOwnerFeature(TaskEnum.DE_COMPLETE.getName(), AppUserGroup.QU_US_DATA_ENTRY.getName())).trigger();

        add(new PassDataEntryStageFeature(caseModel, RandomUtil.getRandomString(), AppUser.DATA_ENTRY_USER_1)).trigger();

        add(new LoginAnotherUserFeature(AppUser.MEDICAL_REVIEW_USER_2)).trigger();
        add(new NavigateToCase(caseModel.getId())).trigger();
        add(new ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature()).trigger();
        add(new VerifyToasterPopupDisplayedFeature(ToasterPopupDto.builder().message(
                UIMessages.nameOwnsTheRecordNoDot(AppUserGroup.QU_US_MED_REVIEW.getName(),
                        caseModel.getCaseItem())).build())).trigger();
        add(new VerifyRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .owner(AppUserGroup.QU_US_MED_REVIEW.getName()).build())).trigger();
        add(new VerifyTaskOwnerFeature(TaskEnum.MR_COMPLETE.getName(), AppUserGroup.QU_US_MED_REVIEW.getName())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new PassReviewStageFeature(RandomUtil.getRandomString())).trigger();

        add(new LoginAnotherUserFeature(AppUser.FINALIZATION_USER_1)).trigger();
        add(new NavigateToCase(caseModel.getId())).trigger();
        add(new ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature()).trigger();
        add(new VerifyToasterPopupDisplayedFeature(ToasterPopupDto.builder().message(
                UIMessages.nameOwnsTheRecordNoDot(AppUserGroup.QU_US_FINALIZATION.getName(),
                        caseModel.getCaseItem())).build())).trigger();
        add(new VerifyRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .owner(AppUserGroup.QU_US_FINALIZATION.getName()).build())).trigger();
        add(new VerifyTaskOwnerFeature(TaskEnum.PERFORM_DATA_VERIFICATION_CHECKS.getName(), AppUserGroup.QU_US_FINALIZATION.getName())).trigger();
        add(new VerifyTaskOwnerFeature(TaskEnum.FINALIZATION_COMPLETE.getName(), AppUserGroup.QU_US_FINALIZATION.getName())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new PassFinalizationStageFeature(RandomUtil.getRandomString())).trigger();

        add(new LoginAnotherUserFeature(AppUser.SUBMISSION_USER_2)).trigger();
        add(new NavigateToCase(caseModel.getId(), false)).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ChangeBusinessUnitAssignBackToTheCurrentBusinessUnitFeature()).trigger();
        add(new VerifyToasterPopupDisplayedFeature(ToasterPopupDto.builder().message(
                UIMessages.nameOwnsTheRecordNoDot(AppUserGroup.QU_US_SUBMISSION.getName(),
                        caseModel.getCaseItem())).build())).trigger();
        add(new VerifyRecordPageHeaderFields(RecordPageHeaderDto.builder()
                .owner(AppUserGroup.QU_US_SUBMISSION.getName()).build())).trigger();
        add(new VerifyTaskOwnerFeature(TaskEnum.SUBMISSION_COMPLETE.getName(), AppUserGroup.QU_US_SUBMISSION.getName())).trigger();
        add(new VerifyTaskOwnerFeature(TaskEnum.EVALUATE_CASE_FOR_SUBMISSION.getName(), AppUserGroup.QU_US_SUBMISSION.getName())).trigger();
    }
}
