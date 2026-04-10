package web.caseintake.intakeitems.ELEM_34681;

import data.enums.AppUser;
import data.models.caseintake.InboxComponentModel;
import domain.web.featuresimpl.caseintake.intakeitems.CancelIntakeReassigningFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class CancelIntakeReassigningTest extends CIBaseWebTest {

    @TmsLinks(@TmsLink("ELEM-35139"))
    @Description("Verify Intake record owner should not be changed if user press 'Cancel' button on 'Change owner' window")
    @Test
    public void cancelInboxReassigningTest() {
        InboxComponentModel intake = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new CancelIntakeReassigningFeature(intake, AppUser.US_GLOBAL_INTAKE_USER_1.getName(), AppUser.US_GLOBAL_INTAKE_USER_2.getName()))
                .trigger();
    }
}
