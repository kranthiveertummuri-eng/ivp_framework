package web.caseintake.intakeitems.bulkownerchange;

import data.enums.AppUser;
import data.enums.caseintake.ItemsCategory;
import data.enums.caseintake.UserType;
import data.enums.salesforce.SfAppName;
import data.models.caseintake.InboxComponentModel;
import data.picklists.ArchiveJustificationSnowflake;
import data.picklists.InboxInvalidReason;
import domain.web.featuresimpl.caseintake.intakeitems.*;
import domain.web.featuresimpl.caseintake.product.EncodeProductViaEnter_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAndSwitchApp_Impl;
import domain.web.featuresimpl.salesforce.login.LoginAnotherUserFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import web.salesforce.NoLoginWebTest;

import java.util.List;

public class VerifyBulkOwnerAssignmentForIntakeTest extends NoLoginWebTest {
    InboxComponentModel intakeFail;
    InboxComponentModel intakeSuccess;
    InboxComponentModel intakeInvalidFail;
    InboxComponentModel intakeArchiveSuccess;
    InboxComponentModel intakeArchiveFail;

    AppUser usUser = AppUser.CASE_INTAKE_EU_USER1;
    AppUser usSupervisor = AppUser.CASE_INTAKE_EU_SUPERVISOR;

    String successMessage = "1 owner has been changed.";
    String failMessage = "1 record encountered an error.";
    String failAllMessage = "2 records encountered an error.";
    String partialSuccessMessage = "1 owner has been changed. 1 record encountered an error.";


    @BeforeClass(alwaysRun = true)
    public void beforeClass_ELEM_152255_CI() {
        intakeFail = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.EU_SUPERVISOR_USER);
        intakeSuccess = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.EU_STANDARD_USER);
        intakeInvalidFail = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.EU_SUPERVISOR_USER);
        intakeArchiveSuccess = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.EU_STANDARD_USER);
        intakeArchiveFail = IntakeItemsHelper.IntakeItem.createIntakeItem(UserType.EU_SUPERVISOR_USER);
    }

    @TmsLinks({@TmsLink("ELEM-152255")})
    @Test(groups = {"ELEM-152255", "SmokeV8", "V8"},
            description = "CI | Intake | Bulk Owner Assignment | Worklists -> Verify presence of button, Pop-up and error messages")
    public void ELEM_152255_CI() {
        add(new LoginAndSwitchApp_Impl(usSupervisor, SfAppName.CASE_INTAKE)).trigger();
        add(new NavigateToIntake_Impl(intakeArchiveFail.getId())).trigger();
        add(new EncodeProductViaEnter_Impl("Wonder Drug - FR")).trigger();
        add(new ArchiveIntakeFeature(intakeArchiveFail, ArchiveJustificationSnowflake.QUERIES_PRODUCT_COMPLAINTS, false, usSupervisor)).trigger();
        add(new MarkIntakeInvalidFeature(intakeInvalidFail, InboxInvalidReason.PATIENT_INFORMATION_MISSING)).trigger();

        add(new LoginAnotherUserFeature(usUser)).trigger();
        add(new NavigateToIntake_Impl(intakeFail.getId())).trigger();
        add(new NavigateToIntake_Impl(intakeSuccess.getId())).trigger();
        add(new VerifyIntakeBulkChangeOwnerFeature(ItemsCategory.GENERAL, intakeSuccess)).trigger();
        add(new VerifyIntakeBulkChangeOwnerFeature(ItemsCategory.ALL, intakeSuccess)).trigger();
        add(new VerifyIntakeBulkChangeOwnerFeature(ItemsCategory.RECENTLY_VIEWED, intakeSuccess)).trigger();
        add(new MarkIntakeInvalidFeature(intakeSuccess, InboxInvalidReason.PATIENT_INFORMATION_MISSING)).trigger();
        add(new VerifyIntakeBulkChangeOwnerFeature(ItemsCategory.INVALID, intakeSuccess)).trigger();
        add(new IntakeBulkChangeOwnerFeature(List.of(intakeSuccess, intakeInvalidFail), usUser.getName(), failAllMessage)).trigger();
        add(new ArchiveIntakeFeature(intakeArchiveSuccess, ArchiveJustificationSnowflake.QUERIES_PRODUCT_COMPLAINTS, false, usUser)).trigger();
        add(new VerifyIntakeBulkChangeOwnerFeature(ItemsCategory.ARCHIVED, intakeArchiveSuccess)).trigger();
        add(new IntakeBulkChangeOwnerFeature(List.of(intakeArchiveSuccess), usUser.getName(), successMessage)).trigger();
        add(new IntakeBulkChangeOwnerFeature(List.of(intakeArchiveFail), AppUser.US_GLOBAL_INTAKE_USER_1.getName(), failMessage)).trigger();
        add(new IntakeBulkChangeOwnerFeature(List.of(intakeArchiveSuccess, intakeArchiveFail), usUser.getName(), partialSuccessMessage)).trigger();
    }
}
