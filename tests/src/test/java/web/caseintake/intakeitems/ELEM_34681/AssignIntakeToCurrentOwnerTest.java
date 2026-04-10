package web.caseintake.intakeitems.ELEM_34681;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeReassignmentWarningFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class AssignIntakeToCurrentOwnerTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-35125"))
    @Description("Verify warning message is displayed if the new owner of the Intake record = current owner")
    @Test
    public void assignIntakeToCurrentOwnerTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyIntakeReassignmentWarningFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName(), getPersonalizedWarning(AppUser.US_GLOBAL_INTAKE_USER_1)))
                .trigger();
    }

    private String getPersonalizedWarning(AppUser user) {
        return String.format("%s already owns this record", user.getName());
    }
}
