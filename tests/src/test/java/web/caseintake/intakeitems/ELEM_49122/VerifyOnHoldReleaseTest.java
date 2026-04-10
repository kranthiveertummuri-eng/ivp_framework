package web.caseintake.intakeitems.ELEM_49122;

import domain.web.featuresimpl.caseintake.intakeitems.PutIntakeOnHoldFeature;
import domain.web.featuresimpl.caseintake.intakeitems.ReleaseHoldIntakeFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class VerifyOnHoldReleaseTest extends CIBaseWebTest {
    @TmsLinks({@TmsLink("ELEM-32413"), @TmsLink("ELEM-32919")})
    @Description("Intake Item Status = In progress -> Intake Owner = current User -> " +
            "Click On Hold button -> Intake Status should be set up to Pending -> Release")
    @Test
    public void verifyOnHoldReleaseTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new PutIntakeOnHoldFeature(intakeItemModel))
                .add(new ReleaseHoldIntakeFeature(intakeItemModel))
                .trigger();
    }
}