package web.caseintake.intakeitems.bulkownerchange.ELEM_150908;

import data.enums.AppUser;
import data.enums.caseintake.ItemStatus;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.IntakeBulkChangeOwnerFeature;
import domain.web.featuresimpl.caseintake.intakeitems.NavigateToWorkListForIntake;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeBulkOwnerChangeNoErrorFeature;
import domain.web.featuresimpl.chromium.UpdateIntakeStatus;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import helpers.IntakeItemsHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class VerifyBulkOwnerAssignmentForIntakeInDifferentStatusesFailTest extends NoLoginWebTest {
    InboxComponentModel intakePendingFollowup;
    InboxComponentModel intakeMarkedAsFollowup;
    InboxComponentModel intakeFollowupCreated;
    InboxComponentModel intakeMarkedAsDuplicate;
    InboxComponentModel intakeInternalErrorCaseNotCreated;
    InboxComponentModel intakeInternalErrorFollowupNotCreated;
    List<InboxComponentModel> intakes;

    AppUser usUser = AppUser.US_GLOBAL_INTAKE_USER_1;
    AppUser usSupervisor = AppUser.CASE_INTAKE_US_SUPERVISOR;

    String successMessage = "6 owners have been changed.";


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_152357_CI() {
        UserType userType = UserType.US_SUPERVISOR_USER;
        intakePendingFollowup = IntakeItemsHelper.IntakeItem.createIntakeItem(userType);
        intakeMarkedAsFollowup = IntakeItemsHelper.IntakeItem.createIntakeItem(userType);
        intakeMarkedAsDuplicate = IntakeItemsHelper.IntakeItem.createIntakeItem(userType);
        intakeFollowupCreated = IntakeItemsHelper.IntakeItem.createIntakeItem(userType);
        intakeInternalErrorCaseNotCreated = IntakeItemsHelper.IntakeItem.createIntakeItem(userType);
        intakeInternalErrorFollowupNotCreated = IntakeItemsHelper.IntakeItem.createIntakeItem(userType);

        intakes = List.of(intakePendingFollowup, intakeMarkedAsDuplicate, intakeFollowupCreated, intakeMarkedAsFollowup, intakeInternalErrorCaseNotCreated, intakeInternalErrorFollowupNotCreated);
    }

    @TmsLinks({@TmsLink("ELEM-152357")})
    @Test(groups = {"ELEM-152357", "SanityV8", "V8"},
            description = "CI | Intake Status | Email, E2B & Manual | Bulk Owner Assignment | Verify Bulk owner change with different Intake statuses (Part 2)")
    public void ELEM_152357_CI() {
        add(new LoginAndSwitchApp_Impl(usSupervisor, SfAppName.CASE_INTAKE)).trigger();
        add(new UpdateIntakeStatus(intakeFollowupCreated.getId(), ItemStatus.FOLLOWUP_CREATED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR));
        add(new UpdateIntakeStatus(intakePendingFollowup.getId(), ItemStatus.PENDING_AS_FOLLOWUP.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR));
        add(new UpdateIntakeStatus(intakeMarkedAsDuplicate.getId(), ItemStatus.MARKED_AS_DUPLICATE.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR));
        add(new UpdateIntakeStatus(intakeMarkedAsFollowup.getId(), ItemStatus.MARKED_AS_FOLLOWUP.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR));
        add(new UpdateIntakeStatus(intakeInternalErrorCaseNotCreated.getId(), ItemStatus.INT_ERROR_CASE_NOT_CREATED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR));
        add(new UpdateIntakeStatus(intakeInternalErrorFollowupNotCreated.getId(), ItemStatus.INT_ERROR_FOLLOWUP_NOT_CREATED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR));

        add(new NavigateToWorkListForIntake(ItemsCategory.ALL)).trigger();
        add(new IntakeBulkChangeOwnerFeature(intakes, usUser.getName(), successMessage)).trigger();
        add(new VerifyIntakeBulkOwnerChangeNoErrorFeature()).trigger();
    }
}
