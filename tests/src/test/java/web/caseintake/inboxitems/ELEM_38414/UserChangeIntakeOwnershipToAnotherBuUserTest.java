package web.caseintake.inboxitems.ELEM_38414;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeReassignmentWarningFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class UserChangeIntakeOwnershipToAnotherBuUserTest extends CIBaseWebTest {
    private static final String WARNING = "Ownership assignment is limited to the users within the same business unit";

    @TmsLinks(@TmsLink("ELEM-41862"))
    @Description("When User want to change Owner of another Intake record, where assigned owner -> " +
            "the system providing error message")
    @Test
    public void userChangeIntakeOwnershipToAnotherBuUserTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyIntakeReassignmentWarningFeature(intake, AppUser.CASE_INTAKE_EU_USER1.getName(), WARNING))
                .trigger(AppUser.CASE_INTAKE_US_SUPERVISOR);
    }
}
