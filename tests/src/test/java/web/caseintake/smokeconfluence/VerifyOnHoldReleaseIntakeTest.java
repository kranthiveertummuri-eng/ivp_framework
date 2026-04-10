package web.caseintake.smokeconfluence;

import domain.web.featuresimpl.caseintake.intakeitems.PutIntakeOnHoldFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ReleaseHoldIntakeFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyOnHoldReleaseIntakeTest extends CIBaseWebTest {

    @TmsLink("24")
    @Description("Intake On Hold/Release")
    @Test
    public void verifyOnHoldReleaseIntakeTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new PutIntakeOnHoldFeature(intakeItemModel))
                .add(new ReleaseHoldIntakeFeature(intakeItemModel))
                .trigger();
    }
}