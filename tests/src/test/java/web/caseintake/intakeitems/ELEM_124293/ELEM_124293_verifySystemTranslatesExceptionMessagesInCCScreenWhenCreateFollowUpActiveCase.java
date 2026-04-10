package web.caseintake.intakeitems.ELEM_124293;

import data.enums.AppUser;
import data.enums.InterfaceLanguage;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Section;
import domain.web.featuresimpl.caseintake.intakeitems.OpenIntakeByIdFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.CaseComponentModel;
import data.models.caseintake.IntakeComponentModel;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TestData;
import web.caseintake.CIBaseWebTest;

public class ELEM_124293_verifySystemTranslatesExceptionMessagesInCCScreenWhenCreateFollowUpActiveCase extends CIBaseWebTest {

    private CaseComponentModel getCaseModel() {
        return CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-124293-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-124293-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    private IntakeComponentModel getIntakeModel() {
        return IntakeComponentModel.builder()
                .intakeId(String.valueOf(TestData.csvMap.get("ELEM-124293-INTAKE01").getINTAKE_ID().get(0)))
                .intakeNumber(String.valueOf(TestData.csvMap.get("ELEM-124293-INTAKE01").getINTAKE_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-124293")})
    @Description("UI | FCCM JAPAN |Full IVP=True |Active| Verify that system translates Exception messages into CC Screen when Create followup into CP")
    @Test(groups = {"ELEM-124293", "Smoke", "V7", "Japan", "FCCM"})
    public void ELEM_124293_verifySystemTranslatesExceptionMessagesInCCScreenWhenCreateFollowUpActiveCase() {

        TestContext.setCurrentLocalization(InterfaceLanguage.JAPANESE);
        add(new OpenIntakeByIdFeature(getIntakeModel().getIntakeId(), getIntakeModel())).trigger(AppUser.CASE_INTAKE_JAPAN_SUPERVISOR);
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonFeature(getCaseModel().getCaseNumber())).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.SUSPECTED_FOLLOW_UP, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new WaitUntilFollowUpCreatedFeature(getIntakeModel().getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).triggerWithoutLogin();
        add(new ChangeCaseOwnerFeature(getCaseModel().getCaseId(), AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
        add(new LoginAnotherUserFeature(AppUser.CASE_PROCESSING_JAPAN_SUPERVISOR)).triggerWithoutLogin();
        add(new OpenCaseProcessingAppAndOpenCaseByIdFeature(getCaseModel().getCaseId())).triggerWithoutLogin();
        add(new VerifyPresenceOfFollowUpReceivedNotificationFeature()).triggerWithoutLogin();
        add(new ClickOnFollowUpReceivedNotificationFeature()).triggerWithoutLogin();
        add(new OpenCaseComparisonFeature()).triggerWithoutLogin();
        add(new SelectRelationshipStatusAndProvideJustificationWithoutSectionsExpandingFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).triggerWithoutLogin();
        add(new VerifyCaseMergeScreenDisplayedFeature()).triggerWithoutLogin();
        add(new VerifyToggleDisabledForSectionFeature(Section.CASE_OVERVIEW.getValue())).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpFeature()).triggerWithoutLogin();
        add(new VerifyNotVisitedAllTheSectionsWarningAndClickOkFeature()).triggerWithoutLogin();
        add(new ExpandAllSectionsOnCaseCompareFeature()).triggerWithoutLogin();
        add(new ClickOnCreateFollowUpFeature()).triggerWithoutLogin();
        add(new VerifyCaseWillBeMergedWarningFeature()).triggerWithoutLogin();

    }
}