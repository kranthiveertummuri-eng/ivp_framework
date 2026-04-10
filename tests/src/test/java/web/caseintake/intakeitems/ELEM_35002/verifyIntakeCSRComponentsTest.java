package web.caseintake.intakeitems.ELEM_35002;

import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeComponentsFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

public class verifyIntakeCSRComponentsTest extends CIBaseWebTest {

    @TmsLinks({@TmsLink("ELEM-37283")})
    @Description("Verify that user is able to see error message on mandatory fields for manual intake creation")
    @Test(groups = {"ELEM-37283", "SanityV7", "Intake"})
    public void verifyIntakeCSRComponentsTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new VerifyIntakeComponentsFeature(intakeItemModel)).trigger();
    }
}
