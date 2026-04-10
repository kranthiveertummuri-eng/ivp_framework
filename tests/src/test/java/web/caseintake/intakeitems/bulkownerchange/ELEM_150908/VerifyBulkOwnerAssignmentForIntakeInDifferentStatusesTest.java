package web.caseintake.intakeitems.bulkownerchange.ELEM_150908;

import data.enums.AppUser;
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

import static data.enums.caseintake.ItemStatus.*;

public class VerifyBulkOwnerAssignmentForIntakeInDifferentStatusesTest extends NoLoginWebTest {
    InboxComponentModel intakeNew;
    InboxComponentModel intakeInProgress;
    InboxComponentModel intakeArchived;
    InboxComponentModel intakeInvalid;
    InboxComponentModel intakeNewCaseCreated;
    List<InboxComponentModel> intakes;

    AppUser usUser = AppUser.US_GLOBAL_INTAKE_USER_1;
    AppUser usSupervisor = AppUser.CASE_INTAKE_US_SUPERVISOR;

    String successMessage = "5 owners have been changed.";


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_152338_CI() {
        UserType userType = UserType.US_SUPERVISOR_USER;
        intakeNew = IntakeItemsHelper.IntakeItem.createIntakeItem(userType);
        intakeInProgress = IntakeItemsHelper.IntakeItem.createIntakeItem(userType);
        intakeInvalid = IntakeItemsHelper.IntakeItem.createIntakeItem(userType);
        intakeArchived = IntakeItemsHelper.IntakeItem.createIntakeItem(userType);
        intakeNewCaseCreated = IntakeItemsHelper.IntakeItem.createIntakeItem(userType);
        intakes = List.of(intakeNew, intakeInProgress, intakeInvalid, intakeArchived, intakeNewCaseCreated);
    }

    @TmsLinks({@TmsLink("ELEM-152338")})
    @Test(groups = {"ELEM-152338", "SanityV8", "V8"},
            description = "CI | Intake Status | Email, E2B & Manual | Bulk Owner Assignment | Verify Bulk owner change with different Intake statuses (Part 1)")
    public void ELEM_152338_CI() {
        add(new LoginAndSwitchApp_Impl(usSupervisor, SfAppName.CASE_INTAKE)).trigger();
        add(new UpdateIntakeStatus(intakeNew.getId(), NEW.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new UpdateIntakeStatus(intakeInvalid.getId(), INVALID.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new UpdateIntakeStatus(intakeNewCaseCreated.getId(), NEW_CASE_CREATED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();
        add(new UpdateIntakeStatus(intakeArchived.getId(), ARCHIVED.getApiName(), AppUser.CASE_INTAKE_US_SUPERVISOR)).trigger();

        add(new NavigateToWorkListForIntake(ItemsCategory.ALL)).trigger();
        add(new IntakeBulkChangeOwnerFeature(intakes, usUser.getName(), successMessage)).trigger();
        add(new VerifyIntakeBulkOwnerChangeNoErrorFeature()).trigger();
    }
}
