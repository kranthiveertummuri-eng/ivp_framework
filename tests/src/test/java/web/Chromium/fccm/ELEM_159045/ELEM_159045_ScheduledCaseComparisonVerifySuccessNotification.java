package web.Chromium.fccm.ELEM_159045;

import data.constans.UIStrings;
import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.PathInJSON;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyBellNotificationWithoutOpeningIntakeFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyComplexCaseComparisonScreenDisplayedWithDifferenceReportFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import reporting.CustomOperations.DataInsert_ExtentReport;
import utils.TestContext;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_159045_ScheduledCaseComparisonVerifySuccessNotification extends NoLoginWebTest {

    IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
    private E2bDto intakeDto;
    private CaseComponentModel caseModel;
    private int recordsAmount = 40;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_159045_ScheduledCaseComparisonVerifySuccessNotification() {

        caseModel = CaseComponentModel.builder()
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-159045-CASE01").getCSR_NUMBER().get(0)))
                .build();

        intakeDto = E2bDto.builder()
                .e2bType(E2bType.R2)
                .xmlName("40prod_40ev")
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-159045")})
    @Test(groups = {"ELEM-159045", "English", "Regression", "Smoke", "Formal", "V8"},
            description = "CI Only | FCCM | Scheduled Case Comparison | Verify 'Scheduled Case Comparison' Success Notification.")
    public void ELEM_159045_ScheduledCaseComparisonVerifySuccessNotification() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(intakeDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intakeDto.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();
        add(new ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyRecordsNotGeneratedFeature()).trigger();
        int counter = userMenu.getBellNotificationCount();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyComplexCaseComparisonStartedAlertFeature(TestContext.getIntakeNumber(), caseModel.getCaseNumber())).trigger();
        add(new ClickOnAlertOKButtonAndVerifyDuplicateSearchDisplayedFeature()).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new VerifyBellNotificationCounterIncreasedByOneFeature(counter)).trigger();
        add(new VerifyBellNotificationWithoutOpeningIntakeFeature(UIStrings.getScheduledCaseComparison(TestContext.getIntakeNumber(), caseModel.getCaseNumber()))).trigger();
        add(new ClickOnCompareStatusOnComplexCaseCompareCardFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyComplexCaseComparisonScreenDisplayedWithDifferenceReportFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationWithoutSectionsExpandingFeature(RelationshipStatus.PROCEED_TO_MERGE, Justification.INCOMING_FILE_CONTAINS_FOLLOWUP_INFORMATION_TO_EXISTING_CASE_SELECTED)).trigger();
        add(new ClickOnCreateFollowUpAndAcceptPopUpFeature()).trigger();
        add(new WaitUntilFollowUpCreatedFeature(TestContext.getIntakeId(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        Response deltaJsonResponse = CaseIntakePageFactory.getCaseProcessingComponents().getDeltaJson(TestContext.getIntakeNumber(), String.valueOf(AppUser.CASE_INTAKE_US_SUPERVISOR));
        DataInsert_ExtentReport.jsonDataInsert("Delta Json for: " + TestContext.getIntakeNumber(), deltaJsonResponse.getBody().asString());

        add(new VerifyDeltaJSONContainsRecordsAmountFeature(deltaJsonResponse, recordsAmount, PathInJSON.CSR_PRODUCT.getPath())).trigger();
        add(new VerifyDeltaJSONContainsRecordsAmountFeature(deltaJsonResponse, recordsAmount, PathInJSON.CSR_REACTION.getPath())).trigger();
    }
}