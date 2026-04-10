package web.Chromium.Intake.SCC.ELEM_162826;

import data.dto.E2bDto;
import data.enums.AppUser;
import data.enums.E2bType;
import data.enums.caseintake.Button;
import data.enums.caseintake.StorageFileName;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.CaseComponentModel;
import data.picklists.Justification;
import data.picklists.RelationshipStatus;
import data.picklists.Status;
import domain.web.featuresimpl.caseintake.CloseActiveSubtabInCIFeature;
import domain.web.featuresimpl.caseintake.duplicatesearch.LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature;
import domain.web.featuresimpl.caseintake.e2b.SendE2BFeature;
import domain.web.featuresimpl.caseintake.inboxrecord.ProcessE2bInboxCreateAndOpenIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToIntake_Impl;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyComplexCaseComparisonScreenDisplayedWithDifferenceReportFeature;
import domain.web.featuresimpl.chromium.*;
import domain.web.featuresimpl.globalheader.AssignToSelfThroughMultifunctionalMenu_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.pageobjects.pages.CaseIntakePageFactory;
import domain.web.pageobjects.pages.salesforce.IUserMenu;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.TestContext;
import utils.TestData;
import web.salesforce.NoLoginWebTest;

public class ELEM_162826_VerifySCCPanelRemovedWhenIntakeStatusMarkedAsDuplicate extends NoLoginWebTest {

    IUserMenu userMenu = CaseIntakePageFactory.getWrappedUserMenu();
    private E2bDto intakeDto;
    private CaseComponentModel caseModel;

    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_162826_VerifySCCPanelRemovedWhenIntakeStatusMarkedAsDuplicate() {

        intakeDto = E2bDto.builder()
                .e2bType(E2bType.R2)
                .xmlName(StorageFileName.R2_FDA_35P_35E.getName())
                .build();

        caseModel = CaseComponentModel.builder()
                .caseId(String.valueOf(TestData.csvMap.get("ELEM-162826-CASE01").getCSR_ID().get(0)))
                .caseNumber(String.valueOf(TestData.csvMap.get("ELEM-162826-CASE01").getCSR_NUMBER().get(0)))
                .build();
    }

    @TmsLinks({@TmsLink("ELEM-162826")})
    @Test(groups = {"ELEM-162826", "English", "Regression", "Formal", "V8"},
            description = "FCCM | CI | In-Active | Scheduled Case Comparison | Verify SCC Panel is removed when the Intake status is Marked as Duplicate.")
    public void ELEM_162826_VerifySCCPanelRemovedWhenIntakeStatusMarkedAsDuplicate() {

        add(new LoginAndSwitchApp_Impl(AppUser.CASE_INTAKE_US_SUPERVISOR, SfAppName.CASE_INTAKE)).trigger();
        add(new SendE2BFeature(intakeDto)).trigger();
        add(new ProcessE2bInboxCreateAndOpenIntake_Impl(intakeDto.getInboxId())).trigger();
        add(new AssignToSelfThroughMultifunctionalMenu_Impl()).trigger();

        add(new ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyRecordsNotGeneratedFeature()).trigger();
        add(new LaunchDuplicateSearchAndSearchCaseByNumberAndClickOnCompareButtonWithoutCaseCompareVerificationFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyComplexCaseComparisonStartedAlertFeature(TestContext.getIntakeNumber(), caseModel.getCaseNumber())).trigger();
        int counter = userMenu.getBellNotificationCount();
        add(new ClickOnAlertOKButtonAndVerifyDuplicateSearchDisplayedFeature()).trigger();
        add(new CloseActiveSubtabInCIFeature()).trigger();
        add(new VerifyBellNotificationCounterIncreasedByOneFeature(counter)).trigger();
        add(new ClickOnRefreshButtonForScheduledCaseComparisonAndVerifyCaseOrIntakeDisplayedWithStatusFeature(caseModel.getCaseNumber(), Button.COMPARE.getName())).trigger();
        add(new ClickOnCompareStatusOnComplexCaseCompareCardFeature(caseModel.getCaseNumber())).trigger();
        add(new VerifyComplexCaseComparisonScreenDisplayedWithDifferenceReportFeature()).trigger();
        add(new SelectRelationshipStatusAndProvideJustificationFeature(RelationshipStatus.DUPLICATE, Justification.INCOMING_FILE_IS_NOT_RELATED_TO_EXISTING_CASE_SELECTED)).trigger();

        add(new NavigateToIntake_Impl(TestContext.getIntakeId())).trigger();
        add(new VerifyIntakeStatus(Status.MARKED_AS_DUPLICATE.getName())).trigger();
        add(new VerifyScheduledCaseComparisonPanelNotDisplayedFeature()).trigger();
    }
}