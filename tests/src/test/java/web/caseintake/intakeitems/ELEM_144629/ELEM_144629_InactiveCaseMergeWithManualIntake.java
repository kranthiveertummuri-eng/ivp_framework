package web.caseintake.intakeitems.ELEM_144629;

import data.enums.AppUser;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import data.picklists.Status;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import utils.TestData;
import utils.wsc.api_query.CaseQuery;
import web.caseintake.CIBaseWebTest;


public class ELEM_144629_InactiveCaseMergeWithManualIntake extends CIBaseWebTest {
    private String productName = "Product #2";
    private String eventtName = "Event #2";
    private String epaName = "Event - Product Assessment #2";
    private final String intakeErrorMessage = "Error Occurred at Case Processing Application. Case Processing user should reprocess the follow up. Please reach out Case Processing owner of the reference case";
    private final String caseErrorMessage = "System encountered a problem. Give your system admin these details.";
    private final String caseErrorCode = "Error_Code: ERR_EUI_11004";
    private final String caseErrorId = "Error_ID: EID_";

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-144629-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-144629-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-144629-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-144629-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-144629")})
    @Description("FCCM | Full IVP Mode | Status update | INTERNAL error follow up not created | Inactive case merge with Manual Intake")
    @Test(groups = {"ELEM-144629", "Formal", "V7.2"})
    public void ELEM_144629_InactiveCaseMergeWithManualIntake() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber()))
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new VerifyCaseMergeScreenDisplayedFeature())
                .add(new SelectRecordWithNameOnCaseCompareFeature(eventtName))
                .add(new ClickOnToggleButtonForSection(Section.EVENT.getValue()))
                .add(new VerifyToggleDisabledForSectionFeature(Section.EVENT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(productName))
                .add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(epaName))
                .add(new VerifyToggleEnabledForSectionFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue()))
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new VerifyIntakeStatus(Status.INTERNAL_ERROR_FOLLOW_UP_NOT_CREATED.getName()))
                .add(new ClickOnViewErrorValidateMessageAndClosePopup(intakeErrorMessage))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR))
                .add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId))
                .add(new VerifyFollowUpCreatedNotificationFeature())
                .add(new ClickOnFollowUpReceivedNotificationFeature())
                .add(new ClickOnCPViewErrorValidateMessageStatusAndClosePopup(caseErrorMessage, caseErrorCode, caseErrorId))
                .add(new ClickOnFollowUpReceivedNotificationFeature())
                .add(new OpenCaseComparisonFeature())
                .add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED))
                .add(new VerifyCaseMergeScreenDisplayedFeature())
                .add(new SelectRecordWithNameOnCaseCompareFeature(eventtName))
                .add(new VerifyToggleEnabledForSectionFeature(Section.EVENT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(productName))
                .add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue()))
                .add(new SelectRecordWithNameOnCaseCompareFeature(epaName))
                .add(new VerifyToggleEnabledForSectionFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue()))
                .add(new ClickOnCreateFollowUpAndAcceptPopUpFeature())
                .add(new VerifyCountForItemsForSection(Section.PRODUCTS.getValue(), 2))
                .add(new VerifyCountForItemsForSection(Section.EVENT_PRODUCT_ASSESSMENTS.getValue(), 4))
                .add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR))
                .add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel()))
                .add(new VerifyIntakeStatus(Status.FOLLOW_UP_CREATED.getName()))
               .triggerWithoutLogin();
    }
}