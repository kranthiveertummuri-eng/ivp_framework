package web.caseintake.intakeitems.ELEM_34681;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.ChangeOwnerFromIntakeRecordFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class ChangeIntakeOwnerTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-35111"))
    @Description("Verify user is able to change owner of Intake record")
    @Test(groups = {"ELEM-35111", "SanityV7", "Intake"})
    public void changeIntakeOwnerTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new ChangeOwnerFromIntakeRecordFeature(intake, AppUser.CASE_INTAKE_US_SUPERVISOR.getName()))
                .trigger();
    }
}
