package web.Cesium.UAT.FCCM.ELEM_145862;

import data.constans.UIStrings;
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

public class UAT_CaseIntake_VerifyStatusInternalErrorFollowUpNotCreated extends CIBaseWebTest {
    private String productName = "Product #2";
    private String eventtName = "Event #2";
    private String epaName = "Event - Product Assessment #2";

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-145862-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-145862-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-145862-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-145862-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-145862")})
    @Description("UAT | Case Intake - Full IVP | Verify Status - Internal Error Follow up not Created")
    @Test(groups = {"ELEM-145862", "UAT", "V7.2"})
    public void UAT_CaseIntake_VerifyStatusInternalErrorFollowUpNotCreated() {

        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(eventtName)).triggerWithoutLogin();
        add(new ClickOnToggleButtonForSection(Section.EVENT.getValue())).triggerWithoutLogin();
        add(new VerifyToggleDisabledForSectionFeature(Section.EVENT.getValue())).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName)).triggerWithoutLogin();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(epaName)).triggerWithoutLogin();
        add(new VerifyToggleEnabledForSectionFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue())).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).triggerWithoutLogin();
        add(new VerifyIntakeStatus(Status.INTERNAL_ERROR_FOLLOW_UP_NOT_CREATED.getName())).triggerWithoutLogin();
        add(new ClickOnViewErrorValidateMessageAndClosePopup(UIStrings.INTAKE_ERROR_MESSAGE)).triggerWithoutLogin();

        String followUpCaseId = CaseQuery.getCaseIdByCaseNumberAndStatus(getCaseModel().getCaseNumber(), AppUser.CASE_PROCESSING_SUPERVISOR, Status.FU1.getName());

        add(new ChangeCaseOwnerFeature(followUpCaseId, AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(followUpCaseId)).triggerWithoutLogin();
        add(new VerifyFollowUpCreatedNotificationFeature()).triggerWithoutLogin();
        add(new ClickOnFollowUpReceivedNotificationFeature()).triggerWithoutLogin();
        add(new ClickOnCPViewErrorValidateMessageStatusAndClosePopup(UIStrings.CASE_ERROR_MESSAGE, UIStrings.CASE_ERROR_CODE, UIStrings.CASE_ERROR_ID)).triggerWithoutLogin();
        add(new ClickOnFollowUpReceivedNotificationFeature()).triggerWithoutLogin();
        add(new OpenCaseComparisonFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(eventtName)).triggerWithoutLogin();
        add(new VerifyToggleEnabledForSectionFeature(Section.EVENT.getValue())).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(productName)).triggerWithoutLogin();
        add(new VerifyToggleEnabledForSectionFeature(Section.PRODUCT.getValue())).triggerWithoutLogin();
        add(new SelectRecordWithNameOnCaseCompareFeature(epaName)).triggerWithoutLogin();
        add(new VerifyToggleEnabledForSectionFeature(Section.EVENT_PRODUCT_ASSESSMENT.getValue())).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).triggerWithoutLogin();
        add(new VerifyCountForItemsForSection(Section.PRODUCTS.getValue(),2)).triggerWithoutLogin();
        add(new VerifyCountForItemsForSection(Section.EVENT_PRODUCT_ASSESSMENTS.getValue(), 4)).triggerWithoutLogin();
        add(new LoginAnotherUserFeature(AppUser.CASE_INTAKE_US_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseIntakeAppAndOpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).triggerWithoutLogin();
        add(new VerifyIntakeStatus(Status.FOLLOW_UP_CREATED.getName())).triggerWithoutLogin();
    }
}