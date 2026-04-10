package web.caseintake.intakeitems.ELEM_94361;

import domain.web.featuresimpl.caseintake.intakeitems.UpdateIntakeStatusViaApiFeature;
import domain.web.featuresimpl.caseintake.intakeitems.VerifyIntakeStatusIconFeature;
import helpers.IntakeItemsHelper;
import io.qameta.allure.Description;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import data.models.caseintake.InboxComponentModel;
import org.testng.annotations.Test;
import web.caseintake.CIBaseWebTest;

import static data.enums.caseintake.ItemStatus.PENDING_AS_INITIAL;

public class VerifyPendingAsInitialStatusIconTest extends CIBaseWebTest {


    @TmsLinks({@TmsLink("ELEM-96064")})
    @Description("Intake Only Mode || Pending As Initial Status || Verify the icon displayed with Intakes in Pending as Initial Status")
    @Test(groups = {"V6"})
    public void verifyPendingAsInitialStatusIconTest() {
        InboxComponentModel intakeItemModel = IntakeItemsHelper.IntakeItem.createIntakeItem();
        add(new UpdateIntakeStatusViaApiFeature(intakeItemModel, PENDING_AS_INITIAL))
                .add(new VerifyIntakeStatusIconFeature(intakeItemModel, PENDING_AS_INITIAL))
                .trigger();
    }
}